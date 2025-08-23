package com.google.android.material.internal;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.google.android.material.C18818R;

/* loaded from: classes10.dex */
public class ForegroundLinearLayout extends LinearLayoutCompat {

    /* renamed from: s */
    public Drawable f62280s;

    /* renamed from: t */
    public final Rect f62281t;

    /* renamed from: u */
    public final Rect f62282u;

    /* renamed from: v */
    public int f62283v;

    /* renamed from: w */
    public boolean f62284w;

    /* renamed from: x */
    public boolean f62285x;

    public ForegroundLinearLayout(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.View
    public void draw(@NonNull Canvas canvas) {
        super.draw(canvas);
        Drawable drawable = this.f62280s;
        if (drawable != null) {
            if (this.f62285x) {
                this.f62285x = false;
                Rect rect = this.f62281t;
                Rect rect2 = this.f62282u;
                int right = getRight() - getLeft();
                int bottom = getBottom() - getTop();
                if (this.f62284w) {
                    rect.set(0, 0, right, bottom);
                } else {
                    rect.set(getPaddingLeft(), getPaddingTop(), right - getPaddingRight(), bottom - getPaddingBottom());
                }
                Gravity.apply(this.f62283v, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), rect, rect2);
                drawable.setBounds(rect2);
            }
            drawable.draw(canvas);
        }
    }

    @Override // android.view.View
    @TargetApi(21)
    public void drawableHotspotChanged(float f14, float f15) {
        super.drawableHotspotChanged(f14, f15);
        Drawable drawable = this.f62280s;
        if (drawable != null) {
            drawable.setHotspot(f14, f15);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f62280s;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        this.f62280s.setState(getDrawableState());
    }

    @Override // android.view.View
    public Drawable getForeground() {
        return this.f62280s;
    }

    @Override // android.view.View
    public int getForegroundGravity() {
        return this.f62283v;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f62280s;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z14, int i14, int i15, int i16, int i17) {
        super.onLayout(z14, i14, i15, i16, i17);
        this.f62285x = z14 | this.f62285x;
    }

    @Override // android.view.View
    public void onSizeChanged(int i14, int i15, int i16, int i17) {
        super.onSizeChanged(i14, i15, i16, i17);
        this.f62285x = true;
    }

    @Override // android.view.View
    public void setForeground(Drawable drawable) {
        Drawable drawable2 = this.f62280s;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
                unscheduleDrawable(this.f62280s);
            }
            this.f62280s = drawable;
            this.f62285x = true;
            if (drawable != null) {
                setWillNotDraw(false);
                drawable.setCallback(this);
                if (drawable.isStateful()) {
                    drawable.setState(getDrawableState());
                }
                if (this.f62283v == 119) {
                    drawable.getPadding(new Rect());
                }
            } else {
                setWillNotDraw(true);
            }
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.View
    public void setForegroundGravity(int i14) {
        if (this.f62283v != i14) {
            if ((8388615 & i14) == 0) {
                i14 |= 8388611;
            }
            if ((i14 & 112) == 0) {
                i14 |= 48;
            }
            this.f62283v = i14;
            if (i14 == 119 && this.f62280s != null) {
                this.f62280s.getPadding(new Rect());
            }
            requestLayout();
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f62280s;
    }

    public ForegroundLinearLayout(@NonNull Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        this.f62281t = new Rect();
        this.f62282u = new Rect();
        this.f62283v = 119;
        this.f62284w = true;
        this.f62285x = false;
        TypedArray typedArrayM51108i = C18975m.m51108i(context, attributeSet, C18818R.styleable.ForegroundLinearLayout, i14, 0, new int[0]);
        this.f62283v = typedArrayM51108i.getInt(C18818R.styleable.ForegroundLinearLayout_android_foregroundGravity, this.f62283v);
        Drawable drawable = typedArrayM51108i.getDrawable(C18818R.styleable.ForegroundLinearLayout_android_foreground);
        if (drawable != null) {
            setForeground(drawable);
        }
        this.f62284w = typedArrayM51108i.getBoolean(C18818R.styleable.ForegroundLinearLayout_foregroundInsidePadding, true);
        typedArrayM51108i.recycle();
    }
}
