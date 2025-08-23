package com.google.android.material.progressindicator;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import nl3.C55414a;
import p203e8.AbstractC24302b;
import p335j4.AbstractC36113c;
import p335j4.C36114d;
import p335j4.C36115e;
import ul3.AbstractC75962b;
import ul3.C75966f;

/* loaded from: classes10.dex */
public final class DeterminateDrawable<S extends AbstractC75962b> extends DrawableWithAnimatedVisibilityChange {

    /* renamed from: x */
    public static final AbstractC36113c<DeterminateDrawable> f62473x = new C18991a("indicatorLevel");

    /* renamed from: s */
    public AbstractC18995a<S> f62474s;

    /* renamed from: t */
    public final C36115e f62475t;

    /* renamed from: u */
    public final C36114d f62476u;

    /* renamed from: v */
    public float f62477v;

    /* renamed from: w */
    public boolean f62478w;

    /* renamed from: com.google.android.material.progressindicator.DeterminateDrawable$a */
    public class C18991a extends AbstractC36113c<DeterminateDrawable> {
        public C18991a(String str) {
            super(str);
        }

        @Override // p335j4.AbstractC36113c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo51198a(DeterminateDrawable determinateDrawable) {
            return determinateDrawable.m51195x() * 10000.0f;
        }

        @Override // p335j4.AbstractC36113c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo51199b(DeterminateDrawable determinateDrawable, float f14) {
            determinateDrawable.m51197z(f14 / 10000.0f);
        }
    }

    public DeterminateDrawable(@NonNull Context context, @NonNull AbstractC75962b abstractC75962b, @NonNull AbstractC18995a<S> abstractC18995a) {
        super(context, abstractC75962b);
        this.f62478w = false;
        m51196y(abstractC18995a);
        C36115e c36115e = new C36115e();
        this.f62475t = c36115e;
        c36115e.m108141d(1.0f);
        c36115e.m108143f(50.0f);
        C36114d c36114d = new C36114d(this, f62473x);
        this.f62476u = c36114d;
        c36114d.m108136p(c36115e);
        m51211n(1.0f);
    }

    @NonNull
    /* renamed from: v */
    public static DeterminateDrawable<C75966f> m51185v(@NonNull Context context, @NonNull C75966f c75966f) {
        return new DeterminateDrawable<>(context, c75966f, new C18996b(c75966f));
    }

    /* renamed from: A */
    public void m51186A(float f14) {
        setLevel((int) (f14 * 10000.0f));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            canvas.save();
            this.f62474s.m51229g(canvas, getBounds(), m51209h());
            this.f62474s.mo51225c(canvas, this.f62492p);
            this.f62474s.mo51224b(canvas, this.f62492p, 0.0f, m51195x(), C55414a.m172598a(this.f62481e.f307826c[0], getAlpha()));
            canvas.restore();
        }
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f62474s.mo51226d();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f62474s.mo51227e();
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

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.f62476u.m108137q();
        m51197z(getLevel() / 10000.0f);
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

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i14) {
        if (this.f62478w) {
            this.f62476u.m108137q();
            m51197z(i14 / 10000.0f);
            return true;
        }
        this.f62476u.m108098h(m51195x() * 10000.0f);
        this.f62476u.m108132l(i14);
        return true;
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
        float fM238000a = this.f62482f.m238000a(this.f62480d.getContentResolver());
        if (fM238000a == 0.0f) {
            this.f62478w = true;
            return zMo51192r;
        }
        this.f62478w = false;
        this.f62475t.m108143f(50.0f / fM238000a);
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
    /* renamed from: w */
    public AbstractC18995a<S> m51194w() {
        return this.f62474s;
    }

    /* renamed from: x */
    public final float m51195x() {
        return this.f62477v;
    }

    /* renamed from: y */
    public void m51196y(@NonNull AbstractC18995a<S> abstractC18995a) {
        this.f62474s = abstractC18995a;
        abstractC18995a.m51228f(this);
    }

    /* renamed from: z */
    public final void m51197z(float f14) {
        this.f62477v = f14;
        invalidateSelf();
    }
}
