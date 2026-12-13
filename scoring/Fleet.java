package com.onesoldier.mygame;
import android.graphics.*;
import android.os.SystemClock;

public final class Fleet {
    private static final Paint p=new Paint(), tint=new Paint();
    private static final int[] signals={0xffff5343,0xffffbc22,0xff41aeff,0xff8cf457,0xfffe973a,0xff49daf9,0xfffaf2ec};
    private static final Bitmap[] ships=new Bitmap[7];
    private static final Paint[] skins=new Paint[5];
    private static final java.util.IdentityHashMap<Bitmap,Bitmap> painted=new java.util.IdentityHashMap<>();
    private static int palette=-1;
    private static final int[] stripe={0,0xfffa6124,0xffddfbff,0xffe6bc73,0xff8777de};
    private static Bitmap skin(Bitmap original,int theme,int id){
        if(theme!=palette){painted.clear();palette=theme;}
        Bitmap cached=painted.get(original);
        if(cached!=null)return cached;
        int w=original.getWidth(),h=original.getHeight();
        Bitmap b=Bitmap.createBitmap(w,h,Bitmap.Config.ARGB_8888);
        Canvas c=new Canvas(b);
        c.drawBitmap(original,null,new Rect(0,0,w,h),skins[theme]);
        Paint ink=new Paint();
        ink.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP));
        ink.setColor(stripe[theme]);ink.setAlpha(130);
        float dx=w/80f,dy=h/24f;
        for(int line=0;line<24;line++){
            float x;
            switch(theme){
                case 1:x=22+Math.abs(12-line);break;
                case 2:x=15+((line/4)%3)*5;break;
                case 3:x=24+line/2;break;
                default:x=15+line;
            }
            c.drawRect(x*dx,line*dy,(x+4)*dx,(line+1)*dy,ink);
            if(theme!=4)c.drawRect((x+10)*dx,line*dy,(x+12)*dx,(line+1)*dy,ink);
        }
        ink.setColor(signals[id]);
        c.drawRect(w*.40f,h*.52f,w*.47f,h*.75f,ink);
        if(painted.size()>48)painted.clear();
        painted.put(original,b);
        return b;
    }
    private static final Rect bounds=new Rect();
    static {
        int[] colors={0,0xffff8144,0xffbcf3ff,0xffffcc7e,0xffac95ff};
        for(int i=1;i<5;i++){
            skins[i]=new Paint();
            skins[i].setColorFilter(new LightingColorFilter(colors[i],i==2?0x24363c:0x0d0d16));
        }
        tint.setColorFilter(new PorterDuffColorFilter(0xffd773ff,PorterDuff.Mode.SRC_ATOP));
    }
    private static void block(Canvas c,int color,float x,float y,float w,float h){
        p.setColor(color);c.drawRect(x,y,x+w,y+h,p);
    }
    private static Bitmap ship(int id){
        if(ships[id]!=null)return ships[id];
        Bitmap b=Bitmap.createBitmap(80,24,Bitmap.Config.ARGB_8888);
        Canvas c=new Canvas(b);
        int light=signals[id];
        int cockpit=43+(id%3)*5;
        for(int x=0;x<80;x++){
            int span=40-Math.abs(40-x);
            int depth=(int)(Math.sqrt(span)*1.55);
            int top=14-depth/2,bottom=15+depth/2;
            if(id==0||id==2){top-=Math.max(0,9-x/3);bottom+=Math.max(0,5-x/4);}
            if(id==3||id==6){top-=span/10;bottom+=span/10;}
            if(id==4){top-=Math.max(0,7-Math.abs(20-x)/2);}
            block(c,0xff16203b,x,top,1,bottom-top+1);
            block(c,0xff625790,x,top+1,1,14-top);
            block(c,0xffb6b5ef,x,top,1,1);
            block(c,light,x,14,1,1);
        }
        p.setColor(0xff20294b);c.drawOval(cockpit-13,2,cockpit+11,14,p);
        p.setColor(light);c.drawOval(cockpit-11,3,cockpit+9,13,p);
        block(c,0xfff6ffff,cockpit,4,5,2);
        block(c,0xff443968,cockpit-14,11,28,3);
        for(int x=12;x<70;x+=10)block(c,light,x,16,4,2);
        if(id==6){block(c,0xff75fc94,35,7,9,3);block(c,0xff75fc94,38,4,3,9);}
        return ships[id]=b;
    }
    public static void draw(Canvas c,Bitmap b,Matrix matrix,Object object,boolean falling){
        int id;
        switch(object.getClass().getName()){
            case "d.fi":id=0;break;
            case "d.qe1":id=1;break;
            case "d.jq":id=2;break;
            case "d.pk1":id=3;break;
            case "d.uu1":id=4;break;
            case "d.uj":id=5;break;
            case "d.v82":id=6;break;
            default:c.drawBitmap(b,matrix,null);return;
        }
        int theme=Landscapes.map();
        int w=b.getWidth(),h=b.getHeight();
        int frame=(int)((SystemClock.uptimeMillis()/65)%8);
        c.save();c.concat(matrix);
        if(!falling&&(theme==0||id<=2)){
            float length=w*(.12f+.018f*((frame*5+id)%7));
            float cy=h*(theme==0?.60f:id==1?.71f:.68f);
            int glow=theme==0?0x9243dbff:0x9aff6c16;
            block(c,glow,-length,cy-h*.09f,length+w*.09f,h*.18f);
            block(c,theme==0?0xff51faff:0xffffbb42,-length*.72f,cy-h*.06f,length*.72f+w*.08f,h*.12f);
            block(c,0xfffff8da,-length*.37f,cy-h*.035f,length*.37f+w*.08f,h*.07f);
            block(c,glow,-length*1.23f,cy+(frame%3-1)*h*.08f,w*.035f,h*.05f);
        }
        bounds.set(0,0,w,h);
        if(theme==0){
            p.setAlpha(255);
            c.drawBitmap(ship(id),null,bounds,p);
            block(c,frame%2==0?0xffffffff:signals[id],w*.7f,h*.65f,w*.04f,h*.10f);
        }else c.drawBitmap(skin(b,theme,id),null,bounds,null);
        c.restore();
    }
    public static void smoke(Canvas c,Bitmap b,Matrix m){c.drawBitmap(b,m,tint);}
}
