package p762y2;

import android.graphics.Rect;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.constraintlayout.widget.C3712a;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import p561r2.AbstractC63574b;
import p561r2.C63575c;
import p561r2.C63576d;
import p725x2.AbstractC81461c;
import p725x2.AbstractC81462d;
import p725x2.AbstractC81463e;
import p725x2.C81459a;

/* compiled from: MotionController.java */
/* renamed from: y2.m */
/* loaded from: classes.dex */
public class C84680m {

    /* renamed from: B */
    public HashMap<String, AbstractC81463e> f348781B;

    /* renamed from: C */
    public HashMap<String, AbstractC81462d> f348782C;

    /* renamed from: D */
    public HashMap<String, AbstractC81461c> f348783D;

    /* renamed from: E */
    public C84678k[] f348784E;

    /* renamed from: F */
    public int f348785F;

    /* renamed from: G */
    public int f348786G;

    /* renamed from: H */
    public View f348787H;

    /* renamed from: I */
    public int f348788I;

    /* renamed from: J */
    public float f348789J;

    /* renamed from: K */
    public Interpolator f348790K;

    /* renamed from: L */
    public boolean f348791L;

    /* renamed from: b */
    public View f348793b;

    /* renamed from: c */
    public int f348794c;

    /* renamed from: e */
    public String f348796e;

    /* renamed from: k */
    public AbstractC63574b[] f348802k;

    /* renamed from: l */
    public AbstractC63574b f348803l;

    /* renamed from: p */
    public float f348807p;

    /* renamed from: q */
    public float f348808q;

    /* renamed from: r */
    public int[] f348809r;

    /* renamed from: s */
    public double[] f348810s;

    /* renamed from: t */
    public double[] f348811t;

    /* renamed from: u */
    public String[] f348812u;

    /* renamed from: v */
    public int[] f348813v;

    /* renamed from: a */
    public Rect f348792a = new Rect();

    /* renamed from: d */
    public boolean f348795d = false;

    /* renamed from: f */
    public int f348797f = -1;

    /* renamed from: g */
    public C84682o f348798g = new C84682o();

    /* renamed from: h */
    public C84682o f348799h = new C84682o();

    /* renamed from: i */
    public C84679l f348800i = new C84679l();

    /* renamed from: j */
    public C84679l f348801j = new C84679l();

    /* renamed from: m */
    public float f348804m = Float.NaN;

    /* renamed from: n */
    public float f348805n = 0.0f;

    /* renamed from: o */
    public float f348806o = 1.0f;

    /* renamed from: w */
    public int f348814w = 4;

    /* renamed from: x */
    public float[] f348815x = new float[4];

    /* renamed from: y */
    public ArrayList<C84682o> f348816y = new ArrayList<>();

    /* renamed from: z */
    public float[] f348817z = new float[1];

    /* renamed from: A */
    public ArrayList<AbstractC84671d> f348780A = new ArrayList<>();

    public C84680m(View view) {
        int i14 = AbstractC84671d.f348649f;
        this.f348785F = i14;
        this.f348786G = i14;
        this.f348787H = null;
        this.f348788I = i14;
        this.f348789J = Float.NaN;
        this.f348790K = null;
        this.f348791L = false;
        m266635t(view);
    }

    /* renamed from: a */
    public void m266616a(ArrayList<AbstractC84671d> arrayList) {
        this.f348780A.addAll(arrayList);
    }

    /* renamed from: b */
    public int m266617b(float[] fArr, int[] iArr) {
        if (fArr == null) {
            return 0;
        }
        double[] dArrMo197953g = this.f348802k[0].mo197953g();
        if (iArr != null) {
            Iterator<C84682o> it = this.f348816y.iterator();
            int i14 = 0;
            while (it.hasNext()) {
                iArr[i14] = it.next().f348834s;
                i14++;
            }
        }
        int i15 = 0;
        for (int i16 = 0; i16 < dArrMo197953g.length; i16++) {
            this.f348802k[0].mo197950d(dArrMo197953g[i16], this.f348810s);
            this.f348798g.m266642l(dArrMo197953g[i16], this.f348809r, this.f348810s, fArr, i15);
            i15 += 2;
        }
        return i15 / 2;
    }

    /* renamed from: c */
    public void m266618c(float[] fArr, int i14) {
        int i15 = i14;
        float f14 = 1.0f;
        float f15 = 1.0f / (i15 - 1);
        HashMap<String, AbstractC81462d> map = this.f348782C;
        AbstractC81462d abstractC81462d = map == null ? null : map.get("translationX");
        HashMap<String, AbstractC81462d> map2 = this.f348782C;
        AbstractC81462d abstractC81462d2 = map2 == null ? null : map2.get("translationY");
        HashMap<String, AbstractC81461c> map3 = this.f348783D;
        AbstractC81461c abstractC81461c = map3 == null ? null : map3.get("translationX");
        HashMap<String, AbstractC81461c> map4 = this.f348783D;
        AbstractC81461c abstractC81461c2 = map4 != null ? map4.get("translationY") : null;
        int i16 = 0;
        while (i16 < i15) {
            float fMin = i16 * f15;
            float f16 = this.f348806o;
            float f17 = 0.0f;
            if (f16 != f14) {
                float f18 = this.f348805n;
                if (fMin < f18) {
                    fMin = 0.0f;
                }
                if (fMin > f18 && fMin < 1.0d) {
                    fMin = Math.min((fMin - f18) * f16, f14);
                }
            }
            double dMo197968a = fMin;
            C63575c c63575c = this.f348798g.f348819d;
            Iterator<C84682o> it = this.f348816y.iterator();
            float f19 = Float.NaN;
            while (it.hasNext()) {
                C84682o next = it.next();
                C63575c c63575c2 = next.f348819d;
                if (c63575c2 != null) {
                    float f24 = next.f348821f;
                    if (f24 < fMin) {
                        f17 = f24;
                        c63575c = c63575c2;
                    } else if (Float.isNaN(f19)) {
                        f19 = next.f348821f;
                    }
                }
            }
            if (c63575c != null) {
                if (Float.isNaN(f19)) {
                    f19 = 1.0f;
                }
                dMo197968a = (((float) c63575c.mo197968a((fMin - f17) / r16)) * (f19 - f17)) + f17;
            }
            this.f348802k[0].mo197950d(dMo197968a, this.f348810s);
            AbstractC63574b abstractC63574b = this.f348803l;
            if (abstractC63574b != null) {
                double[] dArr = this.f348810s;
                if (dArr.length > 0) {
                    abstractC63574b.mo197950d(dMo197968a, dArr);
                }
            }
            int i17 = i16 * 2;
            this.f348798g.m266642l(dMo197968a, this.f348809r, this.f348810s, fArr, i17);
            if (abstractC81461c != null) {
                fArr[i17] = fArr[i17] + abstractC81461c.m197974a(fMin);
            } else if (abstractC81462d != null) {
                fArr[i17] = fArr[i17] + abstractC81462d.m197998a(fMin);
            }
            if (abstractC81461c2 != null) {
                int i18 = i17 + 1;
                fArr[i18] = fArr[i18] + abstractC81461c2.m197974a(fMin);
            } else if (abstractC81462d2 != null) {
                int i19 = i17 + 1;
                fArr[i19] = fArr[i19] + abstractC81462d2.m197998a(fMin);
            }
            i16++;
            i15 = i14;
            f14 = 1.0f;
        }
    }

    /* renamed from: d */
    public void m266619d(float f14, float[] fArr, int i14) {
        this.f348802k[0].mo197950d(m266621f(f14, null), this.f348810s);
        this.f348798g.m266646r(this.f348809r, this.f348810s, fArr, i14);
    }

    /* renamed from: e */
    public void m266620e(boolean z14) {
        if (!"button".equals(C84668a.m266465c(this.f348793b)) || this.f348784E == null) {
            return;
        }
        int i14 = 0;
        while (true) {
            C84678k[] c84678kArr = this.f348784E;
            if (i14 >= c84678kArr.length) {
                return;
            }
            c84678kArr[i14].m266604t(z14 ? -100.0f : 100.0f, this.f348793b);
            i14++;
        }
    }

    /* renamed from: f */
    public final float m266621f(float f14, float[] fArr) {
        float f15 = 0.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f16 = this.f348806o;
            if (f16 != 1.0d) {
                float f17 = this.f348805n;
                if (f14 < f17) {
                    f14 = 0.0f;
                }
                if (f14 > f17 && f14 < 1.0d) {
                    f14 = Math.min((f14 - f17) * f16, 1.0f);
                }
            }
        }
        C63575c c63575c = this.f348798g.f348819d;
        Iterator<C84682o> it = this.f348816y.iterator();
        float f18 = Float.NaN;
        while (it.hasNext()) {
            C84682o next = it.next();
            C63575c c63575c2 = next.f348819d;
            if (c63575c2 != null) {
                float f19 = next.f348821f;
                if (f19 < f14) {
                    c63575c = c63575c2;
                    f15 = f19;
                } else if (Float.isNaN(f18)) {
                    f18 = next.f348821f;
                }
            }
        }
        if (c63575c == null) {
            return f14;
        }
        float f24 = (Float.isNaN(f18) ? 1.0f : f18) - f15;
        double d14 = (f14 - f15) / f24;
        float fMo197968a = (((float) c63575c.mo197968a(d14)) * f24) + f15;
        if (fArr != null) {
            fArr[0] = (float) c63575c.mo197969b(d14);
        }
        return fMo197968a;
    }

    /* renamed from: g */
    public int m266622g() {
        return this.f348798g.f348830o;
    }

    /* renamed from: h */
    public void m266623h(double d14, float[] fArr, float[] fArr2) {
        double[] dArr = new double[4];
        double[] dArr2 = new double[4];
        this.f348802k[0].mo197950d(d14, dArr);
        this.f348802k[0].mo197952f(d14, dArr2);
        Arrays.fill(fArr2, 0.0f);
        this.f348798g.m266643m(d14, this.f348809r, dArr, fArr, dArr2, fArr2);
    }

    /* renamed from: i */
    public float m266624i() {
        return this.f348807p;
    }

    /* renamed from: j */
    public float m266625j() {
        return this.f348808q;
    }

    /* renamed from: k */
    public void m266626k(float f14, float f15, float f16, float[] fArr) {
        double[] dArr;
        float fM266621f = m266621f(f14, this.f348817z);
        AbstractC63574b[] abstractC63574bArr = this.f348802k;
        int i14 = 0;
        if (abstractC63574bArr == null) {
            C84682o c84682o = this.f348799h;
            float f17 = c84682o.f348823h;
            C84682o c84682o2 = this.f348798g;
            float f18 = f17 - c84682o2.f348823h;
            float f19 = c84682o.f348824i - c84682o2.f348824i;
            float f24 = (c84682o.f348825j - c84682o2.f348825j) + f18;
            float f25 = (c84682o.f348826k - c84682o2.f348826k) + f19;
            fArr[0] = (f18 * (1.0f - f15)) + (f24 * f15);
            fArr[1] = (f19 * (1.0f - f16)) + (f25 * f16);
            return;
        }
        double d14 = fM266621f;
        abstractC63574bArr[0].mo197952f(d14, this.f348811t);
        this.f348802k[0].mo197950d(d14, this.f348810s);
        float f26 = this.f348817z[0];
        while (true) {
            dArr = this.f348811t;
            if (i14 >= dArr.length) {
                break;
            }
            dArr[i14] = dArr[i14] * f26;
            i14++;
        }
        AbstractC63574b abstractC63574b = this.f348803l;
        if (abstractC63574b == null) {
            this.f348798g.m266653y(f15, f16, fArr, this.f348809r, dArr, this.f348810s);
            return;
        }
        double[] dArr2 = this.f348810s;
        if (dArr2.length > 0) {
            abstractC63574b.mo197950d(d14, dArr2);
            this.f348803l.mo197952f(d14, this.f348811t);
            this.f348798g.m266653y(f15, f16, fArr, this.f348809r, this.f348811t, this.f348810s);
        }
    }

    /* renamed from: l */
    public int m266627l() {
        int iMax = this.f348798g.f348820e;
        Iterator<C84682o> it = this.f348816y.iterator();
        while (it.hasNext()) {
            iMax = Math.max(iMax, it.next().f348820e);
        }
        return Math.max(iMax, this.f348799h.f348820e);
    }

    /* renamed from: m */
    public C84682o m266628m(int i14) {
        return this.f348816y.get(i14);
    }

    /* renamed from: n */
    public final float m266629n() {
        float[] fArr = new float[2];
        float f14 = 1.0f / 99;
        double d14 = 0.0d;
        double d15 = 0.0d;
        int i14 = 0;
        float fHypot = 0.0f;
        while (i14 < 100) {
            float f15 = i14 * f14;
            double dMo197968a = f15;
            C63575c c63575c = this.f348798g.f348819d;
            Iterator<C84682o> it = this.f348816y.iterator();
            float f16 = Float.NaN;
            float f17 = 0.0f;
            while (it.hasNext()) {
                C84682o next = it.next();
                C63575c c63575c2 = next.f348819d;
                float f18 = f14;
                if (c63575c2 != null) {
                    float f19 = next.f348821f;
                    if (f19 < f15) {
                        f17 = f19;
                        c63575c = c63575c2;
                    } else if (Float.isNaN(f16)) {
                        f16 = next.f348821f;
                    }
                }
                f14 = f18;
            }
            float f24 = f14;
            if (c63575c != null) {
                if (Float.isNaN(f16)) {
                    f16 = 1.0f;
                }
                dMo197968a = (((float) c63575c.mo197968a((f15 - f17) / r16)) * (f16 - f17)) + f17;
            }
            this.f348802k[0].mo197950d(dMo197968a, this.f348810s);
            int i15 = i14;
            float f25 = fHypot;
            this.f348798g.m266642l(dMo197968a, this.f348809r, this.f348810s, fArr, 0);
            fHypot = i15 > 0 ? (float) (f25 + Math.hypot(d15 - fArr[1], d14 - fArr[0])) : f25;
            d14 = fArr[0];
            d15 = fArr[1];
            i14 = i15 + 1;
            f14 = f24;
        }
        return fHypot;
    }

    /* renamed from: o */
    public View m266630o() {
        return this.f348793b;
    }

    /* renamed from: p */
    public final void m266631p(C84682o c84682o) {
        if (Collections.binarySearch(this.f348816y, c84682o) == 0) {
            Log.e("MotionController", " KeyPath position \"" + c84682o.f348822g + "\" outside of range");
        }
        this.f348816y.add((-r0) - 1, c84682o);
    }

    /* renamed from: q */
    public boolean m266632q(View view, float f14, long j14, C63576d c63576d) {
        AbstractC81463e.d dVar;
        boolean zM257941j;
        View view2;
        View view3;
        float f15;
        float f16;
        double d14;
        View view4 = view;
        float fM266621f = m266621f(f14, null);
        int i14 = this.f348788I;
        if (i14 != AbstractC84671d.f348649f) {
            float f17 = 1.0f / i14;
            float fFloor = ((float) Math.floor(fM266621f / f17)) * f17;
            float f18 = (fM266621f % f17) / f17;
            if (!Float.isNaN(this.f348789J)) {
                f18 = (f18 + this.f348789J) % 1.0f;
            }
            Interpolator interpolator = this.f348790K;
            fM266621f = ((interpolator != null ? interpolator.getInterpolation(f18) : ((double) f18) > 0.5d ? 1.0f : 0.0f) * f17) + fFloor;
        }
        HashMap<String, AbstractC81462d> map = this.f348782C;
        if (map != null) {
            Iterator<AbstractC81462d> it = map.values().iterator();
            while (it.hasNext()) {
                it.next().mo257933g(view4, fM266621f);
            }
        }
        HashMap<String, AbstractC81463e> map2 = this.f348781B;
        if (map2 != null) {
            AbstractC81463e.d dVar2 = null;
            boolean zMo257939i = false;
            for (AbstractC81463e abstractC81463e : map2.values()) {
                if (abstractC81463e instanceof AbstractC81463e.d) {
                    dVar2 = (AbstractC81463e.d) abstractC81463e;
                } else {
                    zMo257939i |= abstractC81463e.mo257939i(view4, fM266621f, j14, c63576d);
                    view4 = view;
                }
            }
            zM257941j = zMo257939i;
            dVar = dVar2;
        } else {
            dVar = null;
            zM257941j = false;
        }
        AbstractC63574b[] abstractC63574bArr = this.f348802k;
        if (abstractC63574bArr != null) {
            double d15 = fM266621f;
            abstractC63574bArr[0].mo197950d(d15, this.f348810s);
            this.f348802k[0].mo197952f(d15, this.f348811t);
            AbstractC63574b abstractC63574b = this.f348803l;
            if (abstractC63574b != null) {
                double[] dArr = this.f348810s;
                if (dArr.length > 0) {
                    abstractC63574b.mo197950d(d15, dArr);
                    this.f348803l.mo197952f(d15, this.f348811t);
                }
            }
            if (this.f348791L) {
                view3 = view;
                f15 = 1.0f;
                f16 = 0.0f;
                d14 = d15;
            } else {
                float f19 = fM266621f;
                f15 = 1.0f;
                d14 = d15;
                f16 = 0.0f;
                this.f348798g.m266654z(f19, view, this.f348809r, this.f348810s, this.f348811t, null, this.f348795d);
                fM266621f = f19;
                view3 = view;
                this.f348795d = false;
            }
            if (this.f348786G != AbstractC84671d.f348649f) {
                if (this.f348787H == null) {
                    this.f348787H = ((View) view3.getParent()).findViewById(this.f348786G);
                }
                if (this.f348787H != null) {
                    float top = (r1.getTop() + this.f348787H.getBottom()) / 2.0f;
                    float left = (this.f348787H.getLeft() + this.f348787H.getRight()) / 2.0f;
                    if (view3.getRight() - view3.getLeft() > 0 && view3.getBottom() - view3.getTop() > 0) {
                        view3.setPivotX(left - view3.getLeft());
                        view3.setPivotY(top - view3.getTop());
                    }
                }
            }
            HashMap<String, AbstractC81462d> map3 = this.f348782C;
            if (map3 != null) {
                for (AbstractC81462d abstractC81462d : map3.values()) {
                    if (abstractC81462d instanceof AbstractC81462d.d) {
                        double[] dArr2 = this.f348811t;
                        if (dArr2.length > 1) {
                            ((AbstractC81462d.d) abstractC81462d).m257935h(view3, fM266621f, dArr2[0], dArr2[1]);
                        }
                    }
                    view3 = view;
                }
            }
            if (dVar != null) {
                double[] dArr3 = this.f348811t;
                view2 = view;
                float f24 = fM266621f;
                fM266621f = f24;
                zM257941j |= dVar.m257941j(view2, c63576d, f24, j14, dArr3[0], dArr3[1]);
            } else {
                view2 = view;
            }
            int i15 = 1;
            while (true) {
                AbstractC63574b[] abstractC63574bArr2 = this.f348802k;
                if (i15 >= abstractC63574bArr2.length) {
                    break;
                }
                abstractC63574bArr2[i15].mo197951e(d14, this.f348815x);
                C81459a.m257927b(this.f348798g.f348833r.get(this.f348812u[i15 - 1]), view2, this.f348815x);
                i15++;
            }
            C84679l c84679l = this.f348800i;
            if (c84679l.f348758e == 0) {
                if (fM266621f <= f16) {
                    view2.setVisibility(c84679l.f348759f);
                } else if (fM266621f >= f15) {
                    view2.setVisibility(this.f348801j.f348759f);
                } else if (this.f348801j.f348759f != c84679l.f348759f) {
                    view2.setVisibility(0);
                }
            }
            if (this.f348784E != null) {
                int i16 = 0;
                while (true) {
                    C84678k[] c84678kArr = this.f348784E;
                    if (i16 >= c84678kArr.length) {
                        break;
                    }
                    c84678kArr[i16].m266604t(fM266621f, view2);
                    i16++;
                }
            }
        } else {
            view2 = view;
            C84682o c84682o = this.f348798g;
            float f25 = c84682o.f348823h;
            C84682o c84682o2 = this.f348799h;
            float f26 = f25 + ((c84682o2.f348823h - f25) * fM266621f);
            float f27 = c84682o.f348824i;
            float f28 = f27 + ((c84682o2.f348824i - f27) * fM266621f);
            float f29 = c84682o.f348825j;
            float f34 = c84682o2.f348825j;
            float f35 = c84682o.f348826k;
            float f36 = c84682o2.f348826k;
            float f37 = f26 + 0.5f;
            int i17 = (int) f37;
            float f38 = f28 + 0.5f;
            int i18 = (int) f38;
            int i19 = (int) (f37 + ((f34 - f29) * fM266621f) + f29);
            int i24 = (int) (f38 + ((f36 - f35) * fM266621f) + f35);
            int i25 = i19 - i17;
            int i26 = i24 - i18;
            if (f34 != f29 || f36 != f35 || this.f348795d) {
                view2.measure(View.MeasureSpec.makeMeasureSpec(i25, 1073741824), View.MeasureSpec.makeMeasureSpec(i26, 1073741824));
                this.f348795d = false;
            }
            view2.layout(i17, i18, i19, i24);
        }
        HashMap<String, AbstractC81461c> map4 = this.f348783D;
        if (map4 != null) {
            for (AbstractC81461c abstractC81461c : map4.values()) {
                if (abstractC81461c instanceof AbstractC81461c.d) {
                    double[] dArr4 = this.f348811t;
                    ((AbstractC81461c.d) abstractC81461c).m257930j(view2, fM266621f, dArr4[0], dArr4[1]);
                } else {
                    abstractC81461c.mo257929i(view2, fM266621f);
                }
            }
        }
        return zM257941j;
    }

    /* renamed from: r */
    public void m266633r() {
        this.f348795d = true;
    }

    /* renamed from: s */
    public void m266634s(View view) {
        C84682o c84682o = this.f348798g;
        c84682o.f348821f = 0.0f;
        c84682o.f348822g = 0.0f;
        this.f348791L = true;
        c84682o.m266652x(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.f348799h.m266652x(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.f348800i.m266615p(view);
        this.f348801j.m266615p(view);
    }

    /* renamed from: t */
    public void m266635t(View view) {
        this.f348793b = view;
        this.f348794c = view.getId();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.C3708b) {
            this.f348796e = ((ConstraintLayout.C3708b) layoutParams).m16034a();
        }
    }

    public String toString() {
        return " start: x: " + this.f348798g.f348823h + " y: " + this.f348798g.f348824i + " end: x: " + this.f348799h.f348823h + " y: " + this.f348799h.f348824i;
    }

    /* renamed from: u */
    public void m266636u(int i14, int i15, float f14, long j14) {
        ArrayList arrayList;
        String[] strArr;
        C84682o[] c84682oArr;
        C3712a c3712a;
        AbstractC81463e abstractC81463eM257937h;
        C3712a c3712a2;
        Integer num;
        AbstractC81462d abstractC81462dM257932f;
        C3712a c3712a3;
        new HashSet();
        HashSet<String> hashSet = new HashSet<>();
        HashSet<String> hashSet2 = new HashSet<>();
        HashSet<String> hashSet3 = new HashSet<>();
        HashMap<String, Integer> map = new HashMap<>();
        int i16 = this.f348785F;
        if (i16 != AbstractC84671d.f348649f) {
            this.f348798g.f348829n = i16;
        }
        this.f348800i.m266613l(this.f348801j, hashSet2);
        ArrayList<AbstractC84671d> arrayList2 = this.f348780A;
        if (arrayList2 != null) {
            Iterator<AbstractC84671d> it = arrayList2.iterator();
            arrayList = null;
            while (it.hasNext()) {
                AbstractC84671d next = it.next();
                if (next instanceof C84675h) {
                    C84675h c84675h = (C84675h) next;
                    m266631p(new C84682o(i14, i15, c84675h, this.f348798g, this.f348799h));
                    int i17 = c84675h.f348709g;
                    if (i17 != AbstractC84671d.f348649f) {
                        this.f348797f = i17;
                    }
                } else if (next instanceof C84673f) {
                    next.mo266473d(hashSet3);
                } else if (next instanceof C84677j) {
                    next.mo266473d(hashSet);
                } else if (next instanceof C84678k) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((C84678k) next);
                } else {
                    next.mo266475f(map);
                    next.mo266473d(hashSet2);
                }
            }
        } else {
            arrayList = null;
        }
        int i18 = 0;
        if (arrayList != null) {
            this.f348784E = (C84678k[]) arrayList.toArray(new C84678k[0]);
        }
        boolean z14 = true;
        if (!hashSet2.isEmpty()) {
            this.f348782C = new HashMap<>();
            Iterator<String> it4 = hashSet2.iterator();
            while (it4.hasNext()) {
                String next2 = it4.next();
                if (next2.startsWith("CUSTOM,")) {
                    SparseArray sparseArray = new SparseArray();
                    String str = next2.split(",")[1];
                    Iterator<AbstractC84671d> it5 = this.f348780A.iterator();
                    while (it5.hasNext()) {
                        AbstractC84671d next3 = it5.next();
                        HashMap<String, C3712a> map2 = next3.f348654e;
                        if (map2 != null && (c3712a3 = map2.get(str)) != null) {
                            sparseArray.append(next3.f348650a, c3712a3);
                        }
                    }
                    abstractC81462dM257932f = AbstractC81462d.m257931e(next2, sparseArray);
                } else {
                    abstractC81462dM257932f = AbstractC81462d.m257932f(next2);
                }
                if (abstractC81462dM257932f != null) {
                    abstractC81462dM257932f.m198000c(next2);
                    this.f348782C.put(next2, abstractC81462dM257932f);
                }
            }
            ArrayList<AbstractC84671d> arrayList3 = this.f348780A;
            if (arrayList3 != null) {
                Iterator<AbstractC84671d> it6 = arrayList3.iterator();
                while (it6.hasNext()) {
                    AbstractC84671d next4 = it6.next();
                    if (next4 instanceof C84672e) {
                        next4.mo266470a(this.f348782C);
                    }
                }
            }
            this.f348800i.m266609a(this.f348782C, 0);
            this.f348801j.m266609a(this.f348782C, 100);
            for (String str2 : this.f348782C.keySet()) {
                int iIntValue = (!map.containsKey(str2) || (num = map.get(str2)) == null) ? 0 : num.intValue();
                AbstractC81462d abstractC81462d = this.f348782C.get(str2);
                if (abstractC81462d != null) {
                    abstractC81462d.mo198001d(iIntValue);
                }
            }
        }
        if (!hashSet.isEmpty()) {
            if (this.f348781B == null) {
                this.f348781B = new HashMap<>();
            }
            Iterator<String> it7 = hashSet.iterator();
            while (it7.hasNext()) {
                String next5 = it7.next();
                if (!this.f348781B.containsKey(next5)) {
                    if (next5.startsWith("CUSTOM,")) {
                        SparseArray sparseArray2 = new SparseArray();
                        String str3 = next5.split(",")[1];
                        Iterator<AbstractC84671d> it8 = this.f348780A.iterator();
                        while (it8.hasNext()) {
                            AbstractC84671d next6 = it8.next();
                            HashMap<String, C3712a> map3 = next6.f348654e;
                            if (map3 != null && (c3712a2 = map3.get(str3)) != null) {
                                sparseArray2.append(next6.f348650a, c3712a2);
                            }
                        }
                        abstractC81463eM257937h = AbstractC81463e.m257936g(next5, sparseArray2);
                    } else {
                        abstractC81463eM257937h = AbstractC81463e.m257937h(next5, j14);
                    }
                    if (abstractC81463eM257937h != null) {
                        abstractC81463eM257937h.m198009d(next5);
                        this.f348781B.put(next5, abstractC81463eM257937h);
                    }
                }
            }
            ArrayList<AbstractC84671d> arrayList4 = this.f348780A;
            if (arrayList4 != null) {
                Iterator<AbstractC84671d> it9 = arrayList4.iterator();
                while (it9.hasNext()) {
                    AbstractC84671d next7 = it9.next();
                    if (next7 instanceof C84677j) {
                        ((C84677j) next7).m266590P(this.f348781B);
                    }
                }
            }
            for (String str4 : this.f348781B.keySet()) {
                this.f348781B.get(str4).mo198010e(map.containsKey(str4) ? map.get(str4).intValue() : 0);
            }
        }
        int size = this.f348816y.size();
        int i19 = size + 2;
        C84682o[] c84682oArr2 = new C84682o[i19];
        c84682oArr2[0] = this.f348798g;
        c84682oArr2[size + 1] = this.f348799h;
        if (this.f348816y.size() > 0 && this.f348797f == -1) {
            this.f348797f = 0;
        }
        Iterator<C84682o> it10 = this.f348816y.iterator();
        int i24 = 1;
        while (it10.hasNext()) {
            c84682oArr2[i24] = it10.next();
            i24++;
        }
        HashSet hashSet4 = new HashSet();
        for (String str5 : this.f348799h.f348833r.keySet()) {
            if (this.f348798g.f348833r.containsKey(str5)) {
                if (!hashSet2.contains("CUSTOM," + str5)) {
                    hashSet4.add(str5);
                }
            }
        }
        String[] strArr2 = (String[]) hashSet4.toArray(new String[0]);
        this.f348812u = strArr2;
        this.f348813v = new int[strArr2.length];
        int i25 = 0;
        while (true) {
            strArr = this.f348812u;
            if (i25 >= strArr.length) {
                break;
            }
            String str6 = strArr[i25];
            this.f348813v[i25] = 0;
            int i26 = 0;
            while (true) {
                if (i26 >= i19) {
                    break;
                }
                if (c84682oArr2[i26].f348833r.containsKey(str6) && (c3712a = c84682oArr2[i26].f348833r.get(str6)) != null) {
                    int[] iArr = this.f348813v;
                    iArr[i25] = iArr[i25] + c3712a.m16050g();
                    break;
                }
                i26++;
            }
            i25++;
        }
        boolean z15 = c84682oArr2[0].f348829n != AbstractC84671d.f348649f;
        int length = 18 + strArr.length;
        boolean[] zArr = new boolean[length];
        for (int i27 = 1; i27 < i19; i27++) {
            c84682oArr2[i27].m266640i(c84682oArr2[i27 - 1], zArr, this.f348812u, z15);
        }
        int i28 = 0;
        for (int i29 = 1; i29 < length; i29++) {
            if (zArr[i29]) {
                i28++;
            }
        }
        this.f348809r = new int[i28];
        int i34 = 2;
        int iMax = Math.max(2, i28);
        this.f348810s = new double[iMax];
        this.f348811t = new double[iMax];
        int i35 = 0;
        for (int i36 = 1; i36 < length; i36++) {
            if (zArr[i36]) {
                this.f348809r[i35] = i36;
                i35++;
            }
        }
        int[] iArr2 = {i19, this.f348809r.length};
        Class cls = Double.TYPE;
        double[][] dArr = (double[][]) Array.newInstance((Class<?>) cls, iArr2);
        double[] dArr2 = new double[i19];
        for (int i37 = 0; i37 < i19; i37++) {
            c84682oArr2[i37].m266641k(dArr[i37], this.f348809r);
            dArr2[i37] = c84682oArr2[i37].f348821f;
        }
        int i38 = 0;
        while (true) {
            int[] iArr3 = this.f348809r;
            if (i38 >= iArr3.length) {
                break;
            }
            if (iArr3[i38] < C84682o.f348818v.length) {
                String str7 = C84682o.f348818v[this.f348809r[i38]] + " [";
                for (int i39 = 0; i39 < i19; i39++) {
                    str7 = str7 + dArr[i39][i38];
                }
            }
            i38++;
        }
        this.f348802k = new AbstractC63574b[this.f348812u.length + 1];
        int i44 = 0;
        while (true) {
            String[] strArr3 = this.f348812u;
            if (i44 >= strArr3.length) {
                break;
            }
            String str8 = strArr3[i44];
            int i45 = i18;
            int i46 = i45;
            double[] dArr3 = null;
            double[][] dArr4 = null;
            while (i45 < i19) {
                boolean z16 = z14;
                if (c84682oArr2[i45].m266647s(str8)) {
                    if (dArr4 == null) {
                        dArr3 = new double[i19];
                        int[] iArr4 = new int[i34];
                        iArr4[z16 ? 1 : 0] = c84682oArr2[i45].m266645q(str8);
                        iArr4[i18] = i19;
                        dArr4 = (double[][]) Array.newInstance((Class<?>) cls, iArr4);
                    }
                    C84682o c84682o = c84682oArr2[i45];
                    c84682oArr = c84682oArr2;
                    dArr3[i46] = c84682o.f348821f;
                    c84682o.m266644p(str8, dArr4[i46], 0);
                    i46++;
                } else {
                    c84682oArr = c84682oArr2;
                }
                i45++;
                z14 = z16 ? 1 : 0;
                c84682oArr2 = c84682oArr;
                i34 = 2;
                i18 = 0;
            }
            i44++;
            this.f348802k[i44] = AbstractC63574b.m197965a(this.f348797f, Arrays.copyOf(dArr3, i46), (double[][]) Arrays.copyOf(dArr4, i46));
            z14 = z14;
            c84682oArr2 = c84682oArr2;
            i34 = 2;
            i18 = 0;
        }
        C84682o[] c84682oArr3 = c84682oArr2;
        boolean z17 = z14;
        this.f348802k[0] = AbstractC63574b.m197965a(this.f348797f, dArr2, dArr);
        if (c84682oArr3[0].f348829n != AbstractC84671d.f348649f) {
            int[] iArr5 = new int[i19];
            double[] dArr5 = new double[i19];
            int[] iArr6 = new int[2];
            iArr6[z17 ? 1 : 0] = 2;
            iArr6[0] = i19;
            double[][] dArr6 = (double[][]) Array.newInstance((Class<?>) cls, iArr6);
            for (int i47 = 0; i47 < i19; i47++) {
                iArr5[i47] = c84682oArr3[i47].f348829n;
                dArr5[i47] = r7.f348821f;
                double[] dArr7 = dArr6[i47];
                dArr7[0] = r7.f348823h;
                dArr7[z17 ? 1 : 0] = r7.f348824i;
            }
            this.f348803l = AbstractC63574b.m197966b(iArr5, dArr5, dArr6);
        }
        this.f348783D = new HashMap<>();
        if (this.f348780A != null) {
            Iterator<String> it11 = hashSet3.iterator();
            float fM266629n = Float.NaN;
            while (it11.hasNext()) {
                String next8 = it11.next();
                AbstractC81461c abstractC81461cM257928h = AbstractC81461c.m257928h(next8);
                if (abstractC81461cM257928h != null) {
                    if (abstractC81461cM257928h.m197980g() && Float.isNaN(fM266629n)) {
                        fM266629n = m266629n();
                    }
                    abstractC81461cM257928h.m197978e(next8);
                    this.f348783D.put(next8, abstractC81461cM257928h);
                }
            }
            Iterator<AbstractC84671d> it12 = this.f348780A.iterator();
            while (it12.hasNext()) {
                AbstractC84671d next9 = it12.next();
                if (next9 instanceof C84673f) {
                    ((C84673f) next9).m266547T(this.f348783D);
                }
            }
            Iterator<AbstractC81461c> it13 = this.f348783D.values().iterator();
            while (it13.hasNext()) {
                it13.next().m197979f(fM266629n);
            }
        }
    }
}
