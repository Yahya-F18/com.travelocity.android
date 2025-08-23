package com.google.maps.android.p156ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.google.maps.android.C19446R;
import p005a3.C0149a;

/* loaded from: classes10.dex */
class BubbleDrawable extends Drawable {

    /* renamed from: a */
    public final Drawable f64317a;

    /* renamed from: b */
    public final Drawable f64318b;

    /* renamed from: c */
    public int f64319c = -1;

    public BubbleDrawable(Context context) {
        this.f64318b = C0149a.getDrawable(context, C19446R.drawable.amu_bubble_mask);
        this.f64317a = C0149a.getDrawable(context, C19446R.drawable.amu_bubble_shadow);
    }

    /* renamed from: a */
    public void m54006a(int i14) {
        this.f64319c = i14;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f64318b.draw(canvas);
        canvas.drawColor(this.f64319c, PorterDuff.Mode.SRC_IN);
        this.f64317a.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        return this.f64318b.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i14) {
        throw new UnsupportedOperationException();
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i14, int i15, int i16, int i17) {
        this.f64318b.setBounds(i14, i15, i16, i17);
        this.f64317a.setBounds(i14, i15, i16, i17);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        throw new UnsupportedOperationException();
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(Rect rect) {
        this.f64318b.setBounds(rect);
        this.f64317a.setBounds(rect);
    }
}
