package p315ia;

import android.view.Choreographer;
import com.airbnb.lottie.C8608c;
import com.airbnb.lottie.C8619h;

/* compiled from: LottieValueAnimator.java */
/* renamed from: ia.e */
/* loaded from: classes12.dex */
public class ChoreographerFrameCallbackC33941e extends AbstractC33937a implements Choreographer.FrameCallback {

    /* renamed from: o */
    public C8619h f128744o;

    /* renamed from: g */
    public float f128736g = 1.0f;

    /* renamed from: h */
    public boolean f128737h = false;

    /* renamed from: i */
    public long f128738i = 0;

    /* renamed from: j */
    public float f128739j = 0.0f;

    /* renamed from: k */
    public float f128740k = 0.0f;

    /* renamed from: l */
    public int f128741l = 0;

    /* renamed from: m */
    public float f128742m = -2.14748365E9f;

    /* renamed from: n */
    public float f128743n = 2.14748365E9f;

    /* renamed from: p */
    public boolean f128745p = false;

    /* renamed from: q */
    public boolean f128746q = false;

    /* renamed from: A */
    public void m100968A(float f14) {
        if (this.f128739j == f14) {
            return;
        }
        float fM100994b = C33943g.m100994b(f14, m100981o(), m100980n());
        this.f128739j = fM100994b;
        if (this.f128746q) {
            fM100994b = (float) Math.floor(fM100994b);
        }
        this.f128740k = fM100994b;
        this.f128738i = 0L;
        m100959h();
    }

    /* renamed from: B */
    public void m100969B(float f14) {
        m100970C(this.f128742m, f14);
    }

    /* renamed from: C */
    public void m100970C(float f14, float f15) {
        if (f14 > f15) {
            throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f14), Float.valueOf(f15)));
        }
        C8619h c8619h = this.f128744o;
        float fM34862p = c8619h == null ? -3.4028235E38f : c8619h.m34862p();
        C8619h c8619h2 = this.f128744o;
        float fM34852f = c8619h2 == null ? Float.MAX_VALUE : c8619h2.m34852f();
        float fM100994b = C33943g.m100994b(f14, fM34862p, fM34852f);
        float fM100994b2 = C33943g.m100994b(f15, fM34862p, fM34852f);
        if (fM100994b == this.f128742m && fM100994b2 == this.f128743n) {
            return;
        }
        this.f128742m = fM100994b;
        this.f128743n = fM100994b2;
        m100968A((int) C33943g.m100994b(this.f128740k, fM100994b, fM100994b2));
    }

    /* renamed from: D */
    public void m100971D(int i14) {
        m100970C(i14, (int) this.f128743n);
    }

    /* renamed from: E */
    public void m100972E(float f14) {
        this.f128736g = f14;
    }

    /* renamed from: F */
    public void m100973F(boolean z14) {
        this.f128746q = z14;
    }

    /* renamed from: G */
    public final void m100974G() {
        if (this.f128744o == null) {
            return;
        }
        float f14 = this.f128740k;
        if (f14 < this.f128742m || f14 > this.f128743n) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.f128742m), Float.valueOf(this.f128743n), Float.valueOf(this.f128740k)));
        }
    }

    @Override // p315ia.AbstractC33937a
    /* renamed from: a */
    public void mo100953a() {
        super.mo100953a();
        m100954c(m100983q());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void cancel() {
        mo100953a();
        m100987v();
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j14) {
        m100986u();
        if (this.f128744o == null || !isRunning()) {
            return;
        }
        C8608c.m34835a("LottieValueAnimator#doFrame");
        float fM100979m = (this.f128738i != 0 ? j14 - r1 : 0L) / m100979m();
        float f14 = this.f128739j;
        if (m100983q()) {
            fM100979m = -fM100979m;
        }
        float f15 = f14 + fM100979m;
        boolean zM100996d = C33943g.m100996d(f15, m100981o(), m100980n());
        float f16 = this.f128739j;
        float fM100994b = C33943g.m100994b(f15, m100981o(), m100980n());
        this.f128739j = fM100994b;
        if (this.f128746q) {
            fM100994b = (float) Math.floor(fM100994b);
        }
        this.f128740k = fM100994b;
        this.f128738i = j14;
        if (!this.f128746q || this.f128739j != f16) {
            m100959h();
        }
        if (!zM100996d) {
            if (getRepeatCount() == -1 || this.f128741l < getRepeatCount()) {
                m100956e();
                this.f128741l++;
                if (getRepeatMode() == 2) {
                    this.f128737h = !this.f128737h;
                    m100990y();
                } else {
                    float fM100980n = m100983q() ? m100980n() : m100981o();
                    this.f128739j = fM100980n;
                    this.f128740k = fM100980n;
                }
                this.f128738i = j14;
            } else {
                float fM100981o = this.f128736g < 0.0f ? m100981o() : m100980n();
                this.f128739j = fM100981o;
                this.f128740k = fM100981o;
                m100987v();
                m100954c(m100983q());
            }
        }
        m100974G();
        C8608c.m34836b("LottieValueAnimator#doFrame");
    }

    @Override // android.animation.ValueAnimator
    public float getAnimatedFraction() {
        float fM100981o;
        float fM100980n;
        float fM100981o2;
        if (this.f128744o == null) {
            return 0.0f;
        }
        if (m100983q()) {
            fM100981o = m100980n() - this.f128740k;
            fM100980n = m100980n();
            fM100981o2 = m100981o();
        } else {
            fM100981o = this.f128740k - m100981o();
            fM100980n = m100980n();
            fM100981o2 = m100981o();
        }
        return fM100981o / (fM100980n - fM100981o2);
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(m100977k());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        C8619h c8619h = this.f128744o;
        if (c8619h == null) {
            return 0L;
        }
        return (long) c8619h.m34850d();
    }

    /* renamed from: i */
    public void m100975i() {
        this.f128744o = null;
        this.f128742m = -2.14748365E9f;
        this.f128743n = 2.14748365E9f;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.f128745p;
    }

    /* renamed from: j */
    public void m100976j() {
        m100987v();
        m100954c(m100983q());
    }

    /* renamed from: k */
    public float m100977k() {
        C8619h c8619h = this.f128744o;
        if (c8619h == null) {
            return 0.0f;
        }
        return (this.f128740k - c8619h.m34862p()) / (this.f128744o.m34852f() - this.f128744o.m34862p());
    }

    /* renamed from: l */
    public float m100978l() {
        return this.f128740k;
    }

    /* renamed from: m */
    public final float m100979m() {
        C8619h c8619h = this.f128744o;
        if (c8619h == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / c8619h.m34855i()) / Math.abs(this.f128736g);
    }

    /* renamed from: n */
    public float m100980n() {
        C8619h c8619h = this.f128744o;
        if (c8619h == null) {
            return 0.0f;
        }
        float f14 = this.f128743n;
        return f14 == 2.14748365E9f ? c8619h.m34852f() : f14;
    }

    /* renamed from: o */
    public float m100981o() {
        C8619h c8619h = this.f128744o;
        if (c8619h == null) {
            return 0.0f;
        }
        float f14 = this.f128742m;
        return f14 == -2.14748365E9f ? c8619h.m34862p() : f14;
    }

    /* renamed from: p */
    public float m100982p() {
        return this.f128736g;
    }

    /* renamed from: q */
    public final boolean m100983q() {
        return m100982p() < 0.0f;
    }

    /* renamed from: r */
    public void m100984r() {
        m100987v();
        m100955d();
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i14) {
        super.setRepeatMode(i14);
        if (i14 == 2 || !this.f128737h) {
            return;
        }
        this.f128737h = false;
        m100990y();
    }

    /* renamed from: t */
    public void m100985t() {
        this.f128745p = true;
        m100958g(m100983q());
        m100968A((int) (m100983q() ? m100980n() : m100981o()));
        this.f128738i = 0L;
        this.f128741l = 0;
        m100986u();
    }

    /* renamed from: u */
    public void m100986u() {
        if (isRunning()) {
            m100988w(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    /* renamed from: v */
    public void m100987v() {
        m100988w(true);
    }

    /* renamed from: w */
    public void m100988w(boolean z14) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z14) {
            this.f128745p = false;
        }
    }

    /* renamed from: x */
    public void m100989x() {
        this.f128745p = true;
        m100986u();
        this.f128738i = 0L;
        if (m100983q() && m100978l() == m100981o()) {
            m100968A(m100980n());
        } else if (!m100983q() && m100978l() == m100980n()) {
            m100968A(m100981o());
        }
        m100957f();
    }

    /* renamed from: y */
    public void m100990y() {
        m100972E(-m100982p());
    }

    /* renamed from: z */
    public void m100991z(C8619h c8619h) {
        boolean z14 = this.f128744o == null;
        this.f128744o = c8619h;
        if (z14) {
            m100970C(Math.max(this.f128742m, c8619h.m34862p()), Math.min(this.f128743n, c8619h.m34852f()));
        } else {
            m100970C((int) c8619h.m34862p(), (int) c8619h.m34852f());
        }
        float f14 = this.f128740k;
        this.f128740k = 0.0f;
        this.f128739j = 0.0f;
        m100968A((int) f14);
        m100959h();
    }
}
