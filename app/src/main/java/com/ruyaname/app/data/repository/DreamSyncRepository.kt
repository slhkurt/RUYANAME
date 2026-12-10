package com.ruyaname.app.data.repository
import com.ruyaname.app.model.DreamEntry
interface DreamSyncRepository {
 suspend fun upload(entries:List<DreamEntry>):Result<Unit>
 suspend fun download():Result<List<DreamEntry>>
 suspend fun deleteAccountAndCloudData():Result<Unit>
}
class LocalOnlyDreamSyncRepository:DreamSyncRepository {
 override suspend fun upload(entries:List<DreamEntry>)=Result.failure<Unit>(IllegalStateException("Bulut eşitleme yapılandırılmadı."))
 override suspend fun download()=Result.success(emptyList())
 override suspend fun deleteAccountAndCloudData()=Result.failure<Unit>(IllegalStateException("Hesap servisi yapılandırılmadı."))
}
