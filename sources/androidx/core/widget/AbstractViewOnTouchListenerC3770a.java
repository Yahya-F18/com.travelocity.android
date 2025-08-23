package androidx.core.widget;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import p423m3.C46023c1;

/* compiled from: AutoScrollHelper.java */
/* renamed from: androidx.core.widget.a */
/* loaded from: classes.dex */
public abstract class AbstractViewOnTouchListenerC3770a implements View.OnTouchListener {

    /* renamed from: u */
    public static final int f21226u = ViewConfiguration.getTapTimeout();

    /* renamed from: f */
    public final View f21229f;

    /* renamed from: g */
    public Runnable f21230g;

    /* renamed from: j */
    public int f21233j;

    /* renamed from: k */
    public int f21234k;

    /* renamed from: o */
    public boolean f21238o;

    /* renamed from: p */
    public boolean f21239p;

    /* renamed from: q */
    public boolean f21240q;

    /* renamed from: r */
    public boolean f21241r;

    /* renamed from: s */
    public boolean f21242s;

    /* renamed from: t */
    public boolean f21243t;

    /* renamed from: d */
    public final a f21227d = new a();

    /* renamed from: e */
    public final Interpolator f21228e = new AccelerateInterpolator();

    /* renamed from: h */
    public float[] f21231h = {0.0f, 0.0f};

    /* renamed from: i */
    public float[] f21232i = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* renamed from: l */
    public float[] f21235l = {0.0f, 0.0f};

    /* renamed from: m */
    public float[] f21236m = {0.0f, 0.0f};

    /* renamed from: n */
    public float[] f21237n = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* compiled from: AutoScrollHelper.java */
    /* renamed from: androidx.core.widget.a$a */
    public static class a {

        /* renamed from: a */
        public int f21244a;

        /* renamed from: b */
        public int f21245b;

        /* renamed from: c */
        public float f21246c;

        /* renamed from: d */
        public float f21247d;

        /* renamed from: j */
        public float f21253j;

        /* renamed from: k */
        public int f21254k;

        /* renamed from: e */
        public long f21248e = Long.MIN_VALUE;

        /* renamed from: i */
        public long f21252i = -1;

        /* renamed from: f */
        public long f21249f = 0;

        /* renamed from: g */
        public int f21250g = 0;

        /* renamed from: h */
        public int f21251h = 0;

        /* renamed from: a */
        public void m16573a() {
            if (this.f21249f == 0) {
                throw new RuntimeException("Cannot compute scroll delta before calling start()");
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float fM16579g = m16579g(m16577e(jCurrentAnimationTimeMillis));
            long j14 = jCurrentAnimationTimeMillis - this.f21249f;
            this.f21249f = jCurrentAnimationTimeMillis;
            float f14 = j14 * fM16579g;
            this.f21250g = (int) (this.f21246c * f14);
            this.f21251h = (int) (f14 * this.f21247d);
        }

        /* renamed from: b */
        public int m16574b() {
            return this.f21250g;
        }

        /* renamed from: c */
        public int m16575c() {
            return this.f21251h;
        }

        /* renamed from: d */
        public int m16576d() {
            float f14 = this.f21246c;
            return (int) (f14 / Math.abs(f14));
        }

        /* renamed from: e */
        public final float m16577e(long j14) {
            if (j14 < this.f21248e) {
                return 0.0f;
            }
            long j15 = this.f21252i;
            if (j15 < 0 || j14 < j15) {
                return AbstractViewOnTouchListenerC3770a.m16551e((j14 - r0) / this.f21244a, 0.0f, 1.0f) * 0.5f;
            }
            float f14 = this.f21253j;
            return (1.0f - f14) + (f14 * AbstractViewOnTouchListenerC3770a.m16551e((j14 - j15) / this.f21254k, 0.0f, 1.0f));
        }

        /* renamed from: f */
        public int m16578f() {
            float f14 = this.f21247d;
            return (int) (f14 / Math.abs(f14));
        }

        /* renamed from: g */
        public final float m16579g(float f14) {
            return ((-4.0f) * f14 * f14) + (f14 * 4.0f);
        }

        /* renamed from: h */
        public boolean m16580h() {
            return this.f21252i > 0 && AnimationUtils.currentAnimationTimeMillis() > this.f21252i + ((long) this.f21254k);
        }

        /* renamed from: i */
        public void m16581i() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f21254k = AbstractViewOnTouchListenerC3770a.m16552f((int) (jCurrentAnimationTimeMillis - this.f21248e), 0, this.f21245b);
            this.f21253j = m16577e(jCurrentAnimationTimeMillis);
            this.f21252i = jCurrentAnimationTimeMillis;
        }

        /* renamed from: j */
        public void m16582j(int i14) {
            this.f21245b = i14;
        }

        /* renamed from: k */
        public void m16583k(int i14) {
            this.f21244a = i14;
        }

        /* renamed from: l */
        public void m16584l(float f14, float f15) {
            this.f21246c = f14;
            this.f21247d = f15;
        }

        /* renamed from: m */
        public void m16585m() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f21248e = jCurrentAnimationTimeMillis;
            this.f21252i = -1L;
            this.f21249f = jCurrentAnimationTimeMillis;
            this.f21253j = 0.5f;
            this.f21250g = 0;
            this.f21251h = 0;
        }
    }

    /* compiled from: AutoScrollHelper.java */
    /* renamed from: androidx.core.widget.a$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractViewOnTouchListenerC3770a abstractViewOnTouchListenerC3770a = AbstractViewOnTouchListenerC3770a.this;
            if (abstractViewOnTouchListenerC3770a.f21241r) {
                if (abstractViewOnTouchListenerC3770a.f21239p) {
                    abstractViewOnTouchListenerC3770a.f21239p = false;
                    abstractViewOnTouchListenerC3770a.f21227d.m16585m();
                }
                a aVar = AbstractViewOnTouchListenerC3770a.this.f21227d;
                if (aVar.m16580h() || !AbstractViewOnTouchListenerC3770a.this.m16571u()) {
                    AbstractViewOnTouchListenerC3770a.this.f21241r = false;
                    return;
                }
                AbstractViewOnTouchListenerC3770a abstractViewOnTouchListenerC3770a2 = AbstractViewOnTouchListenerC3770a.this;
                if (abstractViewOnTouchListenerC3770a2.f21240q) {
                    abstractViewOnTouchListenerC3770a2.f21240q = false;
                    abstractViewOnTouchListenerC3770a2.m16555c();
                }
                aVar.m16573a();
                AbstractViewOnTouchListenerC3770a.this.mo16560j(aVar.m16574b(), aVar.m16575c());
                C46023c1.m145005f0(AbstractViewOnTouchListenerC3770a.this.f21229f, this);
            }
        }
    }

    public AbstractViewOnTouchListenerC3770a(@NonNull View view) {
        this.f21229f = view;
        float f14 = Resources.getSystem().getDisplayMetrics().density;
        float f15 = (int) ((1575.0f * f14) + 0.5f);
        m16565o(f15, f15);
        float f16 = (int) ((f14 * 315.0f) + 0.5f);
        m16566p(f16, f16);
        m16562l(1);
        m16564n(Float.MAX_VALUE, Float.MAX_VALUE);
        m16569s(0.2f, 0.2f);
        m16570t(1.0f, 1.0f);
        m16561k(f21226u);
        m16568r(TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY);
        m16567q(TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY);
    }

    /* renamed from: e */
    public static float m16551e(float f14, float f15, float f16) {
        return f14 > f16 ? f16 : f14 < f15 ? f15 : f14;
    }

    /* renamed from: f */
    public static int m16552f(int i14, int i15, int i16) {
        return i14 > i16 ? i16 : i14 < i15 ? i15 : i14;
    }

    /* renamed from: a */
    public abstract boolean mo16553a(int i14);

    /* renamed from: b */
    public abstract boolean mo16554b(int i14);

    /* renamed from: c */
    public void m16555c() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        this.f21229f.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    /* renamed from: d */
    public final float m16556d(int i14, float f14, float f15, float f16) {
        float fM16558h = m16558h(this.f21231h[i14], f15, this.f21232i[i14], f14);
        if (fM16558h == 0.0f) {
            return 0.0f;
        }
        float f17 = this.f21235l[i14];
        float f18 = this.f21236m[i14];
        float f19 = this.f21237n[i14];
        float f24 = f17 * f16;
        return fM16558h > 0.0f ? m16551e(fM16558h * f24, f18, f19) : -m16551e((-fM16558h) * f24, f18, f19);
    }

    /* renamed from: g */
    public final float m16557g(float f14, float f15) {
        if (f15 == 0.0f) {
            return 0.0f;
        }
        int i14 = this.f21233j;
        if (i14 == 0 || i14 == 1) {
            if (f14 < f15) {
                if (f14 >= 0.0f) {
                    return 1.0f - (f14 / f15);
                }
                if (this.f21241r && i14 == 1) {
                    return 1.0f;
                }
            }
        } else if (i14 == 2 && f14 < 0.0f) {
            return f14 / (-f15);
        }
        return 0.0f;
    }

    /* renamed from: h */
    public final float m16558h(float f14, float f15, float f16, float f17) {
        float interpolation;
        float fM16551e = m16551e(f14 * f15, 0.0f, f16);
        float fM16557g = m16557g(f15 - f17, fM16551e) - m16557g(f17, fM16551e);
        if (fM16557g < 0.0f) {
            interpolation = -this.f21228e.getInterpolation(-fM16557g);
        } else {
            if (fM16557g <= 0.0f) {
                return 0.0f;
            }
            interpolation = this.f21228e.getInterpolation(fM16557g);
        }
        return m16551e(interpolation, -1.0f, 1.0f);
    }

    /* renamed from: i */
    public final void m16559i() {
        if (this.f21239p) {
            this.f21241r = false;
        } else {
            this.f21227d.m16581i();
        }
    }

    /* renamed from: j */
    public abstract void mo16560j(int i14, int i15);

    @NonNull
    /* renamed from: k */
    public AbstractViewOnTouchListenerC3770a m16561k(int i14) {
        this.f21234k = i14;
        return this;
    }

    @NonNull
    /* renamed from: l */
    public AbstractViewOnTouchListenerC3770a m16562l(int i14) {
        this.f21233j = i14;
        return this;
    }

    /* renamed from: m */
    public AbstractViewOnTouchListenerC3770a m16563m(boolean z14) {
        if (this.f21242s && !z14) {
            m16559i();
        }
        this.f21242s = z14;
        return this;
    }

    @NonNull
    /* renamed from: n */
    public AbstractViewOnTouchListenerC3770a m16564n(float f14, float f15) {
        float[] fArr = this.f21232i;
        fArr[0] = f14;
        fArr[1] = f15;
        return this;
    }

    @NonNull
    /* renamed from: o */
    public AbstractViewOnTouchListenerC3770a m16565o(float f14, float f15) {
        float[] fArr = this.f21237n;
        fArr[0] = f14 / 1000.0f;
        fArr[1] = f15 / 1000.0f;
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0016  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouch(android.view.View r6, android.view.MotionEvent r7) {
        /*
            r5 = this;
            boolean r0 = r5.f21242s
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            int r0 = r7.getActionMasked()
            r2 = 1
            if (r0 == 0) goto L1a
            if (r0 == r2) goto L16
            r3 = 2
            if (r0 == r3) goto L1e
            r6 = 3
            if (r0 == r6) goto L16
            goto L58
        L16:
            r5.m16559i()
            goto L58
        L1a:
            r5.f21240q = r2
            r5.f21238o = r1
        L1e:
            float r0 = r7.getX()
            int r3 = r6.getWidth()
            float r3 = (float) r3
            android.view.View r4 = r5.f21229f
            int r4 = r4.getWidth()
            float r4 = (float) r4
            float r0 = r5.m16556d(r1, r0, r3, r4)
            float r7 = r7.getY()
            int r6 = r6.getHeight()
            float r6 = (float) r6
            android.view.View r3 = r5.f21229f
            int r3 = r3.getHeight()
            float r3 = (float) r3
            float r6 = r5.m16556d(r2, r7, r6, r3)
            androidx.core.widget.a$a r7 = r5.f21227d
            r7.m16584l(r0, r6)
            boolean r6 = r5.f21241r
            if (r6 != 0) goto L58
            boolean r6 = r5.m16571u()
            if (r6 == 0) goto L58
            r5.m16572v()
        L58:
            boolean r6 = r5.f21243t
            if (r6 == 0) goto L61
            boolean r5 = r5.f21241r
            if (r5 == 0) goto L61
            return r2
        L61:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.AbstractViewOnTouchListenerC3770a.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    @NonNull
    /* renamed from: p */
    public AbstractViewOnTouchListenerC3770a m16566p(float f14, float f15) {
        float[] fArr = this.f21236m;
        fArr[0] = f14 / 1000.0f;
        fArr[1] = f15 / 1000.0f;
        return this;
    }

    @NonNull
    /* renamed from: q */
    public AbstractViewOnTouchListenerC3770a m16567q(int i14) {
        this.f21227d.m16582j(i14);
        return this;
    }

    @NonNull
    /* renamed from: r */
    public AbstractViewOnTouchListenerC3770a m16568r(int i14) {
        this.f21227d.m16583k(i14);
        return this;
    }

    @NonNull
    /* renamed from: s */
    public AbstractViewOnTouchListenerC3770a m16569s(float f14, float f15) {
        float[] fArr = this.f21231h;
        fArr[0] = f14;
        fArr[1] = f15;
        return this;
    }

    @NonNull
    /* renamed from: t */
    public AbstractViewOnTouchListenerC3770a m16570t(float f14, float f15) {
        float[] fArr = this.f21235l;
        fArr[0] = f14 / 1000.0f;
        fArr[1] = f15 / 1000.0f;
        return this;
    }

    /* renamed from: u */
    public boolean m16571u() {
        a aVar = this.f21227d;
        int iM16578f = aVar.m16578f();
        int iM16576d = aVar.m16576d();
        if (iM16578f == 0 || !mo16554b(iM16578f)) {
            return iM16576d != 0 && mo16553a(iM16576d);
        }
        return true;
    }

    /* renamed from: v */
    public final void m16572v() {
        int i14;
        if (this.f21230g == null) {
            this.f21230g = new b();
        }
        this.f21241r = true;
        this.f21239p = true;
        if (this.f21238o || (i14 = this.f21234k) <= 0) {
            this.f21230g.run();
        } else {
            C46023c1.m145007g0(this.f21229f, this.f21230g, i14);
        }
        this.f21238o = true;
    }
}
