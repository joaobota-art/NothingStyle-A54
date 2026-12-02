package com.nothingstyle.a54;

import android.app.*;
import android.os.*;
import android.content.*;
import android.content.pm.*;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.*;
import android.widget.*;
import android.text.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class MainActivity extends Activity {
    final int bg=Color.rgb(8,9,10), white=Color.WHITE, muted=Color.rgb(155,158,161);
    LinearLayout root, appsList;
    EditText search;
    boolean drawer=false;
    Handler handler=new Handler();
    Runnable clockTask;
    int dp(float v){return (int)(v*getResources().getDisplayMetrics().density+.5f);}
    GradientDrawable shape(int color,int radius){GradientDrawable d=new GradientDrawable();d.setColor(color);d.setCornerRadius(dp(radius));return d;}
    TextView text(String s,int size,int color){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);t.setTypeface(Typeface.create("sans-serif",Typeface.NORMAL));return t;}
    @Override public void onCreate(Bundle b){super.onCreate(b);getWindow().setStatusBarColor(bg);getWindow().setNavigationBarColor(bg);showHome();}
    void base(){
        root=new LinearLayout(this);root.setOrientation(1);root.setPadding(dp(22),dp(28),dp(22),dp(16));root.setBackgroundColor(bg);setContentView(root);
        LinearLayout top=new LinearLayout(this);top.setGravity(Gravity.CENTER_VERTICAL);TextView brand=text("NOTHING",13,white);brand.setTypeface(null,Typeface.BOLD);top.addView(brand,new LinearLayout.LayoutParams(0,dp(28),1));top.addView(text("A54  /  OS",11,muted));root.addView(top);
        View line=new View(this);line.setBackgroundColor(0xff292b2d);LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,dp(1));lp.topMargin=dp(12);root.addView(line,lp);
    }
    void showHome(){
        drawer=false;base();
        TextView date=text(new SimpleDateFormat("EEEE, d MMMM",Locale.getDefault()).format(new Date()).toUpperCase(Locale.getDefault()),11,muted);
        LinearLayout.LayoutParams dateLp=new LinearLayout.LayoutParams(-1,-2);dateLp.topMargin=dp(28);root.addView(date,dateLp);
        TextView clock=text(new SimpleDateFormat("HH:mm").format(new Date()),76,white);clock.setTypeface(Typeface.create("sans-serif-light",0));root.addView(clock);
        TextView motto=text("SIMPLICIDADE. FOCO. CONTROLO.",10,muted);motto.setLetterSpacing(.12f);root.addView(motto);
        LinearLayout info=new LinearLayout(this);info.setOrientation(1);info.setPadding(dp(16),dp(14),dp(16),dp(14));info.setBackground(shape(0xff17191b,18));
        info.addView(text("DISPOSITIVO",10,muted));
        TextView model=text("GALAXY A54",21,white);model.setTypeface(null,Typeface.BOLD);LinearLayout.LayoutParams ml=new LinearLayout.LayoutParams(-1,-2);ml.topMargin=dp(5);info.addView(model,ml);
        TextView battery=text("BATERIA  •  "+battery()+"%",12,muted);LinearLayout.LayoutParams bl=new LinearLayout.LayoutParams(-1,-2);bl.topMargin=dp(7);info.addView(battery,bl);
        LinearLayout.LayoutParams il=new LinearLayout.LayoutParams(-1,-2);il.topMargin=dp(28);root.addView(info,il);
        TextView section=text("ACESSO RÁPIDO",10,muted);LinearLayout.LayoutParams sl=new LinearLayout.LayoutParams(-1,-2);sl.topMargin=dp(28);root.addView(section,sl);
        LinearLayout actions=new LinearLayout(this);actions.setOrientation(LinearLayout.HORIZONTAL);actions.setPadding(0,dp(12),0,0);
        addAction(actions,"APLICAÇÕES","Abrir gaveta",()->showDrawer());addAction(actions,"DEFINIÇÕES","Sistema",()->startActivity(new Intent(android.provider.Settings.ACTION_SETTINGS)));root.addView(actions);
        View spacer=new View(this);root.addView(spacer,new LinearLayout.LayoutParams(1,0,1));
        TextView hint=text("DESLIZA PARA ABRIR AS APLICAÇÕES",9,muted);hint.setGravity(Gravity.CENTER);root.addView(hint);
        root.setOnTouchListener(new View.OnTouchListener(){float y;public boolean onTouch(View v,MotionEvent e){if(e.getAction()==0){y=e.getY();return true;}if(e.getAction()==1){if(y-e.getY()>dp(35))showDrawer();return true;}return true;}});
    }
    int battery(){try{Intent i=registerReceiver(null,new IntentFilter(Intent.ACTION_BATTERY_CHANGED));return i.getIntExtra("level",0);}catch(Exception e){return 0;}}
    void addAction(LinearLayout row,String title,String sub,Runnable run){LinearLayout box=new LinearLayout(this);box.setOrientation(1);box.setPadding(dp(14),dp(15),dp(10),dp(15));box.setBackground(shape(0xff17191b,16));TextView t=text(title,13,white);t.setTypeface(null,Typeface.BOLD);box.addView(t);TextView s=text(sub,10,muted);LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.topMargin=dp(6);box.addView(s,p);LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(0,-2,1);lp.rightMargin=dp(8);row.addView(box,lp);box.setOnClickListener(v->run.run());}
    void showDrawer(){
        drawer=true;base();TextView title=text("APLICAÇÕES",28,white);title.setTypeface(Typeface.create("sans-serif-light",0));LinearLayout.LayoutParams tl=new LinearLayout.LayoutParams(-1,-2);tl.topMargin=dp(24);root.addView(title,tl);
        search=new EditText(this);search.setSingleLine(true);search.setTextColor(white);search.setHintTextColor(muted);search.setHint("Pesquisar aplicações");search.setTextSize(14);search.setPadding(dp(14),0,dp(14),0);search.setBackground(shape(0xff1a1c1e,14));LinearLayout.LayoutParams sp=new LinearLayout.LayoutParams(-1,dp(48));sp.topMargin=dp(16);root.addView(search,sp);
        ScrollView scroll=new ScrollView(this);appsList=new LinearLayout(this);appsList.setOrientation(1);scroll.addView(appsList);LinearLayout.LayoutParams cp=new LinearLayout.LayoutParams(-1,0,1);cp.topMargin=dp(12);root.addView(scroll,cp);
        populate("");search.addTextChangedListener(new TextWatcher(){public void beforeTextChanged(CharSequence s,int st,int c,int a){}public void onTextChanged(CharSequence s,int st,int before,int count){populate(s.toString());}public void afterTextChanged(Editable e){}});
    }
    void populate(String q){
        appsList.removeAllViews();PackageManager pm=getPackageManager();Intent intent=new Intent(Intent.ACTION_MAIN,null);intent.addCategory(Intent.CATEGORY_LAUNCHER);
        List<ResolveInfo> list=pm.queryIntentActivities(intent,0);Collections.sort(list,(a,b)->String.CASE_INSENSITIVE_ORDER.compare(a.loadLabel(pm).toString(),b.loadLabel(pm).toString()));
        for(ResolveInfo ri:list){String name=ri.loadLabel(pm).toString();if(!name.toLowerCase(Locale.ROOT).contains(q.toLowerCase(Locale.ROOT)))continue;
            LinearLayout item=new LinearLayout(this);item.setGravity(Gravity.CENTER_VERTICAL);item.setPadding(dp(10),dp(9),dp(10),dp(9));ImageView icon=new ImageView(this);icon.setImageDrawable(ri.loadIcon(pm));item.addView(icon,new LinearLayout.LayoutParams(dp(38),dp(38)));
            TextView label=text(name,15,white);LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(0,-2,1);lp.leftMargin=dp(14);item.addView(label,lp);item.addView(text("›",24,muted));item.setOnClickListener(v->{try{startActivity(pm.getLaunchIntentForPackage(ri.activityInfo.packageName));}catch(Exception ignored){}});appsList.addView(item);
            View sep=new View(this);sep.setBackgroundColor(0xff242628);appsList.addView(sep,new LinearLayout.LayoutParams(-1,dp(1)));
        }
    }
    @Override public void onBackPressed(){if(drawer)showHome();else super.onBackPressed();}
    @Override protected void onDestroy(){super.onDestroy();if(clockTask!=null)handler.removeCallbacks(clockTask);}
}
