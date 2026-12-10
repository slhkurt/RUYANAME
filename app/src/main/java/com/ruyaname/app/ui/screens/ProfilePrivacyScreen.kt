package com.ruyaname.app.ui.screens
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ruyaname.app.data.local.DreamDao
import kotlinx.coroutines.launch
@Composable fun ProfilePrivacyScreen(dao:DreamDao) {
 var confirm by remember { mutableStateOf(false) }
 var message by remember { mutableStateOf("") }
 val scope= rememberCoroutineScope()
 Column(Modifier.fillMaxSize().padding(20.dp),verticalArrangement=Arrangement.spacedBy(14.dp)) {
  Text("Profilim",style=MaterialTheme.typography.headlineMedium)
  Text("Misafir / Yerel Mod",style=MaterialTheme.typography.titleMedium)
  Text("Rüyaların bu cihazdaki yerel veritabanında saklanır. Bu ilk sürümde hesap ve bulut eşitleme etkin değildir.")
  HorizontalDivider()
  Text("Gizlilik ve reklamlar",style=MaterialTheme.typography.titleMedium)
  Text("Bu sürümde reklam gösterimi kapalıdır. AI sunucusu yapılandırılmadığında yorumlar cihaz içindeki sözlükle hazırlanır.")
  Text("Rüyalarını geçmiş ekranından tek tek silebilir veya tüm yerel kayıtları kalıcı olarak silebilirsin.")
  OutlinedButton(onClick={confirm=true},modifier=Modifier.fillMaxWidth()){Text("Tüm Rüyalarımı Kalıcı Sil")}
  if(message.isNotBlank()) Text(message)
 }
 if(confirm) AlertDialog(onDismissRequest={confirm=false},title={Text("Tüm rüyalar silinsin mi?")},
  text={Text("Bu işlem cihazda kayıtlı tüm rüyaları kalıcı olarak siler ve geri alınamaz.")},
  confirmButton={TextButton(onClick={scope.launch { dao.deleteAll(); message="Yerel rüya kayıtların silindi."; confirm=false }}){Text("Kalıcı olarak sil")}},
  dismissButton={TextButton(onClick={confirm=false}){Text("Vazgeç")}})
}
