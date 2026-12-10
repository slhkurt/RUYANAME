package com.ruyaname.app.ads
import android.app.Activity
import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.google.android.gms.ads.*
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback
import kotlinx.coroutines.runBlocking
private val Context.adStore by preferencesDataStore("ruyaname_ads")
object AdManager {
 const val TEST_BANNER_ID="ca-app-pub-3940256099942544/6300978111"
 const val TEST_INTERSTITIAL_ID="ca-app-pub-3940256099942544/1033173712"
 const val ADS_ENABLED=false
 private val countKey=intPreferencesKey("successful_interpretations")
 @Composable fun BannerAdView(modifier:Modifier=Modifier) {
  if(!ADS_ENABLED)return
  AndroidView(modifier=modifier,factory={ctx->AdView(ctx).apply{setAdSize(AdSize.BANNER);adUnitId=TEST_BANNER_ID;loadAd(AdRequest.Builder().build())}})
 }
 fun maybeShowInterstitial(activity:Activity,onFinished:()->Unit={}) {
  if(!ADS_ENABLED){onFinished();return}
  val count=runBlocking { var n=0;activity.adStore.edit { p->n=(p[countKey]?:0)+1;p[countKey]=n };n }
  if(count<3||count%3!=0){onFinished();return}
  InterstitialAd.load(activity,TEST_INTERSTITIAL_ID,AdRequest.Builder().build(),object:InterstitialAdLoadCallback(){
   override fun onAdLoaded(ad:InterstitialAd){ad.fullScreenContentCallback=object:FullScreenContentCallback(){
    override fun onAdDismissedFullScreenContent(){onFinished()}
    override fun onAdFailedToShowFullScreenContent(error:AdError){onFinished()}
   };ad.show(activity)}
   override fun onAdFailedToLoad(error:LoadAdError){onFinished()}
  })
 }
}
