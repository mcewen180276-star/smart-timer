package com.mike.intervaltimer;
import android.app.*;import android.os.*;import android.webkit.*;import android.view.*;import android.speech.tts.TextToSpeech;
public class MainActivity extends Activity {
 WebView web; TextToSpeech tts; boolean ready;
 public void onCreate(Bundle b){super.onCreate(b);getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);tts=new TextToSpeech(this,s->ready=s==TextToSpeech.SUCCESS);web=new WebView(this);web.getSettings().setJavaScriptEnabled(true);web.getSettings().setDomStorageEnabled(true);web.addJavascriptInterface(this,"Native");setContentView(web);web.loadUrl("file:///android_asset/index.html");}
 @JavascriptInterface public void speak(String s){runOnUiThread(()->{if(ready)tts.speak(s,TextToSpeech.QUEUE_FLUSH,null,"cue");});}
 @JavascriptInterface public void full(boolean f){runOnUiThread(()->getWindow().getDecorView().setSystemUiVisibility(f?5894:0));}
 @JavascriptInterface public void openUpdate(String url){runOnUiThread(()->{if(url.startsWith("https://github.com/")&&url.contains("/releases/download/")&&url.endsWith(".apk"))startActivity(new android.content.Intent(android.content.Intent.ACTION_VIEW,android.net.Uri.parse(url)));});}
 @JavascriptInterface public void updateNotice(String version){runOnUiThread(()->new AlertDialog.Builder(this).setTitle("Update available").setMessage("Version "+version+" is available. Open Settings to download it.").setPositiveButton("OK",null).show());}
 public void onDestroy(){if(tts!=null)tts.shutdown();super.onDestroy();}
}
