package com.ruyaname.app.data.local
import android.content.Context
import androidx.room.*
import com.ruyaname.app.model.DreamEntry
@Database(entities=[DreamEntry::class],version=1,exportSchema=true)
abstract class RuyanameDatabase:RoomDatabase() {
 abstract fun dreamDao():DreamDao
 companion object {
  @Volatile private var INSTANCE:RuyanameDatabase?=null
  fun get(context:Context):RuyanameDatabase=INSTANCE?: synchronized(this) {
   INSTANCE?:Room.databaseBuilder(context.applicationContext,RuyanameDatabase::class.java,"ruyaname.db")
    .fallbackToDestructiveMigrationOnDowngrade().build().also { INSTANCE=it }
  }
 }
}
