# RÜYANAME — Psikolojik & Dini Rüya Rehberi

Kotlin, Jetpack Compose, Material 3, Room, DataStore and Retrofit ile Android uygulaması.

## İlkeler
- Misafir ve yerel kullanım; giriş zorunlu değil.
- Room yerel geçmiş için tek doğruluk kaynağı.
- Duygu/bağlam seçimi, Türkçe sembol sözlüğü, psikolojik ve geleneksel yorum ayrımı.
- Yorumlar teşhis, kehanet veya dinî hüküm değildir.
- Geçmiş arama, favori, detay ve silme.
- Android FileProvider ile metin/görsel paylaşım.
- Reklamlar varsayılan olarak kapalıdır.

## Derleme
JDK 17 ve Android SDK Platform 36 kurulu Android Studio ile aç. `local.properties.example` dosyasını `local.properties` olarak kopyala, SDK yolunu gir ve:
```bash
gradle :app:assembleDebug
gradle :app:testDebugUnitTest
```
İmzalı AAB için geliştiriciye ait upload key gerekir; anahtar repoya konulmaz.

## AI proxy
`DREAM_API_BASE_URL` HTTPS origin olarak ayarlanır. Uygulama `v1/dream/interpret` adresine `dreamText`, `emotion`, `emotionNote` alanlarını gönderir. Yanıt JSON'u: `title`, `summary`, `emotionReflection`, `metaphors[]` (`symbol`, `religiousMeaning`, `psychologicalMeaning`, `contextNote`), `psychologicalInterpretation`, `religiousInterpretation`, `disclaimer`. Provider anahtarları yalnızca sunucuda tutulmalıdır. Proxy yoksa veya hata verirse çevrimdışı sözlük kullanılır.

## Yayın öncesi tamamlanacaklar
- E-posta/Google auth ve bulut senkronizasyonu henüz etkin değil; gerçek sağlayıcı, RLS ve hesap silme akışı kurulmalı.
- Sesle yazma arayüzü/izin akışı.
- AdMob açılmadan önce UMP onayı ve bölgesel izin akışı; test ID'leri kendi AdMob ID'lerinle değiştir.
- Paylaşım aksiyonlarını sonuç ekranına bağla ve gerçek cihazlarda doğrula.
- Kamuya açık gizlilik politikası, Data safety, içerik derecelendirmesi, reklam beyanları ve hesap silme beyanı.
- Gerçek cihaz testleri, erişilebilirlik, offline, yedekleme ve release imzası.

Google Play'in 31 Ağustos 2026 sonrası yeni uygulama/güncellemeler için yayınladığı hedef gereksinim API 36 veya üzeridir. Yayından önce Play Console'daki güncel politikaları tekrar kontrol et.
