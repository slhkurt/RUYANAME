package com.ruyaname.app.ui.screens
import android.app.Activity
import android.content.Intent
import android.speech.RecognizerIntent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ruyaname.app.ai.DreamAiRepository
import com.ruyaname.app.data.local.DreamDao
import com.ruyaname.app.model.*
import com.ruyaname.app.ui.components.RuyanameLogo
import kotlinx.coroutines.launch
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
@OptIn(ExperimentalLayoutApi::class)
@Composable fun DreamInputScreen(dao:DreamDao) {
 var dream by remember { mutableStateOf("") }; var note by remember { mutableStateOf("") }
 var emotion by remember { mutableStateOf<DreamEmotion?>(null) }
 var contextTag by remember { mutableStateOf(DreamContextTag.TONIGHT) }
 var result by remember { mutableStateOf<AiDreamResponse?>(null) }; var savedEntry by remember { mutableStateOf<DreamEntry?>(null) }
 var busy by remember { mutableStateOf(false) }; val scope= rememberCoroutineScope()
 val voiceLauncher=rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { response ->
  if(response.resultCode==Activity.RESULT_OK) {
   val spoken=response.data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)?.firstOrNull().orEmpty()
   if(spoken.isNotBlank()) dream=if(dream.isBlank()) spoken else "$dream $spoken"
  }
 }
 Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp),verticalArrangement=Arrangement.spacedBy(14.dp)) {
  Row(verticalAlignment=androidx.compose.ui.Alignment.CenterVertically,horizontalArrangement=Arrangement.spacedBy(10.dp)) {
   RuyanameLogo(); Column { Text("RÜYANAME",style=MaterialTheme.typography.headlineMedium,color=MaterialTheme.colorScheme.primary);Text("Psikolojik & Dini Rüya Rehberi",style=MaterialTheme.typography.bodySmall) }
  }
  Text("Aklında kalanları, kendini rahat hissederek anlat.")
  OutlinedTextField(dream,{dream=it},modifier=Modifier.fillMaxWidth().heightIn(min=150.dp),label={Text("Rüyanı anlat")},placeholder={Text("Rüyanda neler oldu?")})
  Row(horizontalArrangement=Arrangement.spacedBy(8.dp)) {
   TextButton(onClick={dream="Bir bahçede berrak akan suyun yanında beyaz bir at gördüm. Kendimi huzurlu hissediyordum."}){Text("Örnek rüya")}
   OutlinedButton(onClick={
    val intent=Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
     putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL,RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);putExtra(RecognizerIntent.EXTRA_LANGUAGE,"tr-TR");putExtra(RecognizerIntent.EXTRA_PROMPT,"Rüyanı anlat")
    };runCatching { voiceLauncher.launch(intent) }
   }){Text("Sesle yaz")}
  }
  Text("Rüyada nasıl hissettin?")
  FlowRow(horizontalArrangement=Arrangement.spacedBy(8.dp),verticalArrangement=Arrangement.spacedBy(4.dp)) {
   DreamEmotion.entries.forEach { item->FilterChip(selected=emotion==item,onClick={emotion=item},label={Text(item.label)}) }
  }
  OutlinedTextField(note,{note=it},modifier=Modifier.fillMaxWidth(),label={Text("Duygu / uyanış notu (isteğe bağlı)")})
  Text("Rüya bağlamı")
  FlowRow(horizontalArrangement=Arrangement.spacedBy(8.dp)) { DreamContextTag.entries.forEach { item->FilterChip(selected=contextTag==item,onClick={contextTag=item},label={Text(item.label)}) } }
  Button(enabled=dream.isNotBlank()&&emotion!=null&&!busy,modifier=Modifier.fillMaxWidth(),onClick={
   scope.launch { busy=true
    runCatching {
     val parsed=DreamAiRepository().interpret(dream,emotion!!,note)
     val entry=DreamEntry(dreamText=dream,emotion=emotion!!.name,emotionNote=note,contextTag=contextTag.name,title=parsed.title,summary=parsed.summary,emotionReflection=parsed.emotionReflection,metaphorsJson=Json.encodeToString(parsed.metaphors),psychologicalInterpretation=parsed.psychologicalInterpretation,religiousInterpretation=parsed.religiousInterpretation,disclaimer=parsed.disclaimer)
     dao.insert(entry);savedEntry=entry;result=parsed
    };busy=false
   }
  }){Text(if(busy)"Yorum hazırlanıyor…" else "Rüyamı yorumla")}
  result?.let { parsed->savedEntry?.let { entry->DreamResultContent(parsed,entry){result=null;savedEntry=null;dream="";note="";emotion=null} } }
  Text("Yorumlar kesin bilgi, teşhis veya kehanet değildir.",style=MaterialTheme.typography.bodySmall,color=MaterialTheme.colorScheme.onSurfaceVariant)
 }
}
