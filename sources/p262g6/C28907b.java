package p262g6;

import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4212y;
import androidx.media3.extractor.flv.C4494a;
import androidx.media3.extractor.flv.C4495b;
import com.expedia.bookings.utils.Constants;
import java.io.IOException;
import p037b6.C6076i0;
import p037b6.InterfaceC6078j0;
import p037b6.InterfaceC6091q;
import p037b6.InterfaceC6093r;
import p037b6.InterfaceC6095s;
import p037b6.InterfaceC6098v;

/* compiled from: FlvExtractor.java */
/* renamed from: g6.b */
/* loaded from: classes12.dex */
public final class C28907b implements InterfaceC6091q {

    /* renamed from: q */
    public static final InterfaceC6098v f107245q = new InterfaceC6098v() { // from class: g6.a
        @Override // p037b6.InterfaceC6098v
        /* renamed from: d */
        public final InterfaceC6091q[] mo27002d() {
            return C28907b.m86063c();
        }
    };

    /* renamed from: f */
    public InterfaceC6095s f107251f;

    /* renamed from: h */
    public boolean f107253h;

    /* renamed from: i */
    public long f107254i;

    /* renamed from: j */
    public int f107255j;

    /* renamed from: k */
    public int f107256k;

    /* renamed from: l */
    public int f107257l;

    /* renamed from: m */
    public long f107258m;

    /* renamed from: n */
    public boolean f107259n;

    /* renamed from: o */
    public C4494a f107260o;

    /* renamed from: p */
    public C4495b f107261p;

    /* renamed from: a */
    public final C4212y f107246a = new C4212y(4);

    /* renamed from: b */
    public final C4212y f107247b = new C4212y(9);

    /* renamed from: c */
    public final C4212y f107248c = new C4212y(11);

    /* renamed from: d */
    public final C4212y f107249d = new C4212y();

    /* renamed from: e */
    public final C28908c f107250e = new C28908c();

    /* renamed from: g */
    public int f107252g = 1;

    /* renamed from: c */
    public static /* synthetic */ InterfaceC6091q[] m86063c() {
        return new InterfaceC6091q[]{new C28907b()};
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: a */
    public void mo21118a(long j14, long j15) {
        if (j14 == 0) {
            this.f107252g = 1;
            this.f107253h = false;
        } else {
            this.f107252g = 3;
        }
        this.f107255j = 0;
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: b */
    public void mo21119b(InterfaceC6095s interfaceC6095s) {
        this.f107251f = interfaceC6095s;
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: e */
    public int mo21120e(InterfaceC6093r interfaceC6093r, C6076i0 c6076i0) throws IOException {
        C4176a.m19078i(this.f107251f);
        while (true) {
            int i14 = this.f107252g;
            if (i14 != 1) {
                if (i14 == 2) {
                    m86070m(interfaceC6093r);
                } else if (i14 != 3) {
                    if (i14 != 4) {
                        throw new IllegalStateException();
                    }
                    if (m86068k(interfaceC6093r)) {
                        return 0;
                    }
                } else if (!m86069l(interfaceC6093r)) {
                    return -1;
                }
            } else if (!m86067j(interfaceC6093r)) {
                return -1;
            }
        }
    }

    /* renamed from: f */
    public final void m86064f() {
        if (this.f107259n) {
            return;
        }
        this.f107251f.mo21244a(new InterfaceC6078j0.b(-9223372036854775807L));
        this.f107259n = true;
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: g */
    public boolean mo21121g(InterfaceC6093r interfaceC6093r) throws IOException {
        interfaceC6093r.mo26883h(this.f107246a.m19408e(), 0, 3);
        this.f107246a.m19401U(0);
        if (this.f107246a.m19391K() != 4607062) {
            return false;
        }
        interfaceC6093r.mo26883h(this.f107246a.m19408e(), 0, 2);
        this.f107246a.m19401U(0);
        if ((this.f107246a.m19394N() & Constants.SWIPE_THRESHOLD_VELOCITY) != 0) {
            return false;
        }
        interfaceC6093r.mo26883h(this.f107246a.m19408e(), 0, 4);
        this.f107246a.m19401U(0);
        int iM19420q = this.f107246a.m19420q();
        interfaceC6093r.mo26885j();
        interfaceC6093r.mo26887l(iM19420q);
        interfaceC6093r.mo26883h(this.f107246a.m19408e(), 0, 4);
        this.f107246a.m19401U(0);
        return this.f107246a.m19420q() == 0;
    }

    /* renamed from: h */
    public final long m86065h() {
        if (this.f107253h) {
            return this.f107254i + this.f107258m;
        }
        if (this.f107250e.m86080d() == -9223372036854775807L) {
            return 0L;
        }
        return this.f107258m;
    }

    /* renamed from: i */
    public final C4212y m86066i(InterfaceC6093r interfaceC6093r) throws IOException {
        if (this.f107257l > this.f107249d.m19405b()) {
            C4212y c4212y = this.f107249d;
            c4212y.m19399S(new byte[Math.max(c4212y.m19405b() * 2, this.f107257l)], 0);
        } else {
            this.f107249d.m19401U(0);
        }
        this.f107249d.m19400T(this.f107257l);
        interfaceC6093r.readFully(this.f107249d.m19408e(), 0, this.f107257l);
        return this.f107249d;
    }

    /* renamed from: j */
    public final boolean m86067j(InterfaceC6093r interfaceC6093r) throws IOException {
        if (!interfaceC6093r.mo26881e(this.f107247b.m19408e(), 0, 9, true)) {
            return false;
        }
        this.f107247b.m19401U(0);
        this.f107247b.m19402V(4);
        int iM19388H = this.f107247b.m19388H();
        boolean z14 = (iM19388H & 4) != 0;
        boolean z15 = (iM19388H & 1) != 0;
        if (z14 && this.f107260o == null) {
            this.f107260o = new C4494a(this.f107251f.mo21255m(8, 1));
        }
        if (z15 && this.f107261p == null) {
            this.f107261p = new C4495b(this.f107251f.mo21255m(9, 2));
        }
        this.f107251f.mo21254k();
        this.f107255j = this.f107247b.m19420q() - 5;
        this.f107252g = 2;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008b  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m86068k(p037b6.InterfaceC6093r r10) throws java.io.IOException {
        /*
            r9 = this;
            long r0 = r9.m86065h()
            int r2 = r9.f107256k
            r3 = 8
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r6 = 1
            if (r2 != r3) goto L23
            androidx.media3.extractor.flv.a r3 = r9.f107260o
            if (r3 == 0) goto L23
            r9.m86064f()
            androidx.media3.extractor.flv.a r2 = r9.f107260o
            androidx.media3.common.util.y r10 = r9.m86066i(r10)
            boolean r10 = r2.m21590a(r10, r0)
        L21:
            r0 = r6
            goto L75
        L23:
            r3 = 9
            if (r2 != r3) goto L39
            androidx.media3.extractor.flv.b r3 = r9.f107261p
            if (r3 == 0) goto L39
            r9.m86064f()
            androidx.media3.extractor.flv.b r2 = r9.f107261p
            androidx.media3.common.util.y r10 = r9.m86066i(r10)
            boolean r10 = r2.m21590a(r10, r0)
            goto L21
        L39:
            r3 = 18
            if (r2 != r3) goto L6e
            boolean r2 = r9.f107259n
            if (r2 != 0) goto L6e
            g6.c r2 = r9.f107250e
            androidx.media3.common.util.y r10 = r9.m86066i(r10)
            boolean r10 = r2.m21590a(r10, r0)
            g6.c r0 = r9.f107250e
            long r0 = r0.m86080d()
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 == 0) goto L21
            b6.s r2 = r9.f107251f
            b6.f0 r3 = new b6.f0
            g6.c r7 = r9.f107250e
            long[] r7 = r7.m86081e()
            g6.c r8 = r9.f107250e
            long[] r8 = r8.m86082f()
            r3.<init>(r7, r8, r0)
            r2.mo21244a(r3)
            r9.f107259n = r6
            goto L21
        L6e:
            int r0 = r9.f107257l
            r10.mo26888m(r0)
            r10 = 0
            r0 = r10
        L75:
            boolean r1 = r9.f107253h
            if (r1 != 0) goto L8f
            if (r10 == 0) goto L8f
            r9.f107253h = r6
            g6.c r10 = r9.f107250e
            long r1 = r10.m86080d()
            int r10 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r10 != 0) goto L8b
            long r1 = r9.f107258m
            long r1 = -r1
            goto L8d
        L8b:
            r1 = 0
        L8d:
            r9.f107254i = r1
        L8f:
            r10 = 4
            r9.f107255j = r10
            r10 = 2
            r9.f107252g = r10
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p262g6.C28907b.m86068k(b6.r):boolean");
    }

    /* renamed from: l */
    public final boolean m86069l(InterfaceC6093r interfaceC6093r) throws IOException {
        if (!interfaceC6093r.mo26881e(this.f107248c.m19408e(), 0, 11, true)) {
            return false;
        }
        this.f107248c.m19401U(0);
        this.f107256k = this.f107248c.m19388H();
        this.f107257l = this.f107248c.m19391K();
        this.f107258m = this.f107248c.m19391K();
        this.f107258m = ((this.f107248c.m19388H() << 24) | this.f107258m) * 1000;
        this.f107248c.m19402V(3);
        this.f107252g = 4;
        return true;
    }

    /* renamed from: m */
    public final void m86070m(InterfaceC6093r interfaceC6093r) throws IOException {
        interfaceC6093r.mo26888m(this.f107255j);
        this.f107255j = 0;
        this.f107252g = 3;
    }

    @Override // p037b6.InterfaceC6091q
    public void release() {
    }
}
