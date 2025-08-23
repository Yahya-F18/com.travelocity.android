package p769y9;

import android.graphics.Matrix;
import android.graphics.PointF;
import ca.C7791l;
import com.airbnb.lottie.InterfaceC8626k0;
import java.util.Collections;
import p205ea.AbstractC24350b;
import p341ja.C36308a;
import p341ja.C36310c;
import p341ja.C36311d;
import p769y9.AbstractC85093a;

/* compiled from: TransformKeyframeAnimation.java */
/* renamed from: y9.p */
/* loaded from: classes12.dex */
public class C85108p {

    /* renamed from: a */
    public final Matrix f350371a = new Matrix();

    /* renamed from: b */
    public final Matrix f350372b;

    /* renamed from: c */
    public final Matrix f350373c;

    /* renamed from: d */
    public final Matrix f350374d;

    /* renamed from: e */
    public final float[] f350375e;

    /* renamed from: f */
    public AbstractC85093a<PointF, PointF> f350376f;

    /* renamed from: g */
    public AbstractC85093a<?, PointF> f350377g;

    /* renamed from: h */
    public AbstractC85093a<C36311d, C36311d> f350378h;

    /* renamed from: i */
    public AbstractC85093a<Float, Float> f350379i;

    /* renamed from: j */
    public AbstractC85093a<Integer, Integer> f350380j;

    /* renamed from: k */
    public C85096d f350381k;

    /* renamed from: l */
    public C85096d f350382l;

    /* renamed from: m */
    public AbstractC85093a<?, Float> f350383m;

    /* renamed from: n */
    public AbstractC85093a<?, Float> f350384n;

    public C85108p(C7791l c7791l) {
        this.f350376f = c7791l.m32157c() == null ? null : c7791l.m32157c().mo32148i();
        this.f350377g = c7791l.m32160f() == null ? null : c7791l.m32160f().mo32148i();
        this.f350378h = c7791l.m32162h() == null ? null : c7791l.m32162h().mo32148i();
        this.f350379i = c7791l.m32161g() == null ? null : c7791l.m32161g().mo32148i();
        C85096d c85096d = c7791l.m32163i() == null ? null : (C85096d) c7791l.m32163i().mo32148i();
        this.f350381k = c85096d;
        if (c85096d != null) {
            this.f350372b = new Matrix();
            this.f350373c = new Matrix();
            this.f350374d = new Matrix();
            this.f350375e = new float[9];
        } else {
            this.f350372b = null;
            this.f350373c = null;
            this.f350374d = null;
            this.f350375e = null;
        }
        this.f350382l = c7791l.m32164j() == null ? null : (C85096d) c7791l.m32164j().mo32148i();
        if (c7791l.m32159e() != null) {
            this.f350380j = c7791l.m32159e().mo32148i();
        }
        if (c7791l.m32165k() != null) {
            this.f350383m = c7791l.m32165k().mo32148i();
        } else {
            this.f350383m = null;
        }
        if (c7791l.m32158d() != null) {
            this.f350384n = c7791l.m32158d().mo32148i();
        } else {
            this.f350384n = null;
        }
    }

    /* renamed from: a */
    public void m267600a(AbstractC24350b abstractC24350b) {
        abstractC24350b.m71973i(this.f350380j);
        abstractC24350b.m71973i(this.f350383m);
        abstractC24350b.m71973i(this.f350384n);
        abstractC24350b.m71973i(this.f350376f);
        abstractC24350b.m71973i(this.f350377g);
        abstractC24350b.m71973i(this.f350378h);
        abstractC24350b.m71973i(this.f350379i);
        abstractC24350b.m71973i(this.f350381k);
        abstractC24350b.m71973i(this.f350382l);
    }

    /* renamed from: b */
    public void m267601b(AbstractC85093a.b bVar) {
        AbstractC85093a<Integer, Integer> abstractC85093a = this.f350380j;
        if (abstractC85093a != null) {
            abstractC85093a.m267545a(bVar);
        }
        AbstractC85093a<?, Float> abstractC85093a2 = this.f350383m;
        if (abstractC85093a2 != null) {
            abstractC85093a2.m267545a(bVar);
        }
        AbstractC85093a<?, Float> abstractC85093a3 = this.f350384n;
        if (abstractC85093a3 != null) {
            abstractC85093a3.m267545a(bVar);
        }
        AbstractC85093a<PointF, PointF> abstractC85093a4 = this.f350376f;
        if (abstractC85093a4 != null) {
            abstractC85093a4.m267545a(bVar);
        }
        AbstractC85093a<?, PointF> abstractC85093a5 = this.f350377g;
        if (abstractC85093a5 != null) {
            abstractC85093a5.m267545a(bVar);
        }
        AbstractC85093a<C36311d, C36311d> abstractC85093a6 = this.f350378h;
        if (abstractC85093a6 != null) {
            abstractC85093a6.m267545a(bVar);
        }
        AbstractC85093a<Float, Float> abstractC85093a7 = this.f350379i;
        if (abstractC85093a7 != null) {
            abstractC85093a7.m267545a(bVar);
        }
        C85096d c85096d = this.f350381k;
        if (c85096d != null) {
            c85096d.m267545a(bVar);
        }
        C85096d c85096d2 = this.f350382l;
        if (c85096d2 != null) {
            c85096d2.m267545a(bVar);
        }
    }

    /* renamed from: c */
    public <T> boolean m267602c(T t14, C36310c<T> c36310c) {
        Float fValueOf = Float.valueOf(100.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        if (t14 == InterfaceC8626k0.f43682f) {
            AbstractC85093a<PointF, PointF> abstractC85093a = this.f350376f;
            if (abstractC85093a == null) {
                this.f350376f = new C85109q(c36310c, new PointF());
                return true;
            }
            abstractC85093a.m267558n(c36310c);
            return true;
        }
        if (t14 == InterfaceC8626k0.f43683g) {
            AbstractC85093a<?, PointF> abstractC85093a2 = this.f350377g;
            if (abstractC85093a2 == null) {
                this.f350377g = new C85109q(c36310c, new PointF());
                return true;
            }
            abstractC85093a2.m267558n(c36310c);
            return true;
        }
        if (t14 == InterfaceC8626k0.f43684h) {
            AbstractC85093a<?, PointF> abstractC85093a3 = this.f350377g;
            if (abstractC85093a3 instanceof C85106n) {
                ((C85106n) abstractC85093a3).m267595r(c36310c);
                return true;
            }
        }
        if (t14 == InterfaceC8626k0.f43685i) {
            AbstractC85093a<?, PointF> abstractC85093a4 = this.f350377g;
            if (abstractC85093a4 instanceof C85106n) {
                ((C85106n) abstractC85093a4).m267596s(c36310c);
                return true;
            }
        }
        if (t14 == InterfaceC8626k0.f43691o) {
            AbstractC85093a<C36311d, C36311d> abstractC85093a5 = this.f350378h;
            if (abstractC85093a5 == null) {
                this.f350378h = new C85109q(c36310c, new C36311d());
                return true;
            }
            abstractC85093a5.m267558n(c36310c);
            return true;
        }
        if (t14 == InterfaceC8626k0.f43692p) {
            AbstractC85093a<Float, Float> abstractC85093a6 = this.f350379i;
            if (abstractC85093a6 == null) {
                this.f350379i = new C85109q(c36310c, fValueOf2);
                return true;
            }
            abstractC85093a6.m267558n(c36310c);
            return true;
        }
        if (t14 == InterfaceC8626k0.f43679c) {
            AbstractC85093a<Integer, Integer> abstractC85093a7 = this.f350380j;
            if (abstractC85093a7 == null) {
                this.f350380j = new C85109q(c36310c, 100);
                return true;
            }
            abstractC85093a7.m267558n(c36310c);
            return true;
        }
        if (t14 == InterfaceC8626k0.f43664C) {
            AbstractC85093a<?, Float> abstractC85093a8 = this.f350383m;
            if (abstractC85093a8 == null) {
                this.f350383m = new C85109q(c36310c, fValueOf);
                return true;
            }
            abstractC85093a8.m267558n(c36310c);
            return true;
        }
        if (t14 == InterfaceC8626k0.f43665D) {
            AbstractC85093a<?, Float> abstractC85093a9 = this.f350384n;
            if (abstractC85093a9 == null) {
                this.f350384n = new C85109q(c36310c, fValueOf);
                return true;
            }
            abstractC85093a9.m267558n(c36310c);
            return true;
        }
        if (t14 == InterfaceC8626k0.f43693q) {
            if (this.f350381k == null) {
                this.f350381k = new C85096d(Collections.singletonList(new C36308a(fValueOf2)));
            }
            this.f350381k.m267558n(c36310c);
            return true;
        }
        if (t14 != InterfaceC8626k0.f43694r) {
            return false;
        }
        if (this.f350382l == null) {
            this.f350382l = new C85096d(Collections.singletonList(new C36308a(fValueOf2)));
        }
        this.f350382l.m267558n(c36310c);
        return true;
    }

    /* renamed from: d */
    public final void m267603d() {
        for (int i14 = 0; i14 < 9; i14++) {
            this.f350375e[i14] = 0.0f;
        }
    }

    /* renamed from: e */
    public AbstractC85093a<?, Float> m267604e() {
        return this.f350384n;
    }

    /* renamed from: f */
    public Matrix m267605f() {
        PointF pointFMo267552h;
        PointF pointFMo267552h2;
        this.f350371a.reset();
        AbstractC85093a<?, PointF> abstractC85093a = this.f350377g;
        if (abstractC85093a != null && (pointFMo267552h2 = abstractC85093a.mo267552h()) != null) {
            float f14 = pointFMo267552h2.x;
            if (f14 != 0.0f || pointFMo267552h2.y != 0.0f) {
                this.f350371a.preTranslate(f14, pointFMo267552h2.y);
            }
        }
        AbstractC85093a<Float, Float> abstractC85093a2 = this.f350379i;
        if (abstractC85093a2 != null) {
            float fFloatValue = abstractC85093a2 instanceof C85109q ? abstractC85093a2.mo267552h().floatValue() : ((C85096d) abstractC85093a2).m267575p();
            if (fFloatValue != 0.0f) {
                this.f350371a.preRotate(fFloatValue);
            }
        }
        if (this.f350381k != null) {
            float fCos = this.f350382l == null ? 0.0f : (float) Math.cos(Math.toRadians((-r3.m267575p()) + 90.0f));
            float fSin = this.f350382l == null ? 1.0f : (float) Math.sin(Math.toRadians((-r5.m267575p()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(r0.m267575p()));
            m267603d();
            float[] fArr = this.f350375e;
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f15 = -fSin;
            fArr[3] = f15;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            this.f350372b.setValues(fArr);
            m267603d();
            float[] fArr2 = this.f350375e;
            fArr2[0] = 1.0f;
            fArr2[3] = fTan;
            fArr2[4] = 1.0f;
            fArr2[8] = 1.0f;
            this.f350373c.setValues(fArr2);
            m267603d();
            float[] fArr3 = this.f350375e;
            fArr3[0] = fCos;
            fArr3[1] = f15;
            fArr3[3] = fSin;
            fArr3[4] = fCos;
            fArr3[8] = 1.0f;
            this.f350374d.setValues(fArr3);
            this.f350373c.preConcat(this.f350372b);
            this.f350374d.preConcat(this.f350373c);
            this.f350371a.preConcat(this.f350374d);
        }
        AbstractC85093a<C36311d, C36311d> abstractC85093a3 = this.f350378h;
        if (abstractC85093a3 != null) {
            C36311d c36311dMo267552h = abstractC85093a3.mo267552h();
            if (c36311dMo267552h.m108605b() != 1.0f || c36311dMo267552h.m108606c() != 1.0f) {
                this.f350371a.preScale(c36311dMo267552h.m108605b(), c36311dMo267552h.m108606c());
            }
        }
        AbstractC85093a<PointF, PointF> abstractC85093a4 = this.f350376f;
        if (abstractC85093a4 != null && (((pointFMo267552h = abstractC85093a4.mo267552h()) != null && pointFMo267552h.x != 0.0f) || pointFMo267552h.y != 0.0f)) {
            this.f350371a.preTranslate(-pointFMo267552h.x, -pointFMo267552h.y);
        }
        return this.f350371a;
    }

    /* renamed from: g */
    public Matrix m267606g(float f14) {
        AbstractC85093a<?, PointF> abstractC85093a = this.f350377g;
        PointF pointFMo267552h = abstractC85093a == null ? null : abstractC85093a.mo267552h();
        AbstractC85093a<C36311d, C36311d> abstractC85093a2 = this.f350378h;
        C36311d c36311dMo267552h = abstractC85093a2 == null ? null : abstractC85093a2.mo267552h();
        this.f350371a.reset();
        if (pointFMo267552h != null) {
            this.f350371a.preTranslate(pointFMo267552h.x * f14, pointFMo267552h.y * f14);
        }
        if (c36311dMo267552h != null) {
            double d14 = f14;
            this.f350371a.preScale((float) Math.pow(c36311dMo267552h.m108605b(), d14), (float) Math.pow(c36311dMo267552h.m108606c(), d14));
        }
        AbstractC85093a<Float, Float> abstractC85093a3 = this.f350379i;
        if (abstractC85093a3 != null) {
            float fFloatValue = abstractC85093a3.mo267552h().floatValue();
            AbstractC85093a<PointF, PointF> abstractC85093a4 = this.f350376f;
            PointF pointFMo267552h2 = abstractC85093a4 != null ? abstractC85093a4.mo267552h() : null;
            this.f350371a.preRotate(fFloatValue * f14, pointFMo267552h2 == null ? 0.0f : pointFMo267552h2.x, pointFMo267552h2 != null ? pointFMo267552h2.y : 0.0f);
        }
        return this.f350371a;
    }

    /* renamed from: h */
    public AbstractC85093a<?, Integer> m267607h() {
        return this.f350380j;
    }

    /* renamed from: i */
    public AbstractC85093a<?, Float> m267608i() {
        return this.f350383m;
    }

    /* renamed from: j */
    public void m267609j(float f14) {
        AbstractC85093a<Integer, Integer> abstractC85093a = this.f350380j;
        if (abstractC85093a != null) {
            abstractC85093a.mo267557m(f14);
        }
        AbstractC85093a<?, Float> abstractC85093a2 = this.f350383m;
        if (abstractC85093a2 != null) {
            abstractC85093a2.mo267557m(f14);
        }
        AbstractC85093a<?, Float> abstractC85093a3 = this.f350384n;
        if (abstractC85093a3 != null) {
            abstractC85093a3.mo267557m(f14);
        }
        AbstractC85093a<PointF, PointF> abstractC85093a4 = this.f350376f;
        if (abstractC85093a4 != null) {
            abstractC85093a4.mo267557m(f14);
        }
        AbstractC85093a<?, PointF> abstractC85093a5 = this.f350377g;
        if (abstractC85093a5 != null) {
            abstractC85093a5.mo267557m(f14);
        }
        AbstractC85093a<C36311d, C36311d> abstractC85093a6 = this.f350378h;
        if (abstractC85093a6 != null) {
            abstractC85093a6.mo267557m(f14);
        }
        AbstractC85093a<Float, Float> abstractC85093a7 = this.f350379i;
        if (abstractC85093a7 != null) {
            abstractC85093a7.mo267557m(f14);
        }
        C85096d c85096d = this.f350381k;
        if (c85096d != null) {
            c85096d.mo267557m(f14);
        }
        C85096d c85096d2 = this.f350382l;
        if (c85096d2 != null) {
            c85096d2.mo267557m(f14);
        }
    }
}
