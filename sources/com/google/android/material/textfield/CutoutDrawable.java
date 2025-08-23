package com.google.android.material.textfield;

import android.annotation.TargetApi;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.google.android.material.shape.C19006a;
import com.google.android.material.shape.MaterialShapeDrawable;

/* loaded from: classes10.dex */
class CutoutDrawable extends MaterialShapeDrawable {

    /* renamed from: B */
    @NonNull
    public C19051b f62907B;

    @TargetApi(18)
    public static class ImplApi18 extends CutoutDrawable {
        public ImplApi18(@NonNull C19051b c19051b) {
            super(c19051b);
        }

        @Override // com.google.android.material.shape.MaterialShapeDrawable
        /* renamed from: r */
        public void mo51309r(@NonNull Canvas canvas) {
            if (this.f62907B.f62908w.isEmpty()) {
                super.mo51309r(canvas);
                return;
            }
            canvas.save();
            canvas.clipOutRect(this.f62907B.f62908w);
            super.mo51309r(canvas);
            canvas.restore();
        }
    }

    /* renamed from: p0 */
    public static CutoutDrawable m51718p0(C19006a c19006a) {
        if (c19006a == null) {
            c19006a = new C19006a();
        }
        return m51719q0(new C19051b(c19006a, new RectF()));
    }

    /* renamed from: q0 */
    public static CutoutDrawable m51719q0(@NonNull C19051b c19051b) {
        return new ImplApi18(c19051b);
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    @NonNull
    public Drawable mutate() {
        this.f62907B = new C19051b(this.f62907B);
        return this;
    }

    /* renamed from: r0 */
    public boolean m51720r0() {
        return !this.f62907B.f62908w.isEmpty();
    }

    /* renamed from: s0 */
    public void m51721s0() {
        m51722t0(0.0f, 0.0f, 0.0f, 0.0f);
    }

    /* renamed from: t0 */
    public void m51722t0(float f14, float f15, float f16, float f17) {
        if (f14 == this.f62907B.f62908w.left && f15 == this.f62907B.f62908w.top && f16 == this.f62907B.f62908w.right && f17 == this.f62907B.f62908w.bottom) {
            return;
        }
        this.f62907B.f62908w.set(f14, f15, f16, f17);
        invalidateSelf();
    }

    /* renamed from: u0 */
    public void m51723u0(@NonNull RectF rectF) {
        m51722t0(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    /* renamed from: com.google.android.material.textfield.CutoutDrawable$b */
    public static final class C19051b extends MaterialShapeDrawable.C19005c {

        /* renamed from: w */
        @NonNull
        public final RectF f62908w;

        @Override // com.google.android.material.shape.MaterialShapeDrawable.C19005c, android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            CutoutDrawable cutoutDrawableM51719q0 = CutoutDrawable.m51719q0(this);
            cutoutDrawableM51719q0.invalidateSelf();
            return cutoutDrawableM51719q0;
        }

        public C19051b(@NonNull C19006a c19006a, @NonNull RectF rectF) {
            super(c19006a, null);
            this.f62908w = rectF;
        }

        public C19051b(@NonNull C19051b c19051b) {
            super(c19051b);
            this.f62908w = c19051b.f62908w;
        }
    }

    public CutoutDrawable(@NonNull C19051b c19051b) {
        super(c19051b);
        this.f62907B = c19051b;
    }
}
