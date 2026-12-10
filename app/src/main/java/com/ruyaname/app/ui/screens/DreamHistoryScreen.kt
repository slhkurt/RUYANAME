package com.ruyaname.app.ui.screens
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ruyaname.app.data.local.DreamDao
import com.ruyaname.app.model.DreamEntry
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*
@Composable fun DreamHistoryScreen(dao:DreamDao) {
 var query by remember { mutableStateOf("") }
 var emotion by remember { mutableStateOf<String?>(null) }
 var selected by remember { mutableStateOf<DreamEntry?>(null) }
 var deleteTarget by remember { mutableStateOf<DreamEntry?>(null) }
 val rows by dao.search(query,emotion).collectAsState(initial=emptyList())
 val scope= rememberCoroutineScope()
 if(selected!=null) {
  val d=selected!!
  Column(Modifier.fillMaxSize().padding(20.dp),verticalArrangement=Arrangement.spacedBy(10.dp)) {
   TextButton(onClick={selected=null}){Text("← Geçmişe dön")}
   Text(d.title,style=MaterialTheme.typography.headlineSmall); Text(d.dreamText)
   Text("Duygu: ${d.emotion}"); Text(d.summary)
   Text("Psikolojik yorum",style=MaterialTheme.typography.titleMedium); Text(d.psychologicalInterpretation)
   Text("Dini / geleneksel yorum",style=MaterialTheme.typography.titleMedium); Text(d.religiousInterpretation)
   Text(d.disclaimer,style=MaterialTheme.typography.bodySmall)
  }
 } else Column(Modifier.fillMaxSize().padding(16.dp)) {
  Text("Geçmiş rüyaların",style=MaterialTheme.typography.headlineSmall)
  OutlinedTextField(query,{query=it},Modifier.fillMaxWidth(),label={Text("Rüyalarda ara")})
  Row(horizontalArrangement=Arrangement.spacedBy(6.dp)) {
   FilterChip(selected=emotion==null,onClick={emotion=null},label={Text("Tümü")})
   listOf("PEACEFUL","AFRAID","ANXIOUS","HOPEFUL","SAD").forEach { key ->
    FilterChip(selected=emotion==key,onClick={emotion=key},label={Text(key.lowercase().replaceFirstChar { it.uppercase() })})
   }
  }
  LazyColumn(verticalArrangement=Arrangement.spacedBy(10.dp)) {
   items(rows,key={it.id}) { item ->
    Card(Modifier.fillMaxWidth().clickable { selected=item }) {
     Column(Modifier.padding(14.dp)) {
      Text(item.title,style=MaterialTheme.typography.titleMedium); Text(item.emotion)
      Text(SimpleDateFormat("dd.MM.yyyy HH:mm",Locale("tr")).format(Date(item.createdAt)),style=MaterialTheme.typography.bodySmall)
      Row {
       TextButton(onClick={scope.launch { dao.toggleFavorite(item.id) }}){Text(if(item.isFavorite) "★ Favori" else "☆ Favori")}
       TextButton(onClick={deleteTarget=item}){Text("Sil")}
      }
     }
    }
   }
  }
 }
 deleteTarget?.let { item -> AlertDialog(onDismissRequest={deleteTarget=null},title={Text("Rüya silinsin mi?")},text={Text("Bu kayıt cihazındaki geçmişinden silinecek.")},
  confirmButton={TextButton(onClick={scope.launch { dao.delete(item.id); deleteTarget=null }}){Text("Sil")}},
  dismissButton={TextButton(onClick={deleteTarget=null}){Text("Vazgeç")}}) }
}
