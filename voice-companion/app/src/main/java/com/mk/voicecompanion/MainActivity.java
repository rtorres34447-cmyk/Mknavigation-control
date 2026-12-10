package com.mk.voicecompanion;
import android.app.*; import android.os.*; import android.content.*; import android.graphics.Color; import android.graphics.PixelFormat; import android.provider.Settings; import android.view.*; import android.widget.*;
public class MainActivity extends Activity {
 WindowManager wm; View overlay; boolean enabled=false;
 @Override public void onCreate(Bundle b){super.onCreate(b); wm=(WindowManager)getSystemService(WINDOW_SERVICE); LinearLayout root=new LinearLayout(this); root.setOrientation(1);root.setPadding(32,48,32,32);
 TextView info=new TextView(this);info.setText("MK Voice Companion\nStart ChatGPT voice first, then return here to activate a black screen. This is a black overlay, not true display power-off. Tap anywhere to restore.");root.addView(info);
 Button start=new Button(this);start.setText("Activate black screen");root.addView(start);start.setOnClickListener(v->{if(!Settings.canDrawOverlays(this)){Intent i=new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,android.net.Uri.parse("package:"+getPackageName()));startActivity(i);}else showOverlay();});
 Button chat=new Button(this);chat.setText("Open ChatGPT");root.addView(chat);chat.setOnClickListener(v->{Intent i=getPackageManager().getLaunchIntentForPackage("com.openai.chatgpt");if(i!=null)startActivity(i);else Toast.makeText(this,"ChatGPT not installed",Toast.LENGTH_LONG).show();});
 setContentView(root); }
 void showOverlay(){if(overlay!=null)return; View v=new View(this);v.setBackgroundColor(Color.BLACK);v.setOnClickListener(x->removeOverlay());int type=WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY;
 WindowManager.LayoutParams p=new WindowManager.LayoutParams(-1,-1,type,WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON|WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN|WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,PixelFormat.OPAQUE);try{wm.addView(v,p);overlay=v;}catch(Exception e){Toast.makeText(this,e.getMessage(),Toast.LENGTH_LONG).show();}}
 void removeOverlay(){if(overlay!=null){wm.removeView(overlay);overlay=null;}}
 @Override protected void onDestroy(){removeOverlay();super.onDestroy();}
}