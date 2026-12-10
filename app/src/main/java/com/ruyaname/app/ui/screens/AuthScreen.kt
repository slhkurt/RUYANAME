package com.ruyaname.app.ui.screens
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
@Composable fun AuthScreen(onGuest:()->Unit) {
 Column(Modifier.fillMaxWidth().padding(24.dp),verticalArrangement=Arrangement.spacedBy(14.dp)) {
  Text("RÜYANAME",style=MaterialTheme.typography.headlineLarge,color=MaterialTheme.colorScheme.primary)
  Text("Dilersen hesabını daha sonra bağlayabilirsin. Şimdilik hiçbir kayıt gerekmiyor.")
  Button(onClick=onGuest,modifier=Modifier.fillMaxWidth()){Text("Misafir olarak devam et")}
  Text("E-posta ve Google ile hesap açma, güvenli kimlik sağlayıcısı ve hesap silme servisi yapılandırılana kadar devre dışıdır.",style=MaterialTheme.typography.bodySmall)
 }
}
