package com.ruyaname.app.data.local
import androidx.room.*
import com.ruyaname.app.model.DreamEntry
import kotlinx.coroutines.flow.Flow
@Dao interface DreamDao {
 @Query("SELECT * FROM dreams ORDER BY createdAt DESC") fun observeAll():Flow<List<DreamEntry>>
 @Query("SELECT * FROM dreams WHERE id=:id LIMIT 1") suspend fun getById(id:String):DreamEntry?
 @Query("""SELECT * FROM dreams WHERE (:emotion IS NULL OR emotion=:emotion)
 AND (dreamText LIKE '%' || :query || '%' OR title LIKE '%' || :query || '%' OR summary LIKE '%' || :query || '%'
 OR metaphorsJson LIKE '%' || :query || '%' OR psychologicalInterpretation LIKE '%' || :query || '%'
 OR religiousInterpretation LIKE '%' || :query || '%') ORDER BY createdAt DESC""")
 fun search(query:String,emotion:String?):Flow<List<DreamEntry>>
 @Insert(onConflict=OnConflictStrategy.REPLACE) suspend fun insert(entry:DreamEntry)
 @Query("UPDATE dreams SET isFavorite=NOT isFavorite WHERE id=:id") suspend fun toggleFavorite(id:String)
 @Query("DELETE FROM dreams WHERE id=:id") suspend fun delete(id:String)
 @Query("DELETE FROM dreams") suspend fun deleteAll()
}
