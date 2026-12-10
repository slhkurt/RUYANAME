package com.ruyaname.app.data.repository
import com.ruyaname.app.data.local.DreamDao
import com.ruyaname.app.model.DreamEntry
import kotlinx.coroutines.flow.Flow
class DreamRepository(private val dao:DreamDao) {
 fun observeAll(): Flow<List<DreamEntry>> = dao.observeAll()
 fun search(query:String,emotion:String?): Flow<List<DreamEntry>> = dao.search(query,emotion)
 suspend fun save(entry:DreamEntry) = dao.insert(entry)
 suspend fun delete(id:String) = dao.delete(id)
 suspend fun deleteAll() = dao.deleteAll()
 suspend fun toggleFavorite(id:String) = dao.toggleFavorite(id)
}
