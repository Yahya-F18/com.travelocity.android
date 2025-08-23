package com.google.android.material.progressindicator;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import p203e8.AbstractC24302b;
import ul3.AbstractC75962b;
import ul3.AbstractC75963c;
import ul3.C75964d;
import ul3.C75965e;
import ul3.C75966f;

/* loaded from: classes10.dex */
public final class IndeterminateDrawable<S extends AbstractC75962b> extends DrawableWithAnimatedVisibilityChange {

    /* renamed from: s */
    public AbstractC18995a<S> f62496s;

    /* renamed from: t */
    public AbstractC75963c<ObjectAnimator> f62497t;

    public IndeterminateDrawable(@NonNull Context context, @NonNull AbstractC75962b abstractC75962b, @NonNull AbstractC18995a<S> abstractC18995a, @NonNull AbstractC75963c<ObjectAnimator> abstractC75963c) {
        super(context, abstractC75962b);
        m51220x(abstractC18995a);
        m51219w(abstractC75963c);
    }

    @NonNull
    /* renamed from: t */
    public static IndeterminateDrawable<C75966f> m51216t(@NonNull Context context, @NonNull C75966f c75966f) {
        return new IndeterminateDrawable<>(context, c75966f, new C18996b(c75966f), c75966f.f307854g == 0 ? new C75964d(c75966f) : new C75965e(context, c75966f));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Rect rect = new Rect();
        if (getBounds().isEmpty() || !isVisible() || !canvas.getClipBounds(rect)) {
            return;
        }
        canvas.save();
        this.f62496s.m51229g(canvas, getBounds(), m51209h());
        this.f62496s.mo51225c(canvas, this.f62492p);
        int i14 = 0;
        while (true) {
            AbstractC75963c<ObjectAnimator> abstractC75963c = this.f62497t;
            int[] iArr = abstractC75963c.f307832c;
            if (i14 >= iArr.length) {
                canvas.restore();
                return;
            }
            AbstractC18995a<S> abstractC18995a = this.f62496s;
            Paint paint = this.f62492p;
            float[] fArr = abstractC75963c.f307831b;
            int i15 = i14 * 2;
            abstractC18995a.mo51224b(canvas, paint, fArr[i15], fArr[i15 + 1], iArr[i14]);
            i14++;
        }
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f62496s.mo51226d();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f62496s.mo51227e();
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getOpacity() {
        return super.getOpacity();
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange
    /* renamed from: i */
    public /* bridge */ /* synthetic */ boolean mo51187i() {
        return super.mo51187i();
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ boolean isRunning() {
        return super.isRunning();
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange
    /* renamed from: j */
    public /* bridge */ /* synthetic */ boolean mo51188j() {
        return super.mo51188j();
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange
    /* renamed from: k */
    public /* bridge */ /* synthetic */ boolean mo51189k() {
        return super.mo51189k();
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange
    /* renamed from: m */
    public /* bridge */ /* synthetic */ void mo51190m(@NonNull AbstractC24302b abstractC24302b) {
        super.mo51190m(abstractC24302b);
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange
    /* renamed from: q */
    public /* bridge */ /* synthetic */ boolean mo51191q(boolean z14, boolean z15, boolean z16) {
        return super.mo51191q(z14, z15, z16);
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange
    /* renamed from: r */
    public boolean mo51192r(boolean z14, boolean z15, boolean z16) {
        boolean zMo51192r = super.mo51192r(z14, z15, z16);
        if (!isRunning()) {
            this.f62497t.mo238006a();
        }
        this.f62482f.m238000a(this.f62480d.getContentResolver());
        if (!z14 || !z16) {
            return zMo51192r;
        }
        this.f62497t.mo238012g();
        return zMo51192r;
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange
    /* renamed from: s */
    public /* bridge */ /* synthetic */ boolean mo51193s(@NonNull AbstractC24302b abstractC24302b) {
        return super.mo51193s(abstractC24302b);
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAlpha(int i14) {
        super.setAlpha(i14);
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setVisible(boolean z14, boolean z15) {
        return super.setVisible(z14, z15);
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void start() {
        super.start();
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void stop() {
        super.stop();
    }

    @NonNull
    /* renamed from: u */
    public AbstractC75963c<ObjectAnimator> m51217u() {
        return this.f62497t;
    }

    @NonNull
    /* renamed from: v */
    public AbstractC18995a<S> m51218v() {
        return this.f62496s;
    }

    /* renamed from: w */
    public void m51219w(@NonNull AbstractC75963c<ObjectAnimator> abstractC75963c) {
        this.f62497t = abstractC75963c;
        abstractC75963c.m238010e(this);
    }

    /* renamed from: x */
    public void m51220x(@NonNull AbstractC18995a<S> abstractC18995a) {
        this.f62496s = abstractC18995a;
        abstractC18995a.m51228f(this);
    }
}
