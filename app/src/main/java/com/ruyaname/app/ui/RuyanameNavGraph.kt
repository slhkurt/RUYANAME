package com.ruyaname.app.ui
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.*
import com.ruyaname.app.data.local.DreamDao
import com.ruyaname.app.ui.screens.*
@Composable fun RuyanameNavGraph(dao:DreamDao) {
 val nav= rememberNavController()
 val routes=listOf("dream","history","profile")
 val labels=listOf("Rüya Yorumla","Geçmiş Rüyalar","Profilim")
 val icons=listOf(Icons.Default.Book,Icons.Default.History,Icons.Default.Person)
 Scaffold(bottomBar={ NavigationBar {
  routes.forEachIndexed { i,route ->
   val entry by nav.currentBackStackEntryAsState()
   NavigationBarItem(selected=entry?.destination?.route==route,onClick={nav.navigate(route){launchSingleTop=true;popUpTo("dream"){saveState=true};restoreState=true}},icon={Icon(icons[i],contentDescription=labels[i])},label={Text(labels[i])})
  }
 } }) { padding ->
  NavHost(navController=nav,startDestination="dream",modifier=Modifier.padding(padding)) {
   composable("dream"){DreamInputScreen(dao)}
   composable("history"){DreamHistoryScreen(dao)}
   composable("profile"){ProfilePrivacyScreen(dao)}
  }
 }
}
