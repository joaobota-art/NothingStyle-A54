package com.nothingstyle.a54;

import android.app.*;
import android.os.*;
import android.content.*;
import android.content.pm.*;
import android.graphics.*;
import android.graphics.drawable.*;
import android.view.*;
import android.view.inputmethod.InputMethodManager;
import android.widget.*;
import android.text.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class MainActivity extends Activity {
    private static final int BG=0xff08090a, PANEL=0xff151719, PANEL2=0xff1d2022, WHITE=0xfff4f4f1, MUTED=0xff85898b, RED=0xffe33b35, LINE=0xff292c2e;
    private LinearLayout root, appList;
    private EditText search;
    private Handler handler=new Handler();
    private Runnable ticker;
    private boolean drawer=false;
    private int dp(float v){return (int)(v*getResources().getDisplayMetrics().density+.5f);}
    private GradientDrawable shape(int color,int radius){GradientDrawable d=new GradientDrawable();d.setColor(color);d.setCornerRadius(dp(radius));return d;}
    private GradientDrawable stroke(int color,int radius,int border){GradientDrawable d=shape(color,radius);d.setStroke(dp(1),border);return d;}
    private TextView label(String s,int size,int color){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);t.setIncludeFontPadding(false);t.setTypeface(Typeface.create("sans-serif",Typeface.NORMAL));return t;}
    private TextView mono(String s,int size,int color){TextView t=label(s,size,color);t.setTypeface(Typeface.create("monospace",Typeface.NORMAL));return t;}
    private LinearLayout column(){LinearLayout l=new LinearLayout(this);l.setOrientation(1);return l;}
    private LinearLayout.LayoutParams lp(int w,int h){return new LinearLayout.LayoutParams(w<0?w:dp(w),h<0?h:dp(h));}
    @Override public void onCreate(Bundle b){super.onCreate(b);getWindow().setStatusBarColor(BG);getWindow().setNavigationBarColor(BG);getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR & 0);showHome();}
    private void base(){
        root=column();root.setPadding(dp(22),dp(17),dp(22),dp(14));root.setBackgroundColor(BG);
        ScrollView scroll=new ScrollView(this);scroll.setFillViewport(true);scroll.setClipToPadding(false);scroll.addView(root);
        setContentView(scroll);
        LinearLayout top=new LinearLayout(this);top.setGravity(Gravity.CENTER_VERTICAL);
        TextView glyph=mono("◉",23,WHITE);top.addView(glyph,lp(30,30));
        TextView brand=label("NOTHING",13,WHITE);brand.setTypeface(null,Typeface.BOLD);brand.setLetterSpacing(.18f);top.addView(brand,new LinearLayout.LayoutParams(0,dp(30),1));
        TextView model=mono("A54  /  01",10,MUTED);top.addView(model);
        root.addView(top);
        View rule=new View(this);rule.setBackgroundColor(LINE);LinearLayout.LayoutParams rp=lp(-1,1);rp.topMargin=dp(12);root.addView(rule,rp);
    }
    private void gap(LinearLayout parent,int h){parent.addView(new View(this),lp(1,h));}
    private void showHome(){
        drawer=false;base();
        TextView date=mono(new SimpleDateFormat("EEE, dd MMM",Locale.ENGLISH).format(new Date()).toUpperCase(Locale.ENGLISH),11,MUTED);
        LinearLayout.LayoutParams datep=lp(-1,-2);datep.topMargin=dp(27);root.addView(date,datep);
        DotClock clock=new DotClock(this);LinearLayout.LayoutParams cp=lp(-1,112);cp.topMargin=dp(7);root.addView(clock,cp);
        ticker=()->{clock.invalidate();if(!drawer)handler.postDelayed(ticker,1000);};handler.removeCallbacksAndMessages(null);handler.post(ticker);
        LinearLayout status=new LinearLayout(this);status.setGravity(Gravity.CENTER_VERTICAL);
        View dot=new View(this);dot.setBackground(shape(RED,10));status.addView(dot,lp(6,6));
        TextView statusText=mono("  SYSTEM ONLINE",9,MUTED);status.addView(statusText);
        status.addView(new View(this),new LinearLayout.LayoutParams(0,1,1));
        status.addView(mono("ONE UI  /  ANDROID",9,MUTED));
        LinearLayout.LayoutParams stp=lp(-1,20);stp.topMargin=dp(2);root.addView(status,stp);
        gap(root,24);
        LinearLayout batteryCard=column();batteryCard.setPadding(dp(16),dp(15),dp(16),dp(15));batteryCard.setBackground(stroke(PANEL,18,LINE));
        LinearLayout row=new LinearLayout(this);row.setGravity(Gravity.CENTER_VERTICAL);
        TextView btitle=label("BATERIA",10,MUTED);btitle.setLetterSpacing(.15f);row.addView(btitle,new LinearLayout.LayoutParams(0,dp(22),1));
        int level=battery();row.addView(mono(level+"%",17,WHITE));batteryCard.addView(row);
        View track=new View(this);track.setBackground(shape(0xff303436,5));LinearLayout.LayoutParams tp=lp(-1,5);tp.topMargin=dp(12);batteryCard.addView(track,tp);
        View fill=new View(this);fill.setBackground(shape(level<20?RED:WHITE,5));FrameLayout bar=new FrameLayout(this);bar.addView(track);FrameLayout.LayoutParams fp=new FrameLayout.LayoutParams(Math.max(dp(4),(int)(getResources().getDisplayMetrics().widthPixels-getResources().getDisplayMetrics().density*76)*level/100),dp(5),Gravity.LEFT|Gravity.TOP);bar.addView(fill,fp);
        batteryCard.removeView(track);batteryCard.addView(bar,tp);
        TextView device=label("GALAXY A54  ·  5G",10,MUTED);LinearLayout.LayoutParams devp=lp(-1,-2);devp.topMargin=dp(11);batteryCard.addView(device,devp);
        LinearLayout.LayoutParams bp=lp(-1,-2);root.addView(batteryCard,bp);
        gap(root,25);
        LinearLayout section=new LinearLayout(this);section.setGravity(Gravity.CENTER_VERTICAL);
        TextView quick=label("ACESSO RÁPIDO",10,MUTED);quick.setLetterSpacing(.16f);section.addView(quick,new LinearLayout.LayoutParams(0,dp(20),1));section.addView(mono("04",9,MUTED));root.addView(section);
        gap(root,9);
        LinearLayout grid=new LinearLayout(this);grid.setOrientation(1);
        LinearLayout r1=new LinearLayout(this);addTile(r1,"◌","TELEFONE","Chamadas",()->launch("com.samsung.android.dialer"));addTile(r1,"▣","CÂMARA","Fotografar",()->launch("com.sec.android.app.camera"));grid.addView(r1);
        gap(grid,8);
        LinearLayout r2=new LinearLayout(this);addTile(r2,"✉","MENSAGENS","Conversas",()->launch("com.google.android.apps.messaging"));addTile(r2,"⚙","DEFINIÇÕES","Sistema",()->startActivity(new Intent(android.provider.Settings.ACTION_SETTINGS)));grid.addView(r2);
        root.addView(grid);
        gap(root,20);
        TextView apps=label("ABRIR GAVETA DE APLICAÇÕES  ↗",10,WHITE);apps.setGravity(Gravity.CENTER);apps.setPadding(0,dp(15),0,dp(15));apps.setBackground(stroke(PANEL,14,LINE));apps.setOnClickListener(v->showDrawer());root.addView(apps);
        TextView footer=mono("DESLIZA PARA CIMA  ·  NOTHING STYLE",8,MUTED);footer.setGravity(Gravity.CENTER);LinearLayout.LayoutParams f=lp(-1,30);f.topMargin=dp(8);root.addView(footer,f);
        root.setOnTouchListener(new View.OnTouchListener(){float y;public boolean onTouch(View v,MotionEvent e){if(e.getAction()==MotionEvent.ACTION_DOWN){y=e.getY();return false;}if(e.getAction()==MotionEvent.ACTION_UP&&y-e.getY()>dp(35)){showDrawer();return true;}return false;}});
    }
    private void addTile(LinearLayout row,String symbol,String title,String sub,Runnable action){
        LinearLayout tile=column();tile.setPadding(dp(14),dp(13),dp(10),dp(12));tile.setBackground(stroke(PANEL,15,LINE));
        TextView icon=mono(symbol,22,WHITE);tile.addView(icon,lp(-1,28));
        TextView t=label(title,10,WHITE);t.setTypeface(null,Typeface.BOLD);t.setLetterSpacing(.08f);LinearLayout.LayoutParams tP=lp(-1,-2);tP.topMargin=dp(9);tile.addView(t,tP);
        TextView s=label(sub,9,MUTED);LinearLayout.LayoutParams sP=lp(-1,-2);sP.topMargin=dp(4);tile.addView(s,sP);
        LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(0,dp(91),1);p.rightMargin=dp(5);p.leftMargin=dp(5);row.addView(tile,p);tile.setOnClickListener(v->action.run());
    }
    private void launch(String pkg){try{Intent i=getPackageManager().getLaunchIntentForPackage(pkg);if(i!=null)startActivity(i);else Toast.makeText(this,"Aplicação não encontrada",Toast.LENGTH_SHORT).show();}catch(Exception e){Toast.makeText(this,"Não foi possível abrir",Toast.LENGTH_SHORT).show();}}
    private int battery(){try{Intent i=registerReceiver(null,new IntentFilter(Intent.ACTION_BATTERY_CHANGED));return i==null?0:i.getIntExtra("level",0);}catch(Exception e){return 0;}}
    private void showDrawer(){
        drawer=true;handler.removeCallbacks(ticker);base();
        LinearLayout titleRow=new LinearLayout(this);titleRow.setGravity(Gravity.CENTER_VERTICAL);
        TextView title=label("APLICAÇÕES",26,WHITE);title.setTypeface(Typeface.create("sans-serif-light",0));titleRow.addView(title,new LinearLayout.LayoutParams(0,dp(42),1));
        TextView count=mono("A54",10,MUTED);titleRow.addView(count);LinearLayout.LayoutParams tr=lp(-1,42);tr.topMargin=dp(22);root.addView(titleRow,tr);
        search=new EditText(this);search.setSingleLine(true);search.setTextColor(WHITE);search.setHintTextColor(MUTED);search.setHint("⌕   Pesquisar aplicações");search.setTextSize(14);search.setPadding(dp(14),0,dp(14),0);search.setBackground(stroke(PANEL2,13,LINE));search.setImeOptions(3);
        LinearLayout.LayoutParams sp=lp(-1,48);sp.topMargin=dp(14);root.addView(search,sp);
        ScrollView scroll=new ScrollView(this);appList=column();scroll.addView(appList);LinearLayout.LayoutParams sc=lp(-1,-2);sc.topMargin=dp(12);root.addView(scroll,sc);
        populate("");search.addTextChangedListener(new TextWatcher(){public void beforeTextChanged(CharSequence s,int st,int c,int a){}public void onTextChanged(CharSequence s,int st,int before,int count){populate(s.toString());}public void afterTextChanged(Editable e){}});
        TextView back=label("←  VOLTAR AO ECRÃ INICIAL",10,WHITE);back.setGravity(Gravity.CENTER);back.setPadding(0,dp(17),0,dp(17));back.setOnClickListener(v->showHome());LinearLayout.LayoutParams b=lp(-1,48);b.topMargin=dp(12);root.addView(back,b);
    }
    private void populate(String q){
        appList.removeAllViews();PackageManager pm=getPackageManager();Intent intent=new Intent(Intent.ACTION_MAIN,null);intent.addCategory(Intent.CATEGORY_LAUNCHER);
        List<ResolveInfo> list=pm.queryIntentActivities(intent,0);Collections.sort(list,(a,b)->String.CASE_INSENSITIVE_ORDER.compare(a.loadLabel(pm).toString(),b.loadLabel(pm).toString()));
        int n=0;for(ResolveInfo ri:list){String name=ri.loadLabel(pm).toString();if(!name.toLowerCase(Locale.ROOT).contains(q.toLowerCase(Locale.ROOT)))continue;n++;
            LinearLayout item=new LinearLayout(this);item.setGravity(Gravity.CENTER_VERTICAL);item.setPadding(dp(9),dp(10),dp(9),dp(10));
            ImageView icon=new ImageView(this);icon.setImageDrawable(ri.loadIcon(pm));icon.setColorFilter(new ColorMatrixColorFilter(new ColorMatrix(new float[]{.33f,.33f,.33f,0,0,.33f,.33f,.33f,0,0,.33f,.33f,.33f,0,0,0,0,0,1,0})));item.addView(icon,lp(36,36));
            TextView nameView=label(name,14,WHITE);LinearLayout.LayoutParams np=new LinearLayout.LayoutParams(0,dp(42),1);np.leftMargin=dp(14);item.addView(nameView,np);
            item.addView(mono("↗",15,MUTED));item.setOnClickListener(v->{try{startActivity(pm.getLaunchIntentForPackage(ri.activityInfo.packageName));}catch(Exception ignored){}});
            appList.addView(item);View line=new View(this);line.setBackgroundColor(LINE);appList.addView(line,lp(-1,1));
        }
        if(n==0){TextView empty=label("Nenhuma aplicação encontrada",12,MUTED);empty.setPadding(dp(10),dp(20),0,dp(20));appList.addView(empty);}
    }
    @Override public void onBackPressed(){if(drawer)showHome();else super.onBackPressed();}
    @Override protected void onDestroy(){super.onDestroy();handler.removeCallbacksAndMessages(null);}
    private class DotClock extends View {
        private final String[] digits={"111101101101111","010110010010111","111001111100111","111001111001111","101101111001001","111100111001111","111100111101111","111001001001001","111101111101111","111101111001111"};
        private final Paint p=new Paint(3);
        DotClock(Context c){super(c);}
        protected void onDraw(Canvas c){super.onDraw(c);String time=new SimpleDateFormat("HH:mm",Locale.getDefault()).format(new Date());float unit=dp(5.1f),gap=unit*.72f,digitGap=unit*1.35f;float total=4*(3*unit+2*gap)+digitGap+2*(unit+gap);float scale=Math.min(1f,(getWidth()-dp(4))/total);unit*=scale;gap*=scale;digitGap*=scale;float width=4*(3*unit+2*gap)+digitGap+2*(unit+gap);float x=(getWidth()-width)/2f;float y=dp(8);p.setColor(WHITE);p.setStyle(Paint.Style.FILL);
            for(int i=0;i<5;i++){char ch=time.charAt(i);if(ch==':'){for(int yy=1;yy<=3;yy+=2)c.drawCircle(x+unit*.55f,y+yy*(unit+gap),unit*.34f,p);x+=unit+gap+digitGap;continue;}String bits=digits[ch-'0'];for(int k=0;k<15;k++)if(bits.charAt(k)=='1')c.drawCircle(x+(k%3)*(unit+gap)+unit/2,y+(k/3)*(unit+gap)+unit/2,unit*.43f,p);x+=3*unit+2*gap+digitGap;}}
    }
}