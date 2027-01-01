package com.jarvis.iptv;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.*;
import android.view.*;
import android.widget.FrameLayout;
public class MainActivity extends Activity {
 private WebView web; private FrameLayout root; private View full; private WebChromeClient.CustomViewCallback callback;
 @Override public void onCreate(Bundle state){super.onCreate(state); root=new FrameLayout(this); web=new WebView(this); root.addView(web,new FrameLayout.LayoutParams(-1,-1)); setContentView(root);
 WebSettings s=web.getSettings(); s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true); s.setAllowFileAccess(false); s.setAllowContentAccess(false); s.setMediaPlaybackRequiresUserGesture(false);
 web.setWebViewClient(new WebViewClient(){@Override public boolean shouldOverrideUrlLoading(WebView v,WebResourceRequest r){return true;}});
 web.setWebChromeClient(new WebChromeClient(){@Override public void onShowCustomView(View v,CustomViewCallback c){if(full!=null){c.onCustomViewHidden();return;} full=v;callback=c;web.setVisibility(View.GONE);root.addView(v,new FrameLayout.LayoutParams(-1,-1));} @Override public void onHideCustomView(){hideFull();}});
 try(java.io.InputStream in=getAssets().open("index.html");java.io.ByteArrayOutputStream out=new java.io.ByteArrayOutputStream()){byte[] b=new byte[4096];int n;while((n=in.read(b))!=-1)out.write(b,0,n);web.loadDataWithBaseURL("https://appassets.androidplatform.net/",out.toString("UTF-8"),"text/html","UTF-8",null);}catch(java.io.IOException e){web.loadData("Falha ao abrir JARVIS IPTV","text/plain","UTF-8");}
 web.requestFocus();}
 private void hideFull(){if(full!=null){root.removeView(full);full=null;web.setVisibility(View.VISIBLE);if(callback!=null)callback.onCustomViewHidden();callback=null;}}
 @Override public void onBackPressed(){if(full!=null)hideFull();else super.onBackPressed();}
 @Override protected void onPause(){super.onPause();web.onPause();}
 @Override protected void onResume(){super.onResume();if(web!=null)web.onResume();}
 @Override protected void onDestroy(){web.destroy();super.onDestroy();}
}