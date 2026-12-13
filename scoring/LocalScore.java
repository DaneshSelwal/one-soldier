package com.onesoldier.mygame;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Bitmap;

public final class LocalScore {
    private final SharedPreferences prefs;
    private final String key;
    private final Paint paint = new Paint();
    private final RunScore run = new RunScore();
    private int points, best;
    private Bitmap labels;

    public LocalScore(Context context, String difficulty) {
        prefs = context.getSharedPreferences("local_points", Context.MODE_PRIVATE);
        key = "best_" + difficulty;
        best = prefs.getInt(key, 0);
        paint.setFilterBitmap(false);
        updateLabels();
    }

    public void waveCleared() { points = run.waveCleared(); }

    public void aircraftDown() {
        points = run.aircraftDown();
        if (points > best) {
            best = points;
            prefs.edit().putInt(key, best).apply();
        }
        updateLabels();
    }

    // Five columns by seven rows. Render only when points change.
    private static final String ALPHABET = "0123456789SCOREBT";
    private static final int[][] ROWS = {
        {14,17,19,21,25,17,14},{4,12,4,4,4,4,14},{14,17,1,2,4,8,31},
        {30,1,1,14,1,1,30},{2,6,10,18,31,2,2},{31,16,16,30,1,1,30},
        {14,16,16,30,17,17,14},{31,1,2,4,8,8,8},{14,17,17,14,17,17,14},
        {14,17,17,15,1,1,14},{15,16,16,14,1,1,30},{15,16,16,16,16,16,15},
        {14,17,17,17,17,17,14},{30,17,17,30,20,18,17},{31,16,16,30,16,16,31},
        {30,17,17,30,17,17,30},{31,4,4,4,4,4,4}
    };

    private void row(Canvas c,String text,int y,int color) {
        for(int pass=0;pass<3;pass++) {
            paint.setColor(pass==0?0xff091418:pass==1?0xff173924:color);
            int border=pass==2?0:1, shadow=pass==0?1:0;
            for(int i=0;i<text.length();i++) {
                int id=ALPHABET.indexOf(text.charAt(i));
                if(id<0) continue;
                for(int r=0;r<7;r++) for(int b=0;b<5;b++) {
                    if((ROWS[id][r] & (16>>b))==0) continue;
                    int left=1+i*7+b+shadow, top=y+r+shadow;
                    c.drawRect(left-border,top-border,left+1+border,top+1+border,paint);
                }
            }
        }
    }

    private void updateLabels() {
        int width=7*(6+Math.max(4,String.valueOf(best).length()))+2;
        if(labels==null || labels.getWidth()!=width) {
            labels=Bitmap.createBitmap(width,22,Bitmap.Config.ARGB_8888);
            labels.setDensity(Bitmap.DENSITY_NONE);
        }
        labels.eraseColor(0);
        Canvas c=new Canvas(labels);
        row(c,"SCORE "+points,1,0xfffffff2);
        row(c,"BEST  "+best,13,0xffffd238);
    }

    public void draw(Canvas canvas) {
        float scale=Math.min(canvas.getHeight()/380f,canvas.getWidth()/610f);
        canvas.save();
        canvas.translate(Math.round(canvas.getWidth()*.023f),Math.round(canvas.getHeight()*.026f));
        canvas.scale(scale,scale);
        canvas.drawBitmap(labels,0f,0f,paint);
        canvas.restore();
    }
}
