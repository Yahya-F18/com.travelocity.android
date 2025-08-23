package p732x9;

import android.graphics.Path;
import android.graphics.PointF;
import ba.C6262e;
import com.airbnb.lottie.InterfaceC8626k0;
import com.airbnb.lottie.LottieDrawable;
import java.util.List;
import p174da.C21390b;
import p174da.C21407s;
import p205ea.AbstractC24350b;
import p315ia.C33943g;
import p341ja.C36310c;
import p769y9.AbstractC85093a;

/* compiled from: EllipseContent.java */
/* renamed from: x9.f */
/* loaded from: classes12.dex */
public class C81833f implements InterfaceC81840m, AbstractC85093a.b, InterfaceC81838k {

    /* renamed from: b */
    public final String f338439b;

    /* renamed from: c */
    public final LottieDrawable f338440c;

    /* renamed from: d */
    public final AbstractC85093a<?, PointF> f338441d;

    /* renamed from: e */
    public final AbstractC85093a<?, PointF> f338442e;

    /* renamed from: f */
    public final C21390b f338443f;

    /* renamed from: h */
    public boolean f338445h;

    /* renamed from: a */
    public final Path f338438a = new Path();

    /* renamed from: g */
    public final C81829b f338444g = new C81829b();

    public C81833f(LottieDrawable lottieDrawable, AbstractC24350b abstractC24350b, C21390b c21390b) {
        this.f338439b = c21390b.m62776b();
        this.f338440c = lottieDrawable;
        AbstractC85093a<PointF, PointF> abstractC85093aMo32148i = c21390b.m62778d().mo32148i();
        this.f338441d = abstractC85093aMo32148i;
        AbstractC85093a<PointF, PointF> abstractC85093aMo32148i2 = c21390b.m62777c().mo32148i();
        this.f338442e = abstractC85093aMo32148i2;
        this.f338443f = c21390b;
        abstractC24350b.m71973i(abstractC85093aMo32148i);
        abstractC24350b.m71973i(abstractC85093aMo32148i2);
        abstractC85093aMo32148i.m267545a(this);
        abstractC85093aMo32148i2.m267545a(this);
    }

    @Override // ba.InterfaceC6263f
    /* renamed from: a */
    public <T> void mo27534a(T t14, C36310c<T> c36310c) {
        if (t14 == InterfaceC8626k0.f43687k) {
            this.f338441d.m267558n(c36310c);
        } else if (t14 == InterfaceC8626k0.f43690n) {
            this.f338442e.m267558n(c36310c);
        }
    }

    /* renamed from: d */
    public final void m259222d() {
        this.f338445h = false;
        this.f338440c.invalidateSelf();
    }

    @Override // p769y9.AbstractC85093a.b
    /* renamed from: f */
    public void mo71954f() {
        m259222d();
    }

    @Override // p732x9.InterfaceC81830c
    /* renamed from: g */
    public void mo71972g(List<InterfaceC81830c> list, List<InterfaceC81830c> list2) {
        for (int i14 = 0; i14 < list.size(); i14++) {
            InterfaceC81830c interfaceC81830c = list.get(i14);
            if (interfaceC81830c instanceof C81848u) {
                C81848u c81848u = (C81848u) interfaceC81830c;
                if (c81848u.m259248j() == C21407s.a.SIMULTANEOUSLY) {
                    this.f338444g.m259214a(c81848u);
                    c81848u.m259244a(this);
                }
            }
        }
    }

    @Override // p732x9.InterfaceC81830c
    public String getName() {
        return this.f338439b;
    }

    @Override // p732x9.InterfaceC81840m
    public Path getPath() {
        if (this.f338445h) {
            return this.f338438a;
        }
        this.f338438a.reset();
        if (this.f338443f.m62779e()) {
            this.f338445h = true;
            return this.f338438a;
        }
        PointF pointFMo267552h = this.f338441d.mo267552h();
        float f14 = pointFMo267552h.x / 2.0f;
        float f15 = pointFMo267552h.y / 2.0f;
        float f16 = f14 * 0.55228f;
        float f17 = 0.55228f * f15;
        this.f338438a.reset();
        if (this.f338443f.m62780f()) {
            float f18 = -f15;
            this.f338438a.moveTo(0.0f, f18);
            float f19 = 0.0f - f16;
            float f24 = -f14;
            float f25 = 0.0f - f17;
            this.f338438a.cubicTo(f19, f18, f24, f25, f24, 0.0f);
            float f26 = f17 + 0.0f;
            this.f338438a.cubicTo(f24, f26, f19, f15, 0.0f, f15);
            float f27 = f16 + 0.0f;
            this.f338438a.cubicTo(f27, f15, f14, f26, f14, 0.0f);
            this.f338438a.cubicTo(f14, f25, f27, f18, 0.0f, f18);
        } else {
            float f28 = -f15;
            this.f338438a.moveTo(0.0f, f28);
            float f29 = f16 + 0.0f;
            float f34 = 0.0f - f17;
            this.f338438a.cubicTo(f29, f28, f14, f34, f14, 0.0f);
            float f35 = f17 + 0.0f;
            this.f338438a.cubicTo(f14, f35, f29, f15, 0.0f, f15);
            float f36 = 0.0f - f16;
            float f37 = -f14;
            this.f338438a.cubicTo(f36, f15, f37, f35, f37, 0.0f);
            this.f338438a.cubicTo(f37, f34, f36, f28, 0.0f, f28);
        }
        PointF pointFMo267552h2 = this.f338442e.mo267552h();
        this.f338438a.offset(pointFMo267552h2.x, pointFMo267552h2.y);
        this.f338438a.close();
        this.f338444g.m259215b(this.f338438a);
        this.f338445h = true;
        return this.f338438a;
    }

    @Override // ba.InterfaceC6263f
    /* renamed from: h */
    public void mo27535h(C6262e c6262e, int i14, List<C6262e> list, C6262e c6262e2) {
        C33943g.m101003k(c6262e, i14, list, c6262e2, this);
    }
}
