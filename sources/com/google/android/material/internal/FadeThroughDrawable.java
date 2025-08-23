package com.google.android.material.internal;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;

/* loaded from: classes10.dex */
public class FadeThroughDrawable extends Drawable {

    /* renamed from: a */
    public final Drawable f62272a;

    /* renamed from: b */
    public final Drawable f62273b;

    /* renamed from: c */
    public final float[] f62274c;

    /* renamed from: d */
    public float f62275d;

    /* renamed from: a */
    public void m50956a(float f14) {
        if (this.f62275d != f14) {
            this.f62275d = f14;
            C18967e.m51074a(f14, this.f62274c);
            this.f62272a.setAlpha((int) (this.f62274c[0] * 255.0f));
            this.f62273b.setAlpha((int) (this.f62274c[1] * 255.0f));
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        this.f62272a.draw(canvas);
        this.f62273b.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return Math.max(this.f62272a.getIntrinsicHeight(), this.f62273b.getIntrinsicHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.max(this.f62272a.getIntrinsicWidth(), this.f62273b.getIntrinsicWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return Math.max(this.f62272a.getMinimumHeight(), this.f62273b.getMinimumHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return Math.max(this.f62272a.getMinimumWidth(), this.f62273b.getMinimumWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.f62272a.isStateful() || this.f62273b.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i14) {
        if (this.f62275d <= 0.5f) {
            this.f62272a.setAlpha(i14);
            this.f62273b.setAlpha(0);
        } else {
            this.f62272a.setAlpha(0);
            this.f62273b.setAlpha(i14);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i14, int i15, int i16, int i17) {
        super.setBounds(i14, i15, i16, i17);
        this.f62272a.setBounds(i14, i15, i16, i17);
        this.f62273b.setBounds(i14, i15, i16, i17);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f62272a.setColorFilter(colorFilter);
        this.f62273b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        return this.f62272a.setState(iArr) || this.f62273b.setState(iArr);
    }
}
