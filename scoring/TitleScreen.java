package com.onesoldier.mygame;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

public final class TitleScreen {
    public static void draw(Canvas canvas, Bitmap title) {
        int w=canvas.getWidth(),h=canvas.getHeight();
        float scale=Math.min((float)w/title.getWidth(),(float)h/title.getHeight());
        float x=(w-title.getWidth()*scale)/2, y=(h-title.getHeight()*scale)/2;
        canvas.drawColor(0xff050934);
        canvas.drawBitmap(title,null,new RectF(x,y,w-x,h-y),new Paint(Paint.FILTER_BITMAP_FLAG));
    }

    public static void finish(final android.view.View view) {
        if(view==null)return;
        final Runnable dismiss=new Runnable() {
            public void run(){
                if(view.getParent() instanceof android.view.ViewGroup)
                    ((android.view.ViewGroup)view.getParent()).removeView(view);
            }
        };
        view.setOnClickListener(new android.view.View.OnClickListener(){
            public void onClick(android.view.View v){
                v.animate().cancel();
                dismiss.run();
            }
        });
        view.animate().alpha(0f).setStartDelay(780).setDuration(170).withEndAction(dismiss).start();
    }
}
