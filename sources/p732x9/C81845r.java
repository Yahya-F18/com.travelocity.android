package p732x9;

import android.graphics.Path;
import com.airbnb.lottie.LottieDrawable;
import p174da.C21405q;
import p205ea.AbstractC24350b;
import p769y9.AbstractC85093a;
import p769y9.C85105m;

/* compiled from: ShapeContent.java */
/* renamed from: x9.r */
/* loaded from: classes12.dex */
public class C81845r implements InterfaceC81840m, AbstractC85093a.b {

    /* renamed from: b */
    public final String f338540b;

    /* renamed from: c */
    public final boolean f338541c;

    /* renamed from: d */
    public final LottieDrawable f338542d;

    /* renamed from: e */
    public final C85105m f338543e;

    /* renamed from: f */
    public boolean f338544f;

    /* renamed from: a */
    public final Path f338539a = new Path();

    /* renamed from: g */
    public final C81829b f338545g = new C81829b();

    public C81845r(LottieDrawable lottieDrawable, AbstractC24350b abstractC24350b, C21405q c21405q) {
        this.f338540b = c21405q.m62858b();
        this.f338541c = c21405q.m62860d();
        this.f338542d = lottieDrawable;
        C85105m c85105mMo32148i = c21405q.m62859c().mo32148i();
        this.f338543e = c85105mMo32148i;
        abstractC24350b.m71973i(c85105mMo32148i);
        c85105mMo32148i.m267545a(this);
    }

    /* renamed from: a */
    private void m259243a() {
        this.f338544f = false;
        this.f338542d.invalidateSelf();
    }

    @Override // p769y9.AbstractC85093a.b
    /* renamed from: f */
    public void mo71954f() {
        m259243a();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    @Override // p732x9.InterfaceC81830c
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo71972g(java.util.List<p732x9.InterfaceC81830c> r6, java.util.List<p732x9.InterfaceC81830c> r7) {
        /*
            r5 = this;
            r7 = 0
            r0 = 0
        L2:
            int r1 = r6.size()
            if (r0 >= r1) goto L39
            java.lang.Object r1 = r6.get(r0)
            x9.c r1 = (p732x9.InterfaceC81830c) r1
            boolean r2 = r1 instanceof p732x9.C81848u
            if (r2 == 0) goto L26
            r2 = r1
            x9.u r2 = (p732x9.C81848u) r2
            da.s$a r3 = r2.m259248j()
            da.s$a r4 = p174da.C21407s.a.SIMULTANEOUSLY
            if (r3 != r4) goto L26
            x9.b r1 = r5.f338545g
            r1.m259214a(r2)
            r2.m259244a(r5)
            goto L36
        L26:
            boolean r2 = r1 instanceof p732x9.InterfaceC81846s
            if (r2 == 0) goto L36
            if (r7 != 0) goto L31
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
        L31:
            x9.s r1 = (p732x9.InterfaceC81846s) r1
            r7.add(r1)
        L36:
            int r0 = r0 + 1
            goto L2
        L39:
            y9.m r5 = r5.f338543e
            r5.m267592q(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p732x9.C81845r.mo71972g(java.util.List, java.util.List):void");
    }

    @Override // p732x9.InterfaceC81840m
    public Path getPath() {
        if (this.f338544f) {
            return this.f338539a;
        }
        this.f338539a.reset();
        if (this.f338541c) {
            this.f338544f = true;
            return this.f338539a;
        }
        Path pathMo267552h = this.f338543e.mo267552h();
        if (pathMo267552h == null) {
            return this.f338539a;
        }
        this.f338539a.set(pathMo267552h);
        this.f338539a.setFillType(Path.FillType.EVEN_ODD);
        this.f338545g.m259215b(this.f338539a);
        this.f338544f = true;
        return this.f338539a;
    }
}
