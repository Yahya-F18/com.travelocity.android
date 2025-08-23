package p732x9;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import ba.C6262e;
import com.airbnb.lottie.InterfaceC8626k0;
import com.airbnb.lottie.LottieDrawable;
import java.util.List;
import p174da.C21399k;
import p205ea.AbstractC24350b;
import p315ia.C33943g;
import p341ja.C36310c;
import p769y9.AbstractC85093a;
import p769y9.C85096d;

/* compiled from: RectangleContent.java */
/* renamed from: x9.o */
/* loaded from: classes12.dex */
public class C81842o implements AbstractC85093a.b, InterfaceC81838k, InterfaceC81840m {

    /* renamed from: c */
    public final String f338516c;

    /* renamed from: d */
    public final boolean f338517d;

    /* renamed from: e */
    public final LottieDrawable f338518e;

    /* renamed from: f */
    public final AbstractC85093a<?, PointF> f338519f;

    /* renamed from: g */
    public final AbstractC85093a<?, PointF> f338520g;

    /* renamed from: h */
    public final AbstractC85093a<?, Float> f338521h;

    /* renamed from: k */
    public boolean f338524k;

    /* renamed from: a */
    public final Path f338514a = new Path();

    /* renamed from: b */
    public final RectF f338515b = new RectF();

    /* renamed from: i */
    public final C81829b f338522i = new C81829b();

    /* renamed from: j */
    public AbstractC85093a<Float, Float> f338523j = null;

    public C81842o(LottieDrawable lottieDrawable, AbstractC24350b abstractC24350b, C21399k c21399k) {
        this.f338516c = c21399k.m62833c();
        this.f338517d = c21399k.m62836f();
        this.f338518e = lottieDrawable;
        AbstractC85093a<PointF, PointF> abstractC85093aMo32148i = c21399k.m62834d().mo32148i();
        this.f338519f = abstractC85093aMo32148i;
        AbstractC85093a<PointF, PointF> abstractC85093aMo32148i2 = c21399k.m62835e().mo32148i();
        this.f338520g = abstractC85093aMo32148i2;
        AbstractC85093a<Float, Float> abstractC85093aMo32148i3 = c21399k.m62832b().mo32148i();
        this.f338521h = abstractC85093aMo32148i3;
        abstractC24350b.m71973i(abstractC85093aMo32148i);
        abstractC24350b.m71973i(abstractC85093aMo32148i2);
        abstractC24350b.m71973i(abstractC85093aMo32148i3);
        abstractC85093aMo32148i.m267545a(this);
        abstractC85093aMo32148i2.m267545a(this);
        abstractC85093aMo32148i3.m267545a(this);
    }

    /* renamed from: d */
    private void m259237d() {
        this.f338524k = false;
        this.f338518e.invalidateSelf();
    }

    @Override // ba.InterfaceC6263f
    /* renamed from: a */
    public <T> void mo27534a(T t14, C36310c<T> c36310c) {
        if (t14 == InterfaceC8626k0.f43688l) {
            this.f338520g.m267558n(c36310c);
        } else if (t14 == InterfaceC8626k0.f43690n) {
            this.f338519f.m267558n(c36310c);
        } else if (t14 == InterfaceC8626k0.f43689m) {
            this.f338521h.m267558n(c36310c);
        }
    }

    @Override // p769y9.AbstractC85093a.b
    /* renamed from: f */
    public void mo71954f() {
        m259237d();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    @Override // p732x9.InterfaceC81830c
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo71972g(java.util.List<p732x9.InterfaceC81830c> r5, java.util.List<p732x9.InterfaceC81830c> r6) {
        /*
            r4 = this;
            r6 = 0
        L1:
            int r0 = r5.size()
            if (r6 >= r0) goto L34
            java.lang.Object r0 = r5.get(r6)
            x9.c r0 = (p732x9.InterfaceC81830c) r0
            boolean r1 = r0 instanceof p732x9.C81848u
            if (r1 == 0) goto L25
            r1 = r0
            x9.u r1 = (p732x9.C81848u) r1
            da.s$a r2 = r1.m259248j()
            da.s$a r3 = p174da.C21407s.a.SIMULTANEOUSLY
            if (r2 != r3) goto L25
            x9.b r0 = r4.f338522i
            r0.m259214a(r1)
            r1.m259244a(r4)
            goto L31
        L25:
            boolean r1 = r0 instanceof p732x9.C81844q
            if (r1 == 0) goto L31
            x9.q r0 = (p732x9.C81844q) r0
            y9.a r0 = r0.m259241h()
            r4.f338523j = r0
        L31:
            int r6 = r6 + 1
            goto L1
        L34:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p732x9.C81842o.mo71972g(java.util.List, java.util.List):void");
    }

    @Override // p732x9.InterfaceC81830c
    public String getName() {
        return this.f338516c;
    }

    @Override // p732x9.InterfaceC81840m
    public Path getPath() {
        AbstractC85093a<Float, Float> abstractC85093a;
        if (this.f338524k) {
            return this.f338514a;
        }
        this.f338514a.reset();
        if (this.f338517d) {
            this.f338524k = true;
            return this.f338514a;
        }
        PointF pointFMo267552h = this.f338520g.mo267552h();
        float f14 = pointFMo267552h.x / 2.0f;
        float f15 = pointFMo267552h.y / 2.0f;
        AbstractC85093a<?, Float> abstractC85093a2 = this.f338521h;
        float fM267575p = abstractC85093a2 == null ? 0.0f : ((C85096d) abstractC85093a2).m267575p();
        if (fM267575p == 0.0f && (abstractC85093a = this.f338523j) != null) {
            fM267575p = Math.min(abstractC85093a.mo267552h().floatValue(), Math.min(f14, f15));
        }
        float fMin = Math.min(f14, f15);
        if (fM267575p > fMin) {
            fM267575p = fMin;
        }
        PointF pointFMo267552h2 = this.f338519f.mo267552h();
        this.f338514a.moveTo(pointFMo267552h2.x + f14, (pointFMo267552h2.y - f15) + fM267575p);
        this.f338514a.lineTo(pointFMo267552h2.x + f14, (pointFMo267552h2.y + f15) - fM267575p);
        if (fM267575p > 0.0f) {
            RectF rectF = this.f338515b;
            float f16 = pointFMo267552h2.x;
            float f17 = fM267575p * 2.0f;
            float f18 = pointFMo267552h2.y;
            rectF.set((f16 + f14) - f17, (f18 + f15) - f17, f16 + f14, f18 + f15);
            this.f338514a.arcTo(this.f338515b, 0.0f, 90.0f, false);
        }
        this.f338514a.lineTo((pointFMo267552h2.x - f14) + fM267575p, pointFMo267552h2.y + f15);
        if (fM267575p > 0.0f) {
            RectF rectF2 = this.f338515b;
            float f19 = pointFMo267552h2.x;
            float f24 = pointFMo267552h2.y;
            float f25 = fM267575p * 2.0f;
            rectF2.set(f19 - f14, (f24 + f15) - f25, (f19 - f14) + f25, f24 + f15);
            this.f338514a.arcTo(this.f338515b, 90.0f, 90.0f, false);
        }
        this.f338514a.lineTo(pointFMo267552h2.x - f14, (pointFMo267552h2.y - f15) + fM267575p);
        if (fM267575p > 0.0f) {
            RectF rectF3 = this.f338515b;
            float f26 = pointFMo267552h2.x;
            float f27 = pointFMo267552h2.y;
            float f28 = fM267575p * 2.0f;
            rectF3.set(f26 - f14, f27 - f15, (f26 - f14) + f28, (f27 - f15) + f28);
            this.f338514a.arcTo(this.f338515b, 180.0f, 90.0f, false);
        }
        this.f338514a.lineTo((pointFMo267552h2.x + f14) - fM267575p, pointFMo267552h2.y - f15);
        if (fM267575p > 0.0f) {
            RectF rectF4 = this.f338515b;
            float f29 = pointFMo267552h2.x;
            float f34 = fM267575p * 2.0f;
            float f35 = pointFMo267552h2.y;
            rectF4.set((f29 + f14) - f34, f35 - f15, f29 + f14, (f35 - f15) + f34);
            this.f338514a.arcTo(this.f338515b, 270.0f, 90.0f, false);
        }
        this.f338514a.close();
        this.f338522i.m259215b(this.f338514a);
        this.f338524k = true;
        return this.f338514a;
    }

    @Override // ba.InterfaceC6263f
    /* renamed from: h */
    public void mo27535h(C6262e c6262e, int i14, List<C6262e> list, C6262e c6262e2) {
        C33943g.m101003k(c6262e, i14, list, c6262e2, this);
    }
}
