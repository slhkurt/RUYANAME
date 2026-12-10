package com.ruyaname.app.ui.components
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.ruyaname.app.ui.theme.MutedGold
import com.ruyaname.app.ui.theme.Sage
@Composable fun RuyanameLogo(modifier:Modifier=Modifier,size:Dp=44.dp) {
 Canvas(modifier=modifier.size(size)) {
  val w=this.size.width; val h=this.size.height
  val book=Path().apply { moveTo(w*.12f,h*.72f);quadraticTo(w*.34f,h*.61f,w*.5f,h*.72f);quadraticTo(w*.66f,h*.61f,w*.88f,h*.72f);lineTo(w*.88f,h*.88f);quadraticTo(w*.66f,h*.78f,w*.5f,h*.88f);quadraticTo(w*.34f,h*.78f,w*.12f,h*.88f);close() }
  drawPath(book,Sage,style=Stroke(width=w*.045f,cap=StrokeCap.Round))
  drawLine(Sage,Offset(w*.5f,h*.72f),Offset(w*.5f,h*.88f),w*.035f)
  drawArc(Sage,205f,130f,false,Offset(w*.2f,h*.08f),Size(w*.6f,h*.55f),style=Stroke(w*.055f,cap=StrokeCap.Round))
  drawCircle(MutedGold,w*.055f,Offset(w*.5f,h*.29f))
 }
}
