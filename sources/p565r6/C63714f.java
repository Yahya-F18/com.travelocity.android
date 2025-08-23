package p565r6;

import androidx.media3.common.C4165a;
import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4212y;
import androidx.media3.extractor.metadata.id3.MlltFrame;
import androidx.media3.extractor.metadata.id3.TextInformationFrame;
import java.io.EOFException;
import java.io.IOException;
import p037b6.C6064c0;
import p037b6.C6068e0;
import p037b6.C6072g0;
import p037b6.C6076i0;
import p037b6.C6089p;
import p037b6.InterfaceC6086n0;
import p037b6.InterfaceC6091q;
import p037b6.InterfaceC6093r;
import p037b6.InterfaceC6095s;
import p037b6.InterfaceC6098v;
import p441n6.C53725b;
import p565r6.InterfaceC63715g;

/* compiled from: Mp3Extractor.java */
/* renamed from: r6.f */
/* loaded from: classes12.dex */
public final class C63714f implements InterfaceC6091q {

    /* renamed from: u */
    public static final InterfaceC6098v f254155u = new InterfaceC6098v() { // from class: r6.d
        @Override // p037b6.InterfaceC6098v
        /* renamed from: d */
        public final InterfaceC6091q[] mo27002d() {
            return C63714f.m198297c();
        }
    };

    /* renamed from: v */
    public static final C53725b.a f254156v = new C53725b.a() { // from class: r6.e
        @Override // p441n6.C53725b.a
        /* renamed from: a */
        public final boolean mo168382a(int i14, int i15, int i16, int i17, int i18) {
            return C63714f.m198298f(i14, i15, i16, i17, i18);
        }
    };

    /* renamed from: a */
    public final int f254157a;

    /* renamed from: b */
    public final long f254158b;

    /* renamed from: c */
    public final C4212y f254159c;

    /* renamed from: d */
    public final C6072g0.a f254160d;

    /* renamed from: e */
    public final C6064c0 f254161e;

    /* renamed from: f */
    public final C6068e0 f254162f;

    /* renamed from: g */
    public final InterfaceC6086n0 f254163g;

    /* renamed from: h */
    public InterfaceC6095s f254164h;

    /* renamed from: i */
    public InterfaceC6086n0 f254165i;

    /* renamed from: j */
    public InterfaceC6086n0 f254166j;

    /* renamed from: k */
    public int f254167k;

    /* renamed from: l */
    public Metadata f254168l;

    /* renamed from: m */
    public long f254169m;

    /* renamed from: n */
    public long f254170n;

    /* renamed from: o */
    public long f254171o;

    /* renamed from: p */
    public int f254172p;

    /* renamed from: q */
    public InterfaceC63715g f254173q;

    /* renamed from: r */
    public boolean f254174r;

    /* renamed from: s */
    public boolean f254175s;

    /* renamed from: t */
    public long f254176t;

    public C63714f() {
        this(0);
    }

    /* renamed from: c */
    public static /* synthetic */ InterfaceC6091q[] m198297c() {
        return new InterfaceC6091q[]{new C63714f()};
    }

    /* renamed from: f */
    public static /* synthetic */ boolean m198298f(int i14, int i15, int i16, int i17, int i18) {
        if (i15 == 67 && i16 == 79 && i17 == 77 && (i18 == 77 || i14 == 2)) {
            return true;
        }
        if (i15 == 77 && i16 == 76 && i17 == 76) {
            return i18 == 84 || i14 == 2;
        }
        return false;
    }

    /* renamed from: h */
    private void m198299h() {
        C4176a.m19078i(this.f254165i);
        C4197k0.m19260i(this.f254164h);
    }

    /* renamed from: n */
    public static long m198300n(Metadata metadata) {
        if (metadata == null) {
            return -9223372036854775807L;
        }
        int iM18845e = metadata.m18845e();
        for (int i14 = 0; i14 < iM18845e; i14++) {
            Metadata.Entry entryM18844d = metadata.m18844d(i14);
            if (entryM18844d instanceof TextInformationFrame) {
                TextInformationFrame textInformationFrame = (TextInformationFrame) entryM18844d;
                if (textInformationFrame.f25099d.equals("TLEN")) {
                    return C4197k0.m19219R0(Long.parseLong(textInformationFrame.f25112g.get(0)));
                }
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: o */
    public static int m198301o(C4212y c4212y, int i14) {
        if (c4212y.m19410g() >= i14 + 4) {
            c4212y.m19401U(i14);
            int iM19420q = c4212y.m19420q();
            if (iM19420q == 1483304551 || iM19420q == 1231971951) {
                return iM19420q;
            }
        }
        if (c4212y.m19410g() < 40) {
            return 0;
        }
        c4212y.m19401U(36);
        return c4212y.m19420q() == 1447187017 ? 1447187017 : 0;
    }

    /* renamed from: p */
    public static boolean m198302p(int i14, long j14) {
        return ((long) (i14 & (-128000))) == (j14 & (-128000));
    }

    /* renamed from: q */
    public static C63711c m198303q(Metadata metadata, long j14) {
        if (metadata == null) {
            return null;
        }
        int iM18845e = metadata.m18845e();
        for (int i14 = 0; i14 < iM18845e; i14++) {
            Metadata.Entry entryM18844d = metadata.m18844d(i14);
            if (entryM18844d instanceof MlltFrame) {
                return C63711c.m198295a(j14, (MlltFrame) entryM18844d, m198300n(metadata));
            }
        }
        return null;
    }

    /* renamed from: u */
    private int m198304u(InterfaceC6093r interfaceC6093r) throws IOException {
        if (this.f254172p == 0) {
            interfaceC6093r.mo26885j();
            if (m198311s(interfaceC6093r)) {
                return -1;
            }
            this.f254159c.m19401U(0);
            int iM19420q = this.f254159c.m19420q();
            if (!m198302p(iM19420q, this.f254167k) || C6072g0.m26968j(iM19420q) == -1) {
                interfaceC6093r.mo26888m(1);
                this.f254167k = 0;
                return 0;
            }
            this.f254160d.m26972a(iM19420q);
            if (this.f254169m == -9223372036854775807L) {
                this.f254169m = this.f254173q.mo198291i(interfaceC6093r.getPosition());
                if (this.f254158b != -9223372036854775807L) {
                    this.f254169m += this.f254158b - this.f254173q.mo198291i(0L);
                }
            }
            this.f254172p = this.f254160d.f31802c;
            InterfaceC63715g interfaceC63715g = this.f254173q;
            if (interfaceC63715g instanceof C63710b) {
                C63710b c63710b = (C63710b) interfaceC63715g;
                c63710b.m198293b(m198306j(this.f254170n + r0.f31806g), interfaceC6093r.getPosition() + this.f254160d.f31802c);
                if (this.f254175s && c63710b.m198292a(this.f254176t)) {
                    this.f254175s = false;
                    this.f254166j = this.f254165i;
                }
            }
        }
        int iM27026d = this.f254166j.m27026d(interfaceC6093r, this.f254172p, true);
        if (iM27026d == -1) {
            return -1;
        }
        int i14 = this.f254172p - iM27026d;
        this.f254172p = i14;
        if (i14 > 0) {
            return 0;
        }
        this.f254166j.mo21329e(m198306j(this.f254170n), 1, this.f254160d.f31802c, 0, null);
        this.f254170n += this.f254160d.f31806g;
        this.f254172p = 0;
        return 0;
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: a */
    public void mo21118a(long j14, long j15) {
        this.f254167k = 0;
        this.f254169m = -9223372036854775807L;
        this.f254170n = 0L;
        this.f254172p = 0;
        this.f254176t = j15;
        InterfaceC63715g interfaceC63715g = this.f254173q;
        if (!(interfaceC63715g instanceof C63710b) || ((C63710b) interfaceC63715g).m198292a(j15)) {
            return;
        }
        this.f254175s = true;
        this.f254166j = this.f254163g;
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: b */
    public void mo21119b(InterfaceC6095s interfaceC6095s) {
        this.f254164h = interfaceC6095s;
        InterfaceC6086n0 interfaceC6086n0Mo21255m = interfaceC6095s.mo21255m(0, 1);
        this.f254165i = interfaceC6086n0Mo21255m;
        this.f254166j = interfaceC6086n0Mo21255m;
        this.f254164h.mo21254k();
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: e */
    public int mo21120e(InterfaceC6093r interfaceC6093r, C6076i0 c6076i0) throws Throwable {
        m198299h();
        int iM198312t = m198312t(interfaceC6093r);
        if (iM198312t == -1 && (this.f254173q instanceof C63710b)) {
            long jM198306j = m198306j(this.f254170n);
            if (this.f254173q.mo21257j() != jM198306j) {
                ((C63710b) this.f254173q).m198294d(jM198306j);
                this.f254164h.mo21244a(this.f254173q);
            }
        }
        return iM198312t;
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: g */
    public boolean mo21121g(InterfaceC6093r interfaceC6093r) throws IOException {
        return m198313v(interfaceC6093r, true);
    }

    /* renamed from: i */
    public final InterfaceC63715g m198305i(InterfaceC6093r interfaceC6093r) throws IOException {
        long jM198300n;
        long jMo198290h;
        InterfaceC63715g interfaceC63715gM198310r = m198310r(interfaceC6093r);
        C63711c c63711cM198303q = m198303q(this.f254168l, interfaceC6093r.getPosition());
        if (this.f254174r) {
            return new InterfaceC63715g.a();
        }
        if ((this.f254157a & 4) != 0) {
            if (c63711cM198303q != null) {
                jM198300n = c63711cM198303q.mo21257j();
                jMo198290h = c63711cM198303q.mo198290h();
            } else if (interfaceC63715gM198310r != null) {
                jM198300n = interfaceC63715gM198310r.mo21257j();
                jMo198290h = interfaceC63715gM198310r.mo198290h();
            } else {
                jM198300n = m198300n(this.f254168l);
                jMo198290h = -1;
            }
            interfaceC63715gM198310r = new C63710b(jM198300n, interfaceC6093r.getPosition(), jMo198290h);
        } else if (c63711cM198303q != null) {
            interfaceC63715gM198310r = c63711cM198303q;
        } else if (interfaceC63715gM198310r == null) {
            interfaceC63715gM198310r = null;
        }
        if (interfaceC63715gM198310r == null || !(interfaceC63715gM198310r.mo26901f() || (this.f254157a & 1) == 0)) {
            return m198309m(interfaceC6093r, (this.f254157a & 2) != 0);
        }
        return interfaceC63715gM198310r;
    }

    /* renamed from: j */
    public final long m198306j(long j14) {
        return this.f254169m + ((j14 * 1000000) / this.f254160d.f31803d);
    }

    /* renamed from: k */
    public void m198307k() {
        this.f254174r = true;
    }

    /* renamed from: l */
    public final InterfaceC63715g m198308l(InterfaceC6093r interfaceC6093r, long j14, boolean z14) throws IOException {
        interfaceC6093r.mo26883h(this.f254159c.m19408e(), 0, 4);
        this.f254159c.m19401U(0);
        this.f254160d.m26972a(this.f254159c.m19420q());
        if (interfaceC6093r.getLength() != -1) {
            j14 = interfaceC6093r.getLength();
        }
        return new C63709a(j14, interfaceC6093r.getPosition(), this.f254160d, z14);
    }

    /* renamed from: m */
    public final InterfaceC63715g m198309m(InterfaceC6093r interfaceC6093r, boolean z14) throws IOException {
        return m198308l(interfaceC6093r, -1L, z14);
    }

    /* renamed from: r */
    public final InterfaceC63715g m198310r(InterfaceC6093r interfaceC6093r) throws IOException {
        int i14;
        int i15;
        C4212y c4212y = new C4212y(this.f254160d.f31802c);
        interfaceC6093r.mo26883h(c4212y.m19408e(), 0, this.f254160d.f31802c);
        C6072g0.a aVar = this.f254160d;
        int i16 = 21;
        if ((aVar.f31800a & 1) != 0) {
            if (aVar.f31804e != 1) {
                i16 = 36;
            }
        } else if (aVar.f31804e == 1) {
            i16 = 13;
        }
        int iM198301o = m198301o(c4212y, i16);
        if (iM198301o != 1231971951) {
            if (iM198301o == 1447187017) {
                C63716h c63716hM198314a = C63716h.m198314a(interfaceC6093r.getLength(), interfaceC6093r.getPosition(), this.f254160d, c4212y);
                interfaceC6093r.mo26888m(this.f254160d.f31802c);
                return c63716hM198314a;
            }
            if (iM198301o != 1483304551) {
                interfaceC6093r.mo26885j();
                return null;
            }
        }
        C63717i c63717iM198315a = C63717i.m198315a(this.f254160d, c4212y);
        if (!this.f254161e.m26908a() && (i14 = c63717iM198315a.f254184d) != -1 && (i15 = c63717iM198315a.f254185e) != -1) {
            C6064c0 c6064c0 = this.f254161e;
            c6064c0.f31735a = i14;
            c6064c0.f31736b = i15;
        }
        long position = interfaceC6093r.getPosition();
        interfaceC6093r.mo26888m(this.f254160d.f31802c);
        if (iM198301o == 1483304551) {
            return C63718j.m198316a(interfaceC6093r.getLength(), c63717iM198315a, position);
        }
        long j14 = c63717iM198315a.f254183c;
        return m198308l(interfaceC6093r, j14 != -1 ? position + j14 : -1L, false);
    }

    /* renamed from: s */
    public final boolean m198311s(InterfaceC6093r interfaceC6093r) throws IOException {
        InterfaceC63715g interfaceC63715g = this.f254173q;
        if (interfaceC63715g != null) {
            long jMo198290h = interfaceC63715g.mo198290h();
            if (jMo198290h != -1 && interfaceC6093r.mo26886k() > jMo198290h - 4) {
                return true;
            }
        }
        try {
            return !interfaceC6093r.mo26884i(this.f254159c.m19408e(), 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    /* renamed from: t */
    public final int m198312t(InterfaceC6093r interfaceC6093r) throws Throwable {
        if (this.f254167k == 0) {
            try {
                m198313v(interfaceC6093r, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.f254173q == null) {
            InterfaceC63715g interfaceC63715gM198305i = m198305i(interfaceC6093r);
            this.f254173q = interfaceC63715gM198305i;
            this.f254164h.mo21244a(interfaceC63715gM198305i);
            this.f254166j.mo21330f(new C4165a.b().m18931i0(this.f254160d.f31801b).m18923a0(4096).m18907K(this.f254160d.f31804e).m18932j0(this.f254160d.f31803d).m18914R(this.f254161e.f31735a).m18915S(this.f254161e.f31736b).m18924b0((this.f254157a & 8) != 0 ? null : this.f254168l).m18904H());
            this.f254171o = interfaceC6093r.getPosition();
        } else if (this.f254171o != 0) {
            long position = interfaceC6093r.getPosition();
            long j14 = this.f254171o;
            if (position < j14) {
                interfaceC6093r.mo26888m((int) (j14 - position));
            }
        }
        return m198304u(interfaceC6093r);
    }

    /* renamed from: v */
    public final boolean m198313v(InterfaceC6093r interfaceC6093r, boolean z14) throws Throwable {
        int iMo26886k;
        int i14;
        int iM26968j;
        int i15 = z14 ? 32768 : 131072;
        interfaceC6093r.mo26885j();
        if (interfaceC6093r.getPosition() == 0) {
            Metadata metadataM26954a = this.f254162f.m26954a(interfaceC6093r, (this.f254157a & 8) == 0 ? null : f254156v);
            this.f254168l = metadataM26954a;
            if (metadataM26954a != null) {
                this.f254161e.m26910c(metadataM26954a);
            }
            iMo26886k = (int) interfaceC6093r.mo26886k();
            if (!z14) {
                interfaceC6093r.mo26888m(iMo26886k);
            }
            i14 = 0;
        } else {
            iMo26886k = 0;
            i14 = 0;
        }
        int i16 = i14;
        int i17 = i16;
        while (true) {
            if (!m198311s(interfaceC6093r)) {
                this.f254159c.m19401U(0);
                int iM19420q = this.f254159c.m19420q();
                if ((i14 == 0 || m198302p(iM19420q, i14)) && (iM26968j = C6072g0.m26968j(iM19420q)) != -1) {
                    i16++;
                    if (i16 != 1) {
                        if (i16 == 4) {
                            break;
                        }
                    } else {
                        this.f254160d.m26972a(iM19420q);
                        i14 = iM19420q;
                    }
                    interfaceC6093r.mo26887l(iM26968j - 4);
                } else {
                    int i18 = i17 + 1;
                    if (i17 == i15) {
                        if (z14) {
                            return false;
                        }
                        throw ParserException.m18851a("Searched too many bytes.", null);
                    }
                    if (z14) {
                        interfaceC6093r.mo26885j();
                        interfaceC6093r.mo26887l(iMo26886k + i18);
                    } else {
                        interfaceC6093r.mo26888m(1);
                    }
                    i16 = 0;
                    i17 = i18;
                    i14 = 0;
                }
            } else if (i16 <= 0) {
                throw new EOFException();
            }
        }
        if (z14) {
            interfaceC6093r.mo26888m(iMo26886k + i17);
        } else {
            interfaceC6093r.mo26885j();
        }
        this.f254167k = i14;
        return true;
    }

    public C63714f(int i14) {
        this(i14, -9223372036854775807L);
    }

    public C63714f(int i14, long j14) {
        this.f254157a = (i14 & 2) != 0 ? i14 | 1 : i14;
        this.f254158b = j14;
        this.f254159c = new C4212y(10);
        this.f254160d = new C6072g0.a();
        this.f254161e = new C6064c0();
        this.f254169m = -9223372036854775807L;
        this.f254162f = new C6068e0();
        C6089p c6089p = new C6089p();
        this.f254163g = c6089p;
        this.f254166j = c6089p;
    }

    @Override // p037b6.InterfaceC6091q
    public void release() {
    }
}
