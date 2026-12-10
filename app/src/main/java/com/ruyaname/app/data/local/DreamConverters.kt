package com.ruyaname.app.data.local
import androidx.room.TypeConverter
import com.ruyaname.app.model.DreamEmotion
class DreamConverters {
 @TypeConverter fun emotionToString(value:DreamEmotion?)=value?.name
 @TypeConverter fun stringToEmotion(value:String?)=value?.let { runCatching { DreamEmotion.valueOf(it) }.getOrNull() }
}
