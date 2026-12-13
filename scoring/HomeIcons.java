package com.onesoldier.mygame;

import android.content.res.Resources;
import android.graphics.*;

/** Draw at the actual menu resolution, once per cached button. */
public final class HomeIcons {
    private HomeIcons() {}

    public static Bitmap decodeResource(Resources resources, int id) {
        String name = resources.getResourceEntryName(id);
        String label;
        int accent;
        switch (name) {
            case "button_play": label = "PLAY"; accent = 0xff56f4bd; break;
            case "button_controls": label = "CONTROLS"; accent = 0xff75deff; break;
            case "button_settings": label = "SETTINGS"; accent = 0xffffcb6f; break;
            case "button_exit": label = "CLOSE"; accent = 0xffff827e; break;
            default: return BitmapFactory.decodeResource(resources, id);
        }
        BitmapFactory.Options bounds = new BitmapFactory.Options();
        bounds.inJustDecodeBounds = true;
        BitmapFactory.decodeResource(resources, id, bounds);
        int dpi = resources.getDisplayMetrics().densityDpi;
        int sourceDpi = bounds.inDensity > 0 ? bounds.inDensity : dpi;
        int size = Math.max(1, Math.round(bounds.outWidth * (float)dpi / sourceDpi));
        Bitmap tile = Bitmap.createBitmap(resources.getDisplayMetrics(), size, size, Bitmap.Config.ARGB_8888);
        Canvas c = new Canvas(tile);
        c.scale(size / 64f, size / 64f);
        Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
        c.drawColor(0xff081321);
        p.setColor(accent);
        c.drawRect(1, 1, 63, 63, p);
        p.setShader(new LinearGradient(0, 3, 0, 61, 0xff20384e, 0xff091729, Shader.TileMode.CLAMP));
        c.drawRect(2, 2, 62, 62, p);
        p.setShader(null);
        c.drawRect(22, 1, 42, 4, p);
        p.setStrokeWidth(3.5f);
        p.setStrokeCap(Paint.Cap.ROUND);
        switch (label) {
            case "PLAY":
                p.setStyle(Paint.Style.STROKE);
                c.drawCircle(32, 26, 15, p);
                p.setStyle(Paint.Style.FILL);
                Path arrow = new Path();
                arrow.moveTo(28, 18); arrow.lineTo(41, 26); arrow.lineTo(28, 34); arrow.close();
                c.drawPath(arrow, p);
                break;
            case "CONTROLS":
                c.drawRoundRect(12, 15, 52, 38, 9, 9, p);
                p.setColor(0xff112339);
                c.drawRect(17, 25, 29, 28, p);
                c.drawRect(21.5f, 20.5f, 24.5f, 32.5f, p);
                c.drawCircle(39, 29, 2.6f, p);
                c.drawCircle(45, 23, 2.6f, p);
                break;
            case "SETTINGS":
                for (int i = 0; i < 3; i++) {
                    int y = 15 + i * 11;
                    int x = i == 1 ? 41 : 24;
                    c.drawLine(17, y, 47, y, p);
                    c.drawCircle(x, y, 5, p);
                    p.setColor(0xff14263a);
                    c.drawCircle(x, y, 2, p);
                    p.setColor(accent);
                }
                break;
            default:
                p.setStyle(Paint.Style.STROKE);
                c.drawArc(18, 13, 46, 41, -55, 290, false, p);
                c.drawLine(32, 10, 32, 26, p);
        }
        p.setStyle(Paint.Style.FILL);
        p.setColor(Color.WHITE);
        p.setTextAlign(Paint.Align.CENTER);
        p.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
        p.setTextSize(10);
        p.setTextScaleX(Math.min(1f, 54f / p.measureText(label)));
        c.drawText(label, 32, 56, p);
        return tile;
    }
}
