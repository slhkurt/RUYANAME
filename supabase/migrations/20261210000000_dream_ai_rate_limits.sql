create table if not exists public.dream_ai_rate_limits (
  client_hash text primary key,
  window_started_at timestamptz not null default now(),
  request_count integer not null default 0,
  updated_at timestamptz not null default now()
);

alter table public.dream_ai_rate_limits enable row level security;
revoke all on table public.dream_ai_rate_limits from anon, authenticated;
grant all on table public.dream_ai_rate_limits to service_role;

create or replace function public.consume_dream_ai_request(
  p_client_hash text,
  p_limit integer default 25
) returns boolean
language plpgsql
security definer
set search_path = public
as $$
declare
  v_count integer;
begin
  insert into public.dream_ai_rate_limits(client_hash, window_started_at, request_count, updated_at)
  values (p_client_hash, now(), 1, now())
  on conflict (client_hash) do update
  set
    window_started_at = case
      when public.dream_ai_rate_limits.window_started_at < now() - interval '24 hours' then now()
      else public.dream_ai_rate_limits.window_started_at
    end,
    request_count = case
      when public.dream_ai_rate_limits.window_started_at < now() - interval '24 hours' then 1
      else public.dream_ai_rate_limits.request_count + 1
    end,
    updated_at = now()
  returning request_count into v_count;

  return v_count <= greatest(1, least(p_limit, 100));
end;
$$;

revoke all on function public.consume_dream_ai_request(text, integer) from public, anon, authenticated;
grant execute on function public.consume_dream_ai_request(text, integer) to service_role;
