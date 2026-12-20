package com.novaoriginesports.novatune;
import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {
  private static final int PICK_AUDIO=10;
  private MediaPlayer player;
  private TextView status;
  private Button play;
  private boolean prepared=false;
  @Override public void onCreate(Bundle state){super.onCreate(state);
    LinearLayout layout=new LinearLayout(this);layout.setOrientation(LinearLayout.VERTICAL);layout.setGravity(Gravity.CENTER);layout.setPadding(30,30,30,30);layout.setBackgroundColor(Color.rgb(8,6,20));
    TextView logo=new TextView(this);logo.setText("N");logo.setTextSize(108);logo.setTypeface(null,Typeface.BOLD);logo.setTextColor(Color.rgb(181,90,255));logo.setGravity(Gravity.CENTER);layout.addView(logo);
    TextView title=new TextView(this);title.setText("NOVA TUNE");title.setTextSize(30);title.setTypeface(null,Typeface.BOLD);title.setTextColor(Color.WHITE);title.setGravity(Gravity.CENTER);layout.addView(title);
    TextView tagline=new TextView(this);tagline.setText("Feel the Music. Beyond Limits.");tagline.setTextColor(Color.rgb(151,146,181));tagline.setGravity(Gravity.CENTER);layout.addView(tagline);
    status=new TextView(this);status.setText("Choose a song from your phone");status.setTextColor(Color.WHITE);status.setGravity(Gravity.CENTER);status.setPadding(0,60,0,25);layout.addView(status);
    Button choose=button("Choose local audio");layout.addView(choose);choose.setOnClickListener(v->{Intent i=new Intent(Intent.ACTION_OPEN_DOCUMENT);i.setType("audio/*");i.addCategory(Intent.CATEGORY_OPENABLE);startActivityForResult(i,PICK_AUDIO);});
    play=button("Play / Pause");layout.addView(play);play.setEnabled(false);play.setOnClickListener(v->{if(player!=null&&prepared){if(player.isPlaying())player.pause();else player.start();}});
    Button stop=button("Stop");layout.addView(stop);stop.setOnClickListener(v->{if(player!=null&&prepared){player.pause();player.seekTo(0);}});
    setContentView(layout);
  }
  private Button button(String text){Button b=new Button(this);b.setText(text);b.setTextColor(Color.WHITE);GradientDrawable bg=new GradientDrawable();bg.setColor(Color.rgb(91,40,167));bg.setCornerRadius(35);b.setBackground(bg);LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,130);p.setMargins(0,10,0,10);b.setLayoutParams(p);return b;}
  @Override protected void onActivityResult(int request,int result,Intent data){super.onActivityResult(request,result,data);if(request!=PICK_AUDIO||result!=RESULT_OK||data==null)return;Uri uri=data.getData();if(uri==null)return;
    release();try{player=new MediaPlayer();player.setDataSource(this,uri);player.setOnPreparedListener(mp->{prepared=true;play.setEnabled(true);status.setText("Ready: "+uri.getLastPathSegment());mp.start();});player.setOnCompletionListener(mp->status.setText("Finished"));player.prepareAsync();status.setText("Loading audio...");}catch(Exception e){status.setText("Cannot open this audio file");release();}}
  private void release(){prepared=false;if(play!=null)play.setEnabled(false);if(player!=null){player.release();player=null;}}
  @Override protected void onDestroy(){release();super.onDestroy();}
}
