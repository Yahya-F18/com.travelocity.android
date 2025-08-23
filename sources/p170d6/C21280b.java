package p170d6;

import androidx.media3.common.C4165a;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4203p;
import androidx.media3.common.util.C4212y;
import java.io.IOException;
import java.util.ArrayList;
import nm3.AbstractC55477b2;
import p037b6.C6076i0;
import p037b6.C6087o;
import p037b6.InterfaceC6078j0;
import p037b6.InterfaceC6086n0;
import p037b6.InterfaceC6091q;
import p037b6.InterfaceC6093r;
import p037b6.InterfaceC6095s;
import p200e5.C24025v;
import p664v6.C77311t;
import p664v6.InterfaceC77309r;

/* compiled from: AviExtractor.java */
/* renamed from: d6.b */
/* loaded from: classes12.dex */
public final class C21280b implements InterfaceC6091q {

    /* renamed from: a */
    public final C4212y f73341a;

    /* renamed from: b */
    public final c f73342b;

    /* renamed from: c */
    public final boolean f73343c;

    /* renamed from: d */
    public final InterfaceC77309r.a f73344d;

    /* renamed from: e */
    public int f73345e;

    /* renamed from: f */
    public InterfaceC6095s f73346f;

    /* renamed from: g */
    public C21281c f73347g;

    /* renamed from: h */
    public long f73348h;

    /* renamed from: i */
    public C21283e[] f73349i;

    /* renamed from: j */
    public long f73350j;

    /* renamed from: k */
    public C21283e f73351k;

    /* renamed from: l */
    public int f73352l;

    /* renamed from: m */
    public long f73353m;

    /* renamed from: n */
    public long f73354n;

    /* renamed from: o */
    public int f73355o;

    /* renamed from: p */
    public boolean f73356p;

    /* compiled from: AviExtractor.java */
    /* renamed from: d6.b$b */
    public class b implements InterfaceC6078j0 {

        /* renamed from: a */
        public final long f73357a;

        public b(long j14) {
            this.f73357a = j14;
        }

        @Override // p037b6.InterfaceC6078j0
        /* renamed from: c */
        public InterfaceC6078j0.a mo26900c(long j14) {
            InterfaceC6078j0.a aVarM62505i = C21280b.this.f73349i[0].m62505i(j14);
            for (int i14 = 1; i14 < C21280b.this.f73349i.length; i14++) {
                InterfaceC6078j0.a aVarM62505i2 = C21280b.this.f73349i[i14].m62505i(j14);
                if (aVarM62505i2.f31822a.f31828b < aVarM62505i.f31822a.f31828b) {
                    aVarM62505i = aVarM62505i2;
                }
            }
            return aVarM62505i;
        }

        @Override // p037b6.InterfaceC6078j0
        /* renamed from: f */
        public boolean mo26901f() {
            return true;
        }

        @Override // p037b6.InterfaceC6078j0
        /* renamed from: j */
        public long mo21257j() {
            return this.f73357a;
        }
    }

    /* compiled from: AviExtractor.java */
    /* renamed from: d6.b$c */
    public static class c {

        /* renamed from: a */
        public int f73359a;

        /* renamed from: b */
        public int f73360b;

        /* renamed from: c */
        public int f73361c;

        public c() {
        }

        /* renamed from: a */
        public void m62490a(C4212y c4212y) {
            this.f73359a = c4212y.m19424u();
            this.f73360b = c4212y.m19424u();
            this.f73361c = 0;
        }

        /* renamed from: b */
        public void m62491b(C4212y c4212y) throws ParserException {
            m62490a(c4212y);
            if (this.f73359a == 1414744396) {
                this.f73361c = c4212y.m19424u();
                return;
            }
            throw ParserException.m18851a("LIST expected, found: " + this.f73359a, null);
        }
    }

    public C21280b(int i14, InterfaceC77309r.a aVar) {
        this.f73344d = aVar;
        this.f73343c = (i14 & 1) == 0;
        this.f73341a = new C4212y(12);
        this.f73342b = new c();
        this.f73346f = new C6087o();
        this.f73349i = new C21283e[0];
        this.f73353m = -1L;
        this.f73354n = -1L;
        this.f73352l = -1;
        this.f73348h = -9223372036854775807L;
    }

    /* renamed from: f */
    public static void m62482f(InterfaceC6093r interfaceC6093r) throws IOException {
        if ((interfaceC6093r.getPosition() & 1) == 1) {
            interfaceC6093r.mo26888m(1);
        }
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: a */
    public void mo21118a(long j14, long j15) {
        this.f73350j = -1L;
        this.f73351k = null;
        for (C21283e c21283e : this.f73349i) {
            c21283e.m62511o(j14);
        }
        if (j14 != 0) {
            this.f73345e = 6;
        } else if (this.f73349i.length == 0) {
            this.f73345e = 0;
        } else {
            this.f73345e = 3;
        }
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: b */
    public void mo21119b(InterfaceC6095s interfaceC6095s) {
        this.f73345e = 0;
        if (this.f73343c) {
            interfaceC6095s = new C77311t(interfaceC6095s, this.f73344d);
        }
        this.f73346f = interfaceC6095s;
        this.f73350j = -1L;
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: e */
    public int mo21120e(InterfaceC6093r interfaceC6093r, C6076i0 c6076i0) throws IOException {
        if (m62489n(interfaceC6093r, c6076i0)) {
            return 1;
        }
        switch (this.f73345e) {
            case 0:
                if (!mo21121g(interfaceC6093r)) {
                    throw ParserException.m18851a("AVI Header List not found", null);
                }
                interfaceC6093r.mo26888m(12);
                this.f73345e = 1;
                return 0;
            case 1:
                interfaceC6093r.readFully(this.f73341a.m19408e(), 0, 12);
                this.f73341a.m19401U(0);
                this.f73342b.m62491b(this.f73341a);
                c cVar = this.f73342b;
                if (cVar.f73361c == 1819436136) {
                    this.f73352l = cVar.f73360b;
                    this.f73345e = 2;
                    return 0;
                }
                throw ParserException.m18851a("hdrl expected, found: " + this.f73342b.f73361c, null);
            case 2:
                int i14 = this.f73352l - 4;
                C4212y c4212y = new C4212y(i14);
                interfaceC6093r.readFully(c4212y.m19408e(), 0, i14);
                m62484i(c4212y);
                this.f73345e = 3;
                return 0;
            case 3:
                if (this.f73353m != -1) {
                    long position = interfaceC6093r.getPosition();
                    long j14 = this.f73353m;
                    if (position != j14) {
                        this.f73350j = j14;
                        return 0;
                    }
                }
                interfaceC6093r.mo26883h(this.f73341a.m19408e(), 0, 12);
                interfaceC6093r.mo26885j();
                this.f73341a.m19401U(0);
                this.f73342b.m62490a(this.f73341a);
                int iM19424u = this.f73341a.m19424u();
                int i15 = this.f73342b.f73359a;
                if (i15 == 1179011410) {
                    interfaceC6093r.mo26888m(12);
                    return 0;
                }
                if (i15 != 1414744396 || iM19424u != 1769369453) {
                    this.f73350j = interfaceC6093r.getPosition() + this.f73342b.f73360b + 8;
                    return 0;
                }
                long position2 = interfaceC6093r.getPosition();
                this.f73353m = position2;
                this.f73354n = position2 + this.f73342b.f73360b + 8;
                if (!this.f73356p) {
                    if (((C21281c) C4176a.m19074e(this.f73347g)).m62493a()) {
                        this.f73345e = 4;
                        this.f73350j = this.f73354n;
                        return 0;
                    }
                    this.f73346f.mo21244a(new InterfaceC6078j0.b(this.f73348h));
                    this.f73356p = true;
                }
                this.f73350j = interfaceC6093r.getPosition() + 12;
                this.f73345e = 6;
                return 0;
            case 4:
                interfaceC6093r.readFully(this.f73341a.m19408e(), 0, 8);
                this.f73341a.m19401U(0);
                int iM19424u2 = this.f73341a.m19424u();
                int iM19424u3 = this.f73341a.m19424u();
                if (iM19424u2 == 829973609) {
                    this.f73345e = 5;
                    this.f73355o = iM19424u3;
                } else {
                    this.f73350j = interfaceC6093r.getPosition() + iM19424u3;
                }
                return 0;
            case 5:
                C4212y c4212y2 = new C4212y(this.f73355o);
                interfaceC6093r.readFully(c4212y2.m19408e(), 0, this.f73355o);
                m62485j(c4212y2);
                this.f73345e = 6;
                this.f73350j = this.f73353m;
                return 0;
            case 6:
                return m62488m(interfaceC6093r);
            default:
                throw new AssertionError();
        }
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: g */
    public boolean mo21121g(InterfaceC6093r interfaceC6093r) throws IOException {
        interfaceC6093r.mo26883h(this.f73341a.m19408e(), 0, 12);
        this.f73341a.m19401U(0);
        if (this.f73341a.m19424u() != 1179011410) {
            return false;
        }
        this.f73341a.m19402V(4);
        return this.f73341a.m19424u() == 541677121;
    }

    /* renamed from: h */
    public final C21283e m62483h(int i14) {
        for (C21283e c21283e : this.f73349i) {
            if (c21283e.m62506j(i14)) {
                return c21283e;
            }
        }
        return null;
    }

    /* renamed from: i */
    public final void m62484i(C4212y c4212y) throws IOException {
        C21284f c21284fM62513c = C21284f.m62513c(1819436136, c4212y);
        if (c21284fM62513c.getType() != 1819436136) {
            throw ParserException.m18851a("Unexpected header list type " + c21284fM62513c.getType(), null);
        }
        C21281c c21281c = (C21281c) c21284fM62513c.m62514b(C21281c.class);
        if (c21281c == null) {
            throw ParserException.m18851a("AviHeader not found", null);
        }
        this.f73347g = c21281c;
        this.f73348h = c21281c.f73364c * c21281c.f73362a;
        ArrayList arrayList = new ArrayList();
        AbstractC55477b2<InterfaceC21279a> it = c21284fM62513c.f73384a.iterator();
        int i14 = 0;
        while (it.hasNext()) {
            InterfaceC21279a next = it.next();
            if (next.getType() == 1819440243) {
                int i15 = i14 + 1;
                C21283e c21283eM62487l = m62487l((C21284f) next, i14);
                if (c21283eM62487l != null) {
                    arrayList.add(c21283eM62487l);
                }
                i14 = i15;
            }
        }
        this.f73349i = (C21283e[]) arrayList.toArray(new C21283e[0]);
        this.f73346f.mo21254k();
    }

    /* renamed from: j */
    public final void m62485j(C4212y c4212y) {
        long jM62486k = m62486k(c4212y);
        while (c4212y.m19404a() >= 16) {
            int iM19424u = c4212y.m19424u();
            int iM19424u2 = c4212y.m19424u();
            long jM19424u = c4212y.m19424u() + jM62486k;
            c4212y.m19424u();
            C21283e c21283eM62483h = m62483h(iM19424u);
            if (c21283eM62483h != null) {
                if ((iM19424u2 & 16) == 16) {
                    c21283eM62483h.m62499b(jM19424u);
                }
                c21283eM62483h.m62507k();
            }
        }
        for (C21283e c21283e : this.f73349i) {
            c21283e.m62500c();
        }
        this.f73356p = true;
        this.f73346f.mo21244a(new b(this.f73348h));
    }

    /* renamed from: k */
    public final long m62486k(C4212y c4212y) {
        if (c4212y.m19404a() < 16) {
            return 0L;
        }
        int iM19409f = c4212y.m19409f();
        c4212y.m19402V(8);
        long jM19424u = c4212y.m19424u();
        long j14 = this.f73353m;
        long j15 = jM19424u <= j14 ? j14 + 8 : 0L;
        c4212y.m19401U(iM19409f);
        return j15;
    }

    /* renamed from: l */
    public final C21283e m62487l(C21284f c21284f, int i14) {
        C21282d c21282d = (C21282d) c21284f.m62514b(C21282d.class);
        C21285g c21285g = (C21285g) c21284f.m62514b(C21285g.class);
        if (c21282d == null) {
            C4203p.m19342h("AviExtractor", "Missing Stream Header");
            return null;
        }
        if (c21285g == null) {
            C4203p.m19342h("AviExtractor", "Missing Stream Format");
            return null;
        }
        long jM62495a = c21282d.m62495a();
        C4165a c4165a = c21285g.f73386a;
        C4165a.b bVarM18866a = c4165a.m18866a();
        bVarM18866a.m18918V(i14);
        int i15 = c21282d.f73371f;
        if (i15 != 0) {
            bVarM18866a.m18923a0(i15);
        }
        C21286h c21286h = (C21286h) c21284f.m62514b(C21286h.class);
        if (c21286h != null) {
            bVarM18866a.m18921Y(c21286h.f73387a);
        }
        int iM70759k = C24025v.m70759k(c4165a.f22776l);
        if (iM70759k != 1 && iM70759k != 2) {
            return null;
        }
        InterfaceC6086n0 interfaceC6086n0Mo21255m = this.f73346f.mo21255m(i14, iM70759k);
        interfaceC6086n0Mo21255m.mo21330f(bVarM18866a.m18904H());
        C21283e c21283e = new C21283e(i14, iM70759k, jM62495a, c21282d.f73370e, interfaceC6086n0Mo21255m);
        this.f73348h = jM62495a;
        return c21283e;
    }

    /* renamed from: m */
    public final int m62488m(InterfaceC6093r interfaceC6093r) throws IOException {
        if (interfaceC6093r.getPosition() >= this.f73354n) {
            return -1;
        }
        C21283e c21283e = this.f73351k;
        if (c21283e == null) {
            m62482f(interfaceC6093r);
            interfaceC6093r.mo26883h(this.f73341a.m19408e(), 0, 12);
            this.f73341a.m19401U(0);
            int iM19424u = this.f73341a.m19424u();
            if (iM19424u == 1414744396) {
                this.f73341a.m19401U(8);
                interfaceC6093r.mo26888m(this.f73341a.m19424u() != 1769369453 ? 8 : 12);
                interfaceC6093r.mo26885j();
                return 0;
            }
            int iM19424u2 = this.f73341a.m19424u();
            if (iM19424u == 1263424842) {
                this.f73350j = interfaceC6093r.getPosition() + iM19424u2 + 8;
                return 0;
            }
            interfaceC6093r.mo26888m(8);
            interfaceC6093r.mo26885j();
            C21283e c21283eM62483h = m62483h(iM19424u);
            if (c21283eM62483h == null) {
                this.f73350j = interfaceC6093r.getPosition() + iM19424u2;
                return 0;
            }
            c21283eM62483h.m62510n(iM19424u2);
            this.f73351k = c21283eM62483h;
        } else if (c21283e.m62509m(interfaceC6093r)) {
            this.f73351k = null;
        }
        return 0;
    }

    /* renamed from: n */
    public final boolean m62489n(InterfaceC6093r interfaceC6093r, C6076i0 c6076i0) throws IOException {
        boolean z14;
        if (this.f73350j != -1) {
            long position = interfaceC6093r.getPosition();
            long j14 = this.f73350j;
            if (j14 < position || j14 > 262144 + position) {
                c6076i0.f31821a = j14;
                z14 = true;
            } else {
                interfaceC6093r.mo26888m((int) (j14 - position));
                z14 = false;
            }
        } else {
            z14 = false;
        }
        this.f73350j = -1L;
        return z14;
    }

    @Override // p037b6.InterfaceC6091q
    public void release() {
    }
}
