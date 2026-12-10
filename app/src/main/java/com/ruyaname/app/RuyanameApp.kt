package com.ruyaname.app
import android.app.Application
import com.ruyaname.app.data.local.RuyanameDatabase
class RuyanameApp:Application() { val database by lazy { RuyanameDatabase.get(this) } }
