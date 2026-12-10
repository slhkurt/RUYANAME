package com.ruyaname.app.ui.screens
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.ruyaname.app.model.AiDreamResponse
import com.ruyaname.app.model.DreamEntry
import com.ruyaname.app.share.ShareHelper
@Composable fun DreamResultContent(result:AiDreamResponse,entry:DreamEntry,onNewDream:()->Unit) {
 val context=LocalContext.current
 Card(Modifier.fillMaxWidth(),colors=CardDefaults.cardColors(containerColor=MaterialTheme.colorScheme.surface)) {
  Column(Modifier.padding(18.dp),verticalArrangement=Arrangement.spacedBy(12.dp)) {
   Text(result.title,style=MaterialTheme.typography.titleLarge)
   Text(result.summary)
   Text("Duygu yansıması",style=MaterialTheme.typography.titleMedium);Text(result.emotionReflection)
   Text("Semboller ve metaforlar",style=MaterialTheme.typography.titleMedium)
   if(result.metaphors.isEmpty()) Text("Belirgin bir sembol eşleşmesi bulunmadı. Kişisel çağrışımların önemlidir.")
   result.metaphors.forEach { item ->
    ElevatedCard { Column(Modifier.padding(12.dp),verticalArrangement=Arrangement.spacedBy(5.dp)) {
     Text(item.symbol,style=MaterialTheme.typography.titleMedium,color=MaterialTheme.colorScheme.primary)
     Text("Geleneksel: ${item.religiousMeaning}")
     Text("Psikolojik: ${item.psychologicalMeaning}")
     Text(item.contextNote,style=MaterialTheme.typography.bodySmall)
    } }
   }
   Text("Psikolojik yorum",style=MaterialTheme.typography.titleMedium);Text(result.psychologicalInterpretation)
   Text("Dini / geleneksel yorum",style=MaterialTheme.typography.titleMedium);Text(result.religiousInterpretation)
   Text(result.disclaimer,style=MaterialTheme.typography.bodySmall,color=MaterialTheme.colorScheme.onSurfaceVariant)
   OutlinedButton(onClick={ShareHelper.shareText(context,entry)},modifier=Modifier.fillMaxWidth()){Text("Metin olarak paylaş")}
   OutlinedButton(onClick={ShareHelper.shareCard(context,entry)},modifier=Modifier.fillMaxWidth()){Text("Görsel kart paylaş")}
   OutlinedButton(onClick=onNewDream,modifier=Modifier.fillMaxWidth()){Text("Yeni rüya yaz")}
  }
 }
}
