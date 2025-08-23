package com.google.android.material.ripple;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.google.android.material.shape.C19006a;
import com.google.android.material.shape.MaterialShapeDrawable;
import wl3.C80033a;
import yl3.InterfaceC85712j;

/* loaded from: classes10.dex */
public class RippleDrawableCompat extends Drawable implements InterfaceC85712j {

    /* renamed from: d */
    public C18998b f62509d;

    @Override // android.graphics.drawable.Drawable
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public RippleDrawableCompat mutate() {
        this.f62509d = new C18998b(this.f62509d);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C18998b c18998b = this.f62509d;
        if (c18998b.f62511b) {
            c18998b.f62510a.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f62509d;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f62509d.f62510a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(@NonNull Rect rect) {
        super.onBoundsChange(rect);
        this.f62509d.f62510a.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(@NonNull int[] iArr) {
        boolean zOnStateChange = super.onStateChange(iArr);
        if (this.f62509d.f62510a.setState(iArr)) {
            zOnStateChange = true;
        }
        boolean zM252422e = C80033a.m252422e(iArr);
        C18998b c18998b = this.f62509d;
        if (c18998b.f62511b == zM252422e) {
            return zOnStateChange;
        }
        c18998b.f62511b = zM252422e;
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i14) {
        this.f62509d.f62510a.setAlpha(i14);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f62509d.f62510a.setColorFilter(colorFilter);
    }

    @Override // yl3.InterfaceC85712j
    public void setShapeAppearanceModel(@NonNull C19006a c19006a) {
        this.f62509d.f62510a.setShapeAppearanceModel(c19006a);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i14) {
        this.f62509d.f62510a.setTint(i14);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f62509d.f62510a.setTintList(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f62509d.f62510a.setTintMode(mode);
    }

    public RippleDrawableCompat(C19006a c19006a) {
        this(new C18998b(new MaterialShapeDrawable(c19006a)));
    }

    /* renamed from: com.google.android.material.ripple.RippleDrawableCompat$b */
    public static final class C18998b extends Drawable.ConstantState {

        /* renamed from: a */
        @NonNull
        public MaterialShapeDrawable f62510a;

        /* renamed from: b */
        public boolean f62511b;

        public C18998b(MaterialShapeDrawable materialShapeDrawable) {
            this.f62510a = materialShapeDrawable;
            this.f62511b = false;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RippleDrawableCompat newDrawable() {
            return new RippleDrawableCompat(new C18998b(this));
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        public C18998b(@NonNull C18998b c18998b) {
            this.f62510a = (MaterialShapeDrawable) c18998b.f62510a.getConstantState().newDrawable();
            this.f62511b = c18998b.f62511b;
        }
    }

    public RippleDrawableCompat(C18998b c18998b) {
        this.f62509d = c18998b;
    }
}
