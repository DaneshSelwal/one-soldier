package com.onesoldier.mygame;

import android.content.Context;
import android.graphics.*;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ScrollView;
import android.widget.TextView;

/** The diagram uses fractions of the screenshot, independent of display size. */
public final class ControlsGuide extends View {
    private static final String[] ACTIONS = {
        "TOUCH AND HOLD", "SWIPE UP", "TAP TO AIM", "HOLD AND DRAG", "SCORE AND HEALTH"
    };
    private static final int[] COLORS = {
        0xffffb680, 0xffffd578, 0xffc7baff, 0xff66e5ff, 0xff7af3ca
    };
    private final Paint ink = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.FILTER_BITMAP_FLAG);
    private final RectF frame = new RectF();
    private Bitmap shot;
    private int page;

    public ControlsGuide(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public static void bind(View root, int page, int image) {
        root.setBackgroundColor(0xff091625);
        ControlsGuide diagram = root.findViewWithTag("scene");
        diagram.page = page;
        BitmapFactory.Options opts = new BitmapFactory.Options();
        opts.inScaled = false;
        opts.inSampleSize = 2;
        diagram.shot = BitmapFactory.decodeResource(root.getResources(), image, opts);
        diagram.invalidate();
        TextView gesture = root.findViewWithTag("gesture");
        gesture.setText(ACTIONS[page]);
        gesture.setTextColor(COLORS[page]);
        TextView counter = root.findViewWithTag("counter");
        counter.setText("0" + (page + 1) + "   /   05");
        TextView instructions = root.findViewWithTag("instructions");
        instructions.setTypeface(Typeface.DEFAULT);
        instructions.setTextSize(page == 4 ? 14 : 16);
        ScrollView copy = root.findViewWithTag("copy");
        copy.scrollTo(0, 0);
    }

    @Override protected void onVisibilityChanged(View view, int visibility) {
        super.onVisibilityChanged(view, visibility);
        if (visibility == GONE && view.getClass() == android.widget.LinearLayout.class) shot = null;
    }

    @Override protected void onDraw(Canvas canvas) {
        if (shot == null) return;
        float w = Math.min(getWidth() - 6, (getHeight() - 6) / .45f);
        if (w <= 0) return;
        canvas.save();
        canvas.translate((getWidth() - w) / 2, (getHeight() - w * .45f) / 2);
        canvas.scale(w / 1000f, w / 1000f);
        frame.set(0, 0, 1000, 450);
        ink.setColor(Color.WHITE);
        canvas.drawBitmap(shot, null, frame, ink);
        ink.setStyle(Paint.Style.STROKE);
        ink.setStrokeCap(Paint.Cap.ROUND);
        ink.setStrokeJoin(Paint.Join.ROUND);
        ink.setStrokeWidth(3);
        ink.setColor(COLORS[page]);
        canvas.drawRect(frame, ink);
        for (int pass = 0; pass < 2; pass++) {
            ink.setStrokeWidth(pass == 0 ? 13 : 6);
            ink.setColor(pass == 0 ? 0xc4081224 : 0xffffffff);
            switch (page) {
                case 0:
                    canvas.drawCircle(717, 292, 31, ink);
                    arrow(canvas, 545, 349, 669, 316);
                    break;
                case 1:
                    canvas.drawCircle(597, 320, 28, ink);
                    arrow(canvas, 597, 278, 597, 122);
                    break;
                case 2:
                    canvas.drawCircle(235, 119, 38, ink);
                    canvas.drawCircle(235, 119, 7, ink);
                    break;
                case 3:
                    canvas.drawCircle(499, 333, 30, ink);
                    arrow(canvas, 520, 358, 664, 416);
                    break;
                case 4:
                    canvas.drawRoundRect(12, 6, 92, 45, 6, 6, ink);
                    canvas.drawRoundRect(875, 6, 994, 36, 6, 6, ink);
                    break;
            }
        }
        canvas.restore();
    }

    private void arrow(Canvas c, float x, float y, float endX, float endY) {
        c.drawLine(x, y, endX, endY, ink);
        c.save();
        c.rotate((float)Math.toDegrees(Math.atan2(endY-y, endX-x)), endX, endY);
        c.drawLine(endX-23, endY-18, endX, endY, ink);
        c.drawLine(endX-23, endY+18, endX, endY, ink);
        c.restore();
    }

    public static View gamepad(Context context) {
        ScrollView scroll = new ScrollView(context);
        TextView keys = new TextView(context);
        int pad = Math.round(20 * context.getResources().getDisplayMetrics().density);
        keys.setPadding(pad, pad, pad, pad);
        keys.setBackgroundColor(0xff091625);
        keys.setTextColor(0xffdbe8f6);
        keys.setTextSize(16);
        keys.setText("Left stick     Move\nRight stick   Aim\nLeft trigger   Fire\nA + move     Dig");
        scroll.addView(keys);
        return scroll;
    }
}
