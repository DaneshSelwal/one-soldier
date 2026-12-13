package com.onesoldier.mygame;
import android.graphics.*;

public final class LifeDisplay {
    private static final Paint p=new Paint();
    private static final String[] numbers=new String[101];
    private static String extra="";
    private static int reserve;
    static {
        for(int i=0;i<=100;i++) numbers[i]=i+"%";
        p.setTypeface(Typeface.DEFAULT_BOLD);
    }
    public static void draw(Canvas c,Vitality v){
        if(v==null)return;
        int hp=Math.min(v.total,100);
        float u=c.getHeight()/360f, right=c.getWidth()-9*u, left=right-85*u;
        int color=hp>50?0xff72f79b:hp>25?0xffffcf50:0xffff6943;
        if(v.flash>0)color=0xffff7970;
        if(v.flash<0)color=0xffaffff8;
        p.setColor(0xf012202a);
        c.drawRect(left,8*u,right,24*u,p);
        p.setColor(color);
        c.drawRect(left+5*u,12*u,left+8*u,20*u,p);
        c.drawRect(left+2.5f*u,14.5f*u,left+10.5f*u,17.5f*u,p);
        for(int i=0;i<10;i++){
            float x=left+(13+i*4.6f)*u;
            p.setColor(0xff3b4c54); c.drawRect(x,12*u,x+3.8f*u,20*u,p);
            int fill=Math.max(0,Math.min(10,hp-10*i));
            p.setColor(color);c.drawRect(x,12*u,x+.38f*u*fill,20*u,p);
        }
        p.setColor(Color.WHITE);p.setTextAlign(Paint.Align.RIGHT);p.setTextSize(8*u);
        c.drawText(numbers[hp],right-2*u,19*u,p);
        if(v.total>100){
            if(reserve!=v.total-100){reserve=v.total-100;extra="+"+reserve+"%";}
            p.setColor(0xe412202a);
            c.drawRect(right-p.measureText(extra)-6*u,24*u,right,36*u,p);
            p.setColor(0xff77ebff);c.drawText(extra,right-3*u,33*u,p);
        }
    }
    public static void clouds(Canvas c,Vitality v){
        if(v==null)return;
        for(int i=0;i<v.life.length;i++){
            int t=v.life[i];if(t<=0)continue;
            float r=v.radius[i],phase=(150-t)*.035f;
            for(int j=0;j<11;j++){
                float a=j*2.4f+phase;
                float x=v.x[i]+(float)Math.cos(a)*r*.065f*j;
                float y=v.y[i]+(float)Math.sin(a)*r*.055f*j;
                p.setColor(j%2==0?0x80523571:0x80784f9b);
                p.setAlpha(Math.min(t*5,115));
                c.drawCircle(x,y,r*.48f,p);
            }
            p.setColor(0xfff3a4ff);p.setAlpha(Math.min(t*10,240));
            float u=r*.055f;
            c.drawRect(v.x[i]-u,v.y[i]-5*u,v.x[i]+u,v.y[i]+u,p);
            c.drawRect(v.x[i]-u,v.y[i]+2*u,v.x[i]+u,v.y[i]+4*u,p);
        }
    }
}
