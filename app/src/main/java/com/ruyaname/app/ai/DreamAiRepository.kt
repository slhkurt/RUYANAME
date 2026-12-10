package com.ruyaname.app.ai
import com.ruyaname.app.BuildConfig
import com.ruyaname.app.model.*
import kotlinx.serialization.json.Json
import retrofit2.Retrofit
import retrofit2.converter.scalars.ScalarsConverterFactory
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.POST
interface DreamProxyApi {
 @POST("dream-interpret")
 suspend fun interpret(@Header("apikey") apiKey:String,@Header("Authorization") authorization:String,@Body request:Map<String,String>):String
}
class DreamAiRepository {
 private val json=Json { ignoreUnknownKeys=true;isLenient=true }
 private val api:DreamProxyApi? by lazy {
  BuildConfig.DREAM_API_BASE_URL.takeIf { it.startsWith("https://") }?.let { url ->
   Retrofit.Builder().baseUrl(if(url.endsWith("/"))url else "$url/")
    .addConverterFactory(ScalarsConverterFactory.create())
    .addConverterFactory(GsonConverterFactory.create())
    .build().create(DreamProxyApi::class.java)
  }
 }
 suspend fun interpret(text:String,emotion:DreamEmotion,note:String):AiDreamResponse {
  val remote=runCatching {
   val key=BuildConfig.SUPABASE_ANON_KEY
   api?.interpret(key,"Bearer $key",mapOf("dreamText" to text,"emotion" to emotion.label,"emotionNote" to note))
    ?.let(::extractJson)?.let { json.decodeFromString<AiDreamResponse>(it) }
  }.getOrNull()
  return remote?:FallbackSymbolDictionary.interpret(text,emotion,note)
 }
 private fun extractJson(raw:String):String {
  val cleaned=raw.trim().removePrefix("```json").removePrefix("```").removeSuffix("```").trim()
  val start=cleaned.indexOf('{');val end=cleaned.lastIndexOf('}')
  require(start>=0&&end>start){"AI yanıtında JSON bulunamadı"}
  return cleaned.substring(start,end+1)
 }
}
