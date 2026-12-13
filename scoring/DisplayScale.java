package com.onesoldier.mygame;

import android.graphics.Bitmap;

/** Pixel art sampling at the surface's actual resolution. */
public final class DisplayScale {
    private DisplayScale() {}

    // Keep the middle of each texel solid, soften just the boundary where
    // adjacent pixels share a display pixel. This avoids jitter at 1.8x.
    private static int[] axis(int from, int to) {
        int[] map=new int[to];
        for (int i=0;i<to;i++) {
            double u=Math.max(0,(i+.5)*from/to-.5);
            int left=Math.min(from-1,(int)u);
            double weight=(u-left-.5)*to/from+.5;
            int blend=left==from-1?0:(int)Math.round(256*Math.max(0,Math.min(1,weight)));
            map[i]=(left<<9)|blend;
        }
        return map;
    }
    private static int mix(int a,int b,int t) {
        if(t==0||a==b)return a;
        if(t==256)return b;
        int l=(a>>>24)*(256-t), r=(b>>>24)*t, sum=l+r;
        if(sum<128)return 0;
        int red=(((a>>16)&255)*l+((b>>16)&255)*r+sum/2)/sum;
        int green=(((a>>8)&255)*l+((b>>8)&255)*r+sum/2)/sum;
        int blue=((a&255)*l+(b&255)*r+sum/2)/sum;
        return (((sum+128)>>8)<<24)|(red<<16)|(green<<8)|blue;
    }
    public static Bitmap sprite(Bitmap b,int w,int h) {
        int sw=b.getWidth(),sh=b.getHeight();
        if(w<=sw||h<=sh)return Bitmap.createScaledBitmap(b,Math.max(w,1),Math.max(h,1),true);
        int[] sx=axis(sw,w),sy=axis(sh,h);
        int[] src=new int[sw*sh],out=new int[w*h];
        b.getPixels(src,0,sw,0,0,sw,sh);
        for(int y=0;y<h;y++){
            int row=(sy[y]>>9)*sw, next=Math.min(row+sw,src.length-sw);
            for(int x=0;x<w;x++){
                int col=sx[x]>>9, right=Math.min(col+1,sw-1);
                int a=mix(src[row+col],src[row+right],sx[x]&511);
                int d=mix(src[next+col],src[next+right],sx[x]&511);
                out[y*w+x]=mix(a,d,sy[y]&511);
            }
        }
        Bitmap result=Bitmap.createBitmap(out,w,h,Bitmap.Config.ARGB_8888);
        result.setDensity(b.getDensity());
        return result;
    }

    // A restrained detail pass at texture load, never during the game loop.
    // Limit the change per channel to avoid halos on stars and cloud edges.
    private static int channel(int c,int l,int r,int a,int b){
        int delta=(4*c-l-r-a-b)/6;
        return Math.max(0,Math.min(255,c+Math.max(-10,Math.min(10,delta))));
    }
    static void sharpen(Bitmap b){
        if(b==null||!b.isMutable())return;
        int w=b.getWidth(),h=b.getHeight();
        int[] prev=new int[w],row=new int[w],next=new int[w],out=new int[w];
        b.getPixels(prev,0,w,0,0,w,1);
        b.getPixels(row,0,w,0,1,w,1);
        for(int y=1;y<h-1;y++){
            b.getPixels(next,0,w,0,y+1,w,1);
            for(int x=1;x<w-1;x++){
                int value=row[x]&0xff000000;
                for(int shift=0;shift<=16;shift+=8){
                    value|=channel((row[x]>>shift)&255,(row[x-1]>>shift)&255,
                        (row[x+1]>>shift)&255,(prev[x]>>shift)&255,(next[x]>>shift)&255)<<shift;
                }
                out[x]=value;
            }
            b.setPixels(out,1,w,1,y,w-2,1);
            int[] tmp=prev;prev=row;row=next;next=tmp;
        }
    }
}
