package com.ruyaname.app.data.repository
import com.ruyaname.app.model.DreamEntry
interface DreamSyncRepository {
 suspend fun upload(entries:List<DreamEntry>):Result<Unit>
 suspend fun download():Result<List<DreamEntry>>
 suspend fun deleteAccountAndCloudData():Result<Unit>
}
class LocalOnlyDreamSyncRepository:DreamSyncRepository {
 override suspend fun upload(entries:List<DreamEntry>):Result<Unit> =
  Result.failure(IllegalStateException("Bulut eşitleme yapılandırılmadı."))
 override suspend fun download():Result<List<DreamEntry>> = Result.success(emptyList<DreamEntry>())
 override suspend fun deleteAccountAndCloudData():Result<Unit> =
  Result.failure(IllegalStateException("Hesap servisi yapılandırılmadı."))
}
