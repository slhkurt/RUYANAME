package com.ruyaname.app.share
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.RectF
import androidx.core.content.FileProvider
import com.ruyaname.app.model.DreamEntry
import java.io.File
import java.io.FileOutputStream
object ShareHelper {
 fun shareText(context:Context,dream:DreamEntry) {
  val text="RÜYANAME · Psikolojik & Dini Rüya Rehberi\n\n${dream.title}\nDuygu: ${dream.emotion}\n\n${dream.summary}\n\nPsikolojik bakış:\n${dream.psychologicalInterpretation}\n\nGeleneksel/dini bakış:\n${dream.religiousInterpretation}\n\n${dream.disclaimer}"
  context.startActivity(Intent.createChooser(Intent(Intent.ACTION_SEND).apply { type="text/plain";putExtra(Intent.EXTRA_TEXT,text) },"Rüyanı paylaş"))
 }
 fun shareCard(context:Context,dream:DreamEntry) {
  val bitmap=Bitmap.createBitmap(1080,1350,Bitmap.Config.ARGB_8888)
  val canvas=Canvas(bitmap); canvas.drawColor(android.graphics.Color.rgb(245,246,241))
  val paint=Paint(Paint.ANTI_ALIAS_FLAG).apply { color=android.graphics.Color.rgb(75,93,59);textSize=58f;typeface=android.graphics.Typeface.create("sans-serif-medium",0) }
  canvas.drawRoundRect(RectF(60f,60f,1020f,1290f),48f,48f,Paint(3).apply { color=android.graphics.Color.WHITE })
  canvas.drawText("RÜYANAME",100f,170f,paint)
  paint.textSize=42f; paint.color=android.graphics.Color.rgb(30,36,33)
  canvas.drawText(dream.title.take(30),100f,300f,paint)
  paint.textSize=30f; paint.color=android.graphics.Color.rgb(90,101,94)
  canvas.drawText("Duygu: ${dream.emotion}",100f,370f,paint)
  paint.color=android.graphics.Color.rgb(30,36,33);paint.textSize=28f
  wrap(canvas,dream.summary,paint,100f,470f,880f,42f)
  paint.color=android.graphics.Color.rgb(75,93,59);paint.textSize=26f
  canvas.drawText("Psikolojik & geleneksel bakış",100f,850f,paint)
  paint.color=android.graphics.Color.rgb(30,36,33);paint.textSize=24f
  wrap(canvas,dream.psychologicalInterpretation.take(240),paint,100f,910f,880f,38f)
  paint.color=android.graphics.Color.rgb(200,164,93);paint.textSize=24f
  canvas.drawText("Bir içgörü rehberi · Kesin hüküm değildir",100f,1200f,paint)
  val dir=File(context.cacheDir,"shared").apply { mkdirs() }; val file=File(dir,"ruyaname-${dream.id}.png")
  FileOutputStream(file).use { bitmap.compress(Bitmap.CompressFormat.PNG,100,it) }; bitmap.recycle()
  val uri=FileProvider.getUriForFile(context,"com.ruyaname.app.fileprovider",file)
  context.startActivity(Intent.createChooser(Intent(Intent.ACTION_SEND).apply { type="image/png";putExtra(Intent.EXTRA_STREAM,uri);addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION) },"Rüya kartını paylaş"))
 }
 private fun wrap(canvas:Canvas,text:String,paint:Paint,x:Float,y:Float,maxWidth:Float,lineHeight:Float) {
  var cy=y
  text.split(Regex("\\s+")).fold(StringBuilder()) { line,word ->
   val test=if(line.isEmpty()) word else "$line $word"
   if(paint.measureText(test)>maxWidth && line.isNotEmpty()){canvas.drawText(line.toString(),x,cy,paint);cy+=lineHeight;line.clear()}
   if(line.isNotEmpty()) line.append(' ');line.append(word);line
  }.takeIf { it.isNotEmpty() }?.let { canvas.drawText(it.toString(),x,cy,paint) }
 }
}
