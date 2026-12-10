package com.ruyaname.app.model
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable
import java.util.UUID
enum class DreamEmotion(val label:String) {
 PEACEFUL("Huzurlu"), AFRAID("Korkmuş"), ANXIOUS("Kaygılı"), SURPRISED("Şaşkın"), HOPEFUL("Umutlu"), SAD("Hüzünlü"), ANGRY("Öfkeli"), UNCERTAIN("Kararsız"), EMPTY("Boşlukta"), GRATEFUL("Minnettar")
}
enum class DreamContextTag(val label:String) { TONIGHT("Bu gece gördüm"), RECURRING("Tekrarlayan rüya"), OLD("Eski bir rüya"), FAMILY("Aile / İlişki"), WORK("İş / Gelecek") }
@Serializable data class DreamMetaphor(val symbol:String,val religiousMeaning:String,val psychologicalMeaning:String,val contextNote:String)
@Serializable data class AiDreamResponse(val title:String,val summary:String,val emotionReflection:String,val metaphors:List<DreamMetaphor>,val psychologicalInterpretation:String,val religiousInterpretation:String,val disclaimer:String="Bu içerik kesin hüküm, teşhis veya kehanet değildir.")
@Entity(tableName="dreams")
data class DreamEntry(@PrimaryKey val id:String=UUID.randomUUID().toString(),val dreamText:String,val emotion:String,val emotionNote:String,val contextTag:String,val createdAt:Long=System.currentTimeMillis(),val title:String,val summary:String,val emotionReflection:String,val metaphorsJson:String,val psychologicalInterpretation:String,val religiousInterpretation:String,val disclaimer:String,val isFavorite:Boolean=false)
