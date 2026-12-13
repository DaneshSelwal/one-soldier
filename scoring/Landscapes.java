package com.onesoldier.mygame;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.*;
import android.view.MotionEvent;
import android.view.View;
import java.io.InputStream;
import java.io.IOException;

public final class Landscapes {
    private static final String[] names={"Moon","Lava","Snow","Desert","Moonlight","Random"};
    private static final int[] accents={0xff85f0ff,0xffff925b,0xffbdedff,0xffffd173,0xffdec5ff,0xffffeda3};
    private static final Paint text=new Paint(Paint.ANTI_ALIAS_FLAG), art=new Paint(Paint.FILTER_BITMAP_FLAG);
    private static final Paint ground=new Paint(), horizon=new Paint(), lip=new Paint();
    private static final int[] haze={0x3884b3da,0x4fffaf78,0x40dcf8ff,0x40ffdc9c,0x526e98ff};
    private static final int[] rim={0xbbe0f6ff,0xeaffaa4f,0xf0f0ffff,0xeaffe09a,0xe0c4bcff};
    private static final Rect source=new Rect(),target=new Rect();
    private static final RectF rect=new RectF();
    private static final ColorMatrixColorFilter[] shades={new ColorMatrixColorFilter(new float[]{.34f,.55f,.11f,0,12,.34f,.55f,.11f,0,17,.34f,.55f,.11f,0,34,0,0,0,1,0}),
        filter(1.26f,.40f,.30f,10,4,14),new ColorMatrixColorFilter(new float[]{
            .42f,.45f,.09f,0,20, .28f,.58f,.10f,0,41, .26f,.46f,.22f,0,75, 0,0,0,1,0}),
        filter(1.36f,1.04f,.56f,48,23,9),filter(.55f,.56f,.98f,4,5,20)};
    private static ColorMatrixColorFilter filter(float r,float g,float b,int x,int y,int z){
        return new ColorMatrixColorFilter(new float[]{
          r,.6f*r,0,0,x, 0,g,.35f*g,0,y, 0,.6f*b,b,0,z, 0,0,0,1,0});
    }
    private static Bitmap atlas, moon, cache;
    private static int last=-1,generation;
    private static SharedPreferences prefs;
    private static volatile int selected;
    private static volatile int randomMap;
    static int map(){int choice=selected;return choice==5?randomMap:choice;}
    public static void startRun(){if(selected==5)randomMap=(randomMap+1+(int)(Math.random()*4))%5;}
    private static int pressed=-1;
    private static boolean available;
    private static String version="";
    private static void init(Context context){
        if(prefs!=null)return;
        try {
            version="v"+context.getPackageManager().getPackageInfo(context.getPackageName(),0).versionName;
        } catch(android.content.pm.PackageManager.NameNotFoundException ignored) {}
        prefs=context.getSharedPreferences("landscape",Context.MODE_PRIVATE);
        selected=Math.max(0,Math.min(5,prefs.getInt("theme",0)));
        try(InputStream stream=context.getAssets().open("landscapes.png");InputStream lunar=context.getAssets().open("lunar.png")){
            BitmapFactory.Options opts=new BitmapFactory.Options();
            opts.inMutable=true;
            atlas=BitmapFactory.decodeStream(stream,null,opts);
            moon=BitmapFactory.decodeStream(lunar,null,opts);
            DisplayScale.sharpen(atlas);
            DisplayScale.sharpen(moon);
        }catch(IOException e){android.util.Log.e("Landscape","Artwork unavailable",e);}
        text.setTypeface(Typeface.createFromAsset(context.getAssets(),"joystix.otf"));
        text.setTextAlign(Paint.Align.CENTER);
        available=atlas!=null && moon!=null;
    }
    public static void draw(Canvas canvas,Bitmap original,Bitmap terrain,Context context){
        init(context);
        int theme=map(),w=original.getWidth(),h=original.getHeight();
        if(!available){
            canvas.drawBitmap(original,0,0,null);
            return;
        }
        if(cache==null||cache.getWidth()!=w||cache.getHeight()!=h){
            cache=Bitmap.createBitmap(w,h,Bitmap.Config.ARGB_8888);
            cache.setDensity(Bitmap.DENSITY_NONE);
            last=-1;
        }
        if(theme!=last||generation!=terrain.getGenerationId()){
            Canvas out=new Canvas(cache);
            int sw=atlas.getWidth()/2,sh=atlas.getHeight()/2;
            int x=((theme-1)%2)*sw,y=((theme-1)/2)*sh;
            source.set(x+2,y+2,x+sw-2,y+sh-2);
            target.set(0,0,w,h);
            if(theme==0)out.drawBitmap(moon,null,target,art);
            else out.drawBitmap(atlas,source,target,art);
            // Keep the upper sky intact. Lift distant scenery behind the playable layer.
            if(theme!=last){
                horizon.setShader(new LinearGradient(0,h*.42f,0,h*.82f,
                    haze[theme]&0xffffff,haze[theme],Shader.TileMode.CLAMP));
                lip.setColorFilter(new PorterDuffColorFilter(rim[theme],PorterDuff.Mode.SRC_IN));
                ground.setColorFilter(shades[theme]);
            }
            out.drawRect(0,0,w,h,horizon);
            // Follow the live alpha mask, including newly dug slopes, without changing collision data.
            int rise=Math.max(1,Math.round(h/400f));
            target.offset(0,-rise);
            out.drawBitmap(terrain,null,target,lip);
            target.offset(0,rise);
            out.drawBitmap(terrain,null,target,ground);
            generation=terrain.getGenerationId();
            last=theme;
        }
        canvas.drawBitmap(cache,0,0,null);
    }
    // Normalized coordinates keep the same hit boxes on scaled surfaces.
    public static void menu(Canvas c){
        if(!available)return;
        float w=c.getWidth(),h=c.getHeight(),cell=w*.15f;
        float size=Math.min(h*.034f,cell*.083f);
        text.setTextSize(h*.022f);
        text.setTextAlign(Paint.Align.RIGHT);
        text.setColor(0xffc9d7e1);
        c.drawText(version,w*.948f,h*.071f,text);
        text.setTextAlign(Paint.Align.CENTER);
        text.setTextSize(size);
        text.setColor(0xffffefbe);
        c.drawText("THEME",w*.5f,h*.075f,text);
        for(int i=0;i<names.length;i++){
            float mid=w*.05f+(i+.5f)*cell;
            boolean active=selected==i;
            rect.set(mid-cell*.48f,h*.098f,mid+cell*.48f,h*.205f);
            text.setColor(active?accents[i]:0xff607282);
            c.drawRect(rect,text);
            rect.inset(h*.005f,h*.005f);
            text.setColor(active?accents[i]:0xff152333);
            c.drawRect(rect,text);
            text.setColor(active?0xff101f2e:accents[i]);
            c.drawText(names[i],mid,h*.1515f-(text.ascent()+text.descent())*.5f,text);
        }
    }
    private static int hit(View v,MotionEvent e){
        float x=e.getX()/v.getWidth(),y=e.getY()/v.getHeight();
        if(y<.09f||y>.217f||x<.05f||x>=.95f)return -1;
        return (int)((x-.05f)/.15f);
    }
    public static boolean touch(View v,MotionEvent e){
        if(!available)return false;
        int action=e.getActionMasked();
        if(action==MotionEvent.ACTION_DOWN)pressed=hit(v,e);
        if(pressed<0)return false;
        if(action==MotionEvent.ACTION_UP){
            if(hit(v,e)==pressed&&pressed<names.length){
                selected=pressed;
                if(selected==5)startRun();
                prefs.edit().putInt("theme",selected).apply();
            }
            pressed=-1;
        } else if(action==MotionEvent.ACTION_CANCEL)pressed=-1;
        return true;
    }
}
