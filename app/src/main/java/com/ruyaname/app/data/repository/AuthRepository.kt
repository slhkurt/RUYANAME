package com.ruyaname.app.data.repository
import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first
private val Context.sessionStore by preferencesDataStore("ruyaname_session")
class AuthRepository(private val context:Context) {
 private val modeKey=stringPreferencesKey("mode")
 suspend fun continueAsGuest(){context.sessionStore.edit { it[modeKey]="guest" }}
 suspend fun currentMode():String=context.sessionStore.data.first()[modeKey]?:"guest"
 suspend fun signOut(){context.sessionStore.edit { it[modeKey]="guest" }}
 // Email/Google auth and cloud sync remain disabled until secure provider config and deletion endpoint exist.
}
