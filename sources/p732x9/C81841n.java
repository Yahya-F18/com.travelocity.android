package p732x9;

import android.graphics.Path;
import android.graphics.PointF;
import ba.C6262e;
import com.airbnb.lottie.InterfaceC8626k0;
import com.airbnb.lottie.LottieDrawable;
import com.expedia.p125lx.common.MapConstants;
import java.util.List;
import p174da.C21398j;
import p174da.C21407s;
import p205ea.AbstractC24350b;
import p315ia.C33943g;
import p341ja.C36310c;
import p769y9.AbstractC85093a;

/* compiled from: PolystarContent.java */
/* renamed from: x9.n */
/* loaded from: classes12.dex */
public class C81841n implements InterfaceC81840m, AbstractC85093a.b, InterfaceC81838k {

    /* renamed from: b */
    public final String f338499b;

    /* renamed from: c */
    public final LottieDrawable f338500c;

    /* renamed from: d */
    public final C21398j.a f338501d;

    /* renamed from: e */
    public final boolean f338502e;

    /* renamed from: f */
    public final boolean f338503f;

    /* renamed from: g */
    public final AbstractC85093a<?, Float> f338504g;

    /* renamed from: h */
    public final AbstractC85093a<?, PointF> f338505h;

    /* renamed from: i */
    public final AbstractC85093a<?, Float> f338506i;

    /* renamed from: j */
    public final AbstractC85093a<?, Float> f338507j;

    /* renamed from: k */
    public final AbstractC85093a<?, Float> f338508k;

    /* renamed from: l */
    public final AbstractC85093a<?, Float> f338509l;

    /* renamed from: m */
    public final AbstractC85093a<?, Float> f338510m;

    /* renamed from: o */
    public boolean f338512o;

    /* renamed from: a */
    public final Path f338498a = new Path();

    /* renamed from: n */
    public final C81829b f338511n = new C81829b();

    /* compiled from: PolystarContent.java */
    /* renamed from: x9.n$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f338513a;

        static {
            int[] iArr = new int[C21398j.a.values().length];
            f338513a = iArr;
            try {
                iArr[C21398j.a.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f338513a[C21398j.a.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public C81841n(LottieDrawable lottieDrawable, AbstractC24350b abstractC24350b, C21398j c21398j) {
        this.f338500c = lottieDrawable;
        this.f338499b = c21398j.m62821d();
        C21398j.a aVarM62827j = c21398j.m62827j();
        this.f338501d = aVarM62827j;
        this.f338502e = c21398j.m62828k();
        this.f338503f = c21398j.m62829l();
        AbstractC85093a<Float, Float> abstractC85093aMo32148i = c21398j.m62824g().mo32148i();
        this.f338504g = abstractC85093aMo32148i;
        AbstractC85093a<PointF, PointF> abstractC85093aMo32148i2 = c21398j.m62825h().mo32148i();
        this.f338505h = abstractC85093aMo32148i2;
        AbstractC85093a<Float, Float> abstractC85093aMo32148i3 = c21398j.m62826i().mo32148i();
        this.f338506i = abstractC85093aMo32148i3;
        AbstractC85093a<Float, Float> abstractC85093aMo32148i4 = c21398j.m62822e().mo32148i();
        this.f338508k = abstractC85093aMo32148i4;
        AbstractC85093a<Float, Float> abstractC85093aMo32148i5 = c21398j.m62823f().mo32148i();
        this.f338510m = abstractC85093aMo32148i5;
        C21398j.a aVar = C21398j.a.STAR;
        if (aVarM62827j == aVar) {
            this.f338507j = c21398j.m62819b().mo32148i();
            this.f338509l = c21398j.m62820c().mo32148i();
        } else {
            this.f338507j = null;
            this.f338509l = null;
        }
        abstractC24350b.m71973i(abstractC85093aMo32148i);
        abstractC24350b.m71973i(abstractC85093aMo32148i2);
        abstractC24350b.m71973i(abstractC85093aMo32148i3);
        abstractC24350b.m71973i(abstractC85093aMo32148i4);
        abstractC24350b.m71973i(abstractC85093aMo32148i5);
        if (aVarM62827j == aVar) {
            abstractC24350b.m71973i(this.f338507j);
            abstractC24350b.m71973i(this.f338509l);
        }
        abstractC85093aMo32148i.m267545a(this);
        abstractC85093aMo32148i2.m267545a(this);
        abstractC85093aMo32148i3.m267545a(this);
        abstractC85093aMo32148i4.m267545a(this);
        abstractC85093aMo32148i5.m267545a(this);
        if (aVarM62827j == aVar) {
            this.f338507j.m267545a(this);
            this.f338509l.m267545a(this);
        }
    }

    /* renamed from: j */
    private void m259234j() {
        this.f338512o = false;
        this.f338500c.invalidateSelf();
    }

    @Override // ba.InterfaceC6263f
    /* renamed from: a */
    public <T> void mo27534a(T t14, C36310c<T> c36310c) {
        AbstractC85093a<?, Float> abstractC85093a;
        AbstractC85093a<?, Float> abstractC85093a2;
        if (t14 == InterfaceC8626k0.f43699w) {
            this.f338504g.m267558n(c36310c);
            return;
        }
        if (t14 == InterfaceC8626k0.f43700x) {
            this.f338506i.m267558n(c36310c);
            return;
        }
        if (t14 == InterfaceC8626k0.f43690n) {
            this.f338505h.m267558n(c36310c);
            return;
        }
        if (t14 == InterfaceC8626k0.f43701y && (abstractC85093a2 = this.f338507j) != null) {
            abstractC85093a2.m267558n(c36310c);
            return;
        }
        if (t14 == InterfaceC8626k0.f43702z) {
            this.f338508k.m267558n(c36310c);
            return;
        }
        if (t14 == InterfaceC8626k0.f43662A && (abstractC85093a = this.f338509l) != null) {
            abstractC85093a.m267558n(c36310c);
        } else if (t14 == InterfaceC8626k0.f43663B) {
            this.f338510m.m267558n(c36310c);
        }
    }

    /* renamed from: d */
    public final void m259235d() {
        double d14;
        int iFloor = (int) Math.floor(this.f338504g.mo267552h().floatValue());
        double radians = Math.toRadians((this.f338506i == null ? MapConstants.DEFAULT_COORDINATE : r2.mo267552h().floatValue()) - 90.0d);
        double d15 = iFloor;
        float fFloatValue = this.f338510m.mo267552h().floatValue() / 100.0f;
        float fFloatValue2 = this.f338508k.mo267552h().floatValue();
        double d16 = fFloatValue2;
        float fCos = (float) (Math.cos(radians) * d16);
        float fSin = (float) (Math.sin(radians) * d16);
        this.f338498a.moveTo(fCos, fSin);
        double d17 = (float) (6.283185307179586d / d15);
        double d18 = radians + d17;
        double dCeil = Math.ceil(d15);
        int i14 = 0;
        while (i14 < dCeil) {
            float fCos2 = (float) (Math.cos(d18) * d16);
            int i15 = i14;
            double d19 = d18;
            float fSin2 = (float) (d16 * Math.sin(d18));
            if (fFloatValue != 0.0f) {
                d14 = dCeil;
                double dAtan2 = (float) (Math.atan2(fSin, fCos) - 1.5707963267948966d);
                float fCos3 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                double dAtan22 = (float) (Math.atan2(fSin2, fCos2) - 1.5707963267948966d);
                float f14 = fFloatValue2 * fFloatValue * 0.25f;
                this.f338498a.cubicTo(fCos - (f14 * fCos3), fSin - (f14 * fSin3), fCos2 + (((float) Math.cos(dAtan22)) * f14), fSin2 + (f14 * ((float) Math.sin(dAtan22))), fCos2, fSin2);
                fCos = fCos2;
                fSin = fSin2;
            } else {
                fSin = fSin2;
                d14 = dCeil;
                fCos = fCos2;
                this.f338498a.lineTo(fCos, fSin);
            }
            d18 = d19 + d17;
            i14 = i15 + 1;
            dCeil = d14;
        }
        PointF pointFMo267552h = this.f338505h.mo267552h();
        this.f338498a.offset(pointFMo267552h.x, pointFMo267552h.y);
        this.f338498a.close();
    }

    @Override // p769y9.AbstractC85093a.b
    /* renamed from: f */
    public void mo71954f() {
        m259234j();
    }

    @Override // p732x9.InterfaceC81830c
    /* renamed from: g */
    public void mo71972g(List<InterfaceC81830c> list, List<InterfaceC81830c> list2) {
        for (int i14 = 0; i14 < list.size(); i14++) {
            InterfaceC81830c interfaceC81830c = list.get(i14);
            if (interfaceC81830c instanceof C81848u) {
                C81848u c81848u = (C81848u) interfaceC81830c;
                if (c81848u.m259248j() == C21407s.a.SIMULTANEOUSLY) {
                    this.f338511n.m259214a(c81848u);
                    c81848u.m259244a(this);
                }
            }
        }
    }

    @Override // p732x9.InterfaceC81830c
    public String getName() {
        return this.f338499b;
    }

    @Override // p732x9.InterfaceC81840m
    public Path getPath() {
        if (this.f338512o) {
            return this.f338498a;
        }
        this.f338498a.reset();
        if (this.f338502e) {
            this.f338512o = true;
            return this.f338498a;
        }
        int i14 = a.f338513a[this.f338501d.ordinal()];
        if (i14 == 1) {
            m259236i();
        } else if (i14 == 2) {
            m259235d();
        }
        this.f338498a.close();
        this.f338511n.m259215b(this.f338498a);
        this.f338512o = true;
        return this.f338498a;
    }

    @Override // ba.InterfaceC6263f
    /* renamed from: h */
    public void mo27535h(C6262e c6262e, int i14, List<C6262e> list, C6262e c6262e2) {
        C33943g.m101003k(c6262e, i14, list, c6262e2, this);
    }

    /* renamed from: i */
    public final void m259236i() {
        float f14;
        float f15;
        int i14;
        float fCos;
        float fSin;
        float f16;
        float f17;
        double d14;
        float f18;
        int i15;
        float f19;
        double d15;
        float f24;
        float f25;
        double d16;
        float f26;
        float f27;
        float fFloatValue = this.f338504g.mo267552h().floatValue();
        double radians = Math.toRadians((this.f338506i == null ? MapConstants.DEFAULT_COORDINATE : r2.mo267552h().floatValue()) - 90.0d);
        double d17 = fFloatValue;
        float f28 = (float) (6.283185307179586d / d17);
        if (this.f338503f) {
            f28 *= -1.0f;
        }
        float f29 = f28 / 2.0f;
        float f34 = fFloatValue - ((int) fFloatValue);
        int i16 = (f34 > 0.0f ? 1 : (f34 == 0.0f ? 0 : -1));
        if (i16 != 0) {
            radians += (1.0f - f34) * f29;
        }
        float fFloatValue2 = this.f338508k.mo267552h().floatValue();
        float fFloatValue3 = this.f338507j.mo267552h().floatValue();
        AbstractC85093a<?, Float> abstractC85093a = this.f338509l;
        float fFloatValue4 = abstractC85093a != null ? abstractC85093a.mo267552h().floatValue() / 100.0f : 0.0f;
        AbstractC85093a<?, Float> abstractC85093a2 = this.f338510m;
        float fFloatValue5 = abstractC85093a2 != null ? abstractC85093a2.mo267552h().floatValue() / 100.0f : 0.0f;
        if (i16 != 0) {
            f18 = ((fFloatValue2 - fFloatValue3) * f34) + fFloatValue3;
            f15 = 0.0f;
            i14 = i16;
            double d18 = f18;
            f14 = 2.0f;
            float fCos2 = (float) (d18 * Math.cos(radians));
            fSin = (float) (d18 * Math.sin(radians));
            this.f338498a.moveTo(fCos2, fSin);
            d14 = radians + ((f28 * f34) / 2.0f);
            f16 = f34;
            fCos = fCos2;
            f17 = f29;
        } else {
            f14 = 2.0f;
            f15 = 0.0f;
            i14 = i16;
            double d19 = fFloatValue2;
            fCos = (float) (Math.cos(radians) * d19);
            fSin = (float) (d19 * Math.sin(radians));
            this.f338498a.moveTo(fCos, fSin);
            f16 = f34;
            f17 = f29;
            d14 = radians + f17;
            f18 = 0.0f;
        }
        double dCeil = Math.ceil(d17) * 2.0d;
        int i17 = 0;
        boolean z14 = false;
        double d24 = d14;
        float f35 = fSin;
        float f36 = fCos;
        double d25 = d24;
        while (true) {
            double d26 = i17;
            if (d26 >= dCeil) {
                PointF pointFMo267552h = this.f338505h.mo267552h();
                this.f338498a.offset(pointFMo267552h.x, pointFMo267552h.y);
                this.f338498a.close();
                return;
            }
            float f37 = z14 ? fFloatValue2 : fFloatValue3;
            if (f18 == f15 || d26 != dCeil - 2.0d) {
                i15 = i17;
                f19 = f17;
            } else {
                i15 = i17;
                f19 = (f28 * f16) / f14;
            }
            if (f18 == f15 || d26 != dCeil - 1.0d) {
                d15 = d26;
                f24 = f37;
            } else {
                d15 = d26;
                f24 = f18;
            }
            double d27 = f24;
            float fCos3 = (float) (d27 * Math.cos(d25));
            float f38 = f28;
            float fSin2 = (float) (d27 * Math.sin(d25));
            if (fFloatValue4 == f15 && fFloatValue5 == f15) {
                this.f338498a.lineTo(fCos3, fSin2);
                f27 = fCos3;
                f26 = fSin2;
                f25 = f17;
                d16 = d25;
            } else {
                f25 = f17;
                d16 = d25;
                double dAtan2 = (float) (Math.atan2(f35, f36) - 1.5707963267948966d);
                float fCos4 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                float f39 = f36;
                float f44 = f35;
                f26 = fSin2;
                double dAtan22 = (float) (Math.atan2(fSin2, fCos3) - 1.5707963267948966d);
                float fCos5 = (float) Math.cos(dAtan22);
                float fSin4 = (float) Math.sin(dAtan22);
                float f45 = z14 ? fFloatValue4 : fFloatValue5;
                float f46 = z14 ? fFloatValue5 : fFloatValue4;
                float f47 = (z14 ? fFloatValue3 : fFloatValue2) * f45 * 0.47829f;
                float f48 = fCos4 * f47;
                float f49 = f47 * fSin3;
                float f54 = (z14 ? fFloatValue2 : fFloatValue3) * f46 * 0.47829f;
                float f55 = fCos5 * f54;
                float f56 = f54 * fSin4;
                if (i14 != 0) {
                    if (i15 == 0) {
                        f48 *= f16;
                        f49 *= f16;
                    } else if (d15 == dCeil - 1.0d) {
                        f55 *= f16;
                        f56 *= f16;
                    }
                }
                f27 = fCos3;
                this.f338498a.cubicTo(f39 - f48, f44 - f49, fCos3 + f55, f26 + f56, f27, f26);
            }
            d25 = d16 + f19;
            z14 = !z14;
            i17 = i15 + 1;
            f17 = f25;
            f36 = f27;
            f35 = f26;
            f28 = f38;
        }
    }
}
