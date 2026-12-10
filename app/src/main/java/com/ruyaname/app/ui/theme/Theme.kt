package com.ruyaname.app.ui.theme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
private val Palette=lightColorScheme(primary=Sage,onPrimary=WarmWhite,secondary=MutedGold,background=Ivory,onBackground=Charcoal,surface=WarmWhite,onSurface=Charcoal,surfaceVariant=MistSage,outline=Border)
@Composable fun RuyanameTheme(content:@Composable ()->Unit) { MaterialTheme(colorScheme=Palette,content=content) }
