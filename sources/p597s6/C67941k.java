package p597s6;

import androidx.media3.common.C4165a;
import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4212y;
import androidx.media3.extractor.metadata.mp4.MotionPhotoMetadata;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import p037b6.C6063c;
import p037b6.C6076i0;
import p037b6.C6080k0;
import p037b6.C6088o0;
import p037b6.InterfaceC6078j0;
import p037b6.InterfaceC6086n0;
import p037b6.InterfaceC6091q;
import p037b6.InterfaceC6093r;
import p037b6.InterfaceC6095s;
import p037b6.InterfaceC6098v;
import p279h5.C31361a;
import p597s6.AbstractC67931a;
import p664v6.C77311t;
import p664v6.InterfaceC77309r;

/* compiled from: Mp4Extractor.java */
/* renamed from: s6.k */
/* loaded from: classes12.dex */
public final class C67941k implements InterfaceC6091q, InterfaceC6078j0 {

    /* renamed from: A */
    @Deprecated
    public static final InterfaceC6098v f271660A = new InterfaceC6098v() { // from class: s6.j
        @Override // p037b6.InterfaceC6098v
        /* renamed from: d */
        public final InterfaceC6091q[] mo27002d() {
            return C67941k.m213325l();
        }
    };

    /* renamed from: a */
    public final InterfaceC77309r.a f271661a;

    /* renamed from: b */
    public final int f271662b;

    /* renamed from: c */
    public final C4212y f271663c;

    /* renamed from: d */
    public final C4212y f271664d;

    /* renamed from: e */
    public final C4212y f271665e;

    /* renamed from: f */
    public final C4212y f271666f;

    /* renamed from: g */
    public final ArrayDeque<AbstractC67931a.a> f271667g;

    /* renamed from: h */
    public final C67943m f271668h;

    /* renamed from: i */
    public final List<Metadata.Entry> f271669i;

    /* renamed from: j */
    public int f271670j;

    /* renamed from: k */
    public int f271671k;

    /* renamed from: l */
    public long f271672l;

    /* renamed from: m */
    public int f271673m;

    /* renamed from: n */
    public C4212y f271674n;

    /* renamed from: o */
    public int f271675o;

    /* renamed from: p */
    public int f271676p;

    /* renamed from: q */
    public int f271677q;

    /* renamed from: r */
    public int f271678r;

    /* renamed from: s */
    public boolean f271679s;

    /* renamed from: t */
    public InterfaceC6095s f271680t;

    /* renamed from: u */
    public a[] f271681u;

    /* renamed from: v */
    public long[][] f271682v;

    /* renamed from: w */
    public int f271683w;

    /* renamed from: x */
    public long f271684x;

    /* renamed from: y */
    public int f271685y;

    /* renamed from: z */
    public MotionPhotoMetadata f271686z;

    /* compiled from: Mp4Extractor.java */
    /* renamed from: s6.k$a */
    public static final class a {

        /* renamed from: a */
        public final C67946p f271687a;

        /* renamed from: b */
        public final C67949s f271688b;

        /* renamed from: c */
        public final InterfaceC6086n0 f271689c;

        /* renamed from: d */
        public final C6088o0 f271690d;

        /* renamed from: e */
        public int f271691e;

        public a(C67946p c67946p, C67949s c67949s, InterfaceC6086n0 interfaceC6086n0) {
            this.f271687a = c67946p;
            this.f271688b = c67949s;
            this.f271689c = interfaceC6086n0;
            this.f271690d = "audio/true-hd".equals(c67946p.f271710f.f22776l) ? new C6088o0() : null;
        }
    }

    @Deprecated
    public C67941k() {
        this(InterfaceC77309r.a.f314111a, 16);
    }

    /* renamed from: D */
    public static boolean m213322D(int i14) {
        return i14 == 1836019574 || i14 == 1953653099 || i14 == 1835297121 || i14 == 1835626086 || i14 == 1937007212 || i14 == 1701082227 || i14 == 1835365473;
    }

    /* renamed from: E */
    public static boolean m213323E(int i14) {
        return i14 == 1835296868 || i14 == 1836476516 || i14 == 1751411826 || i14 == 1937011556 || i14 == 1937011827 || i14 == 1937011571 || i14 == 1668576371 || i14 == 1701606260 || i14 == 1937011555 || i14 == 1937011578 || i14 == 1937013298 || i14 == 1937007471 || i14 == 1668232756 || i14 == 1953196132 || i14 == 1718909296 || i14 == 1969517665 || i14 == 1801812339 || i14 == 1768715124;
    }

    /* renamed from: l */
    public static /* synthetic */ InterfaceC6091q[] m213325l() {
        return new InterfaceC6091q[]{new C67941k(InterfaceC77309r.a.f314111a, 16)};
    }

    /* renamed from: m */
    public static int m213326m(int i14) {
        if (i14 != 1751476579) {
            return i14 != 1903435808 ? 0 : 1;
        }
        return 2;
    }

    /* renamed from: n */
    public static long[][] m213327n(a[] aVarArr) {
        long[][] jArr = new long[aVarArr.length][];
        int[] iArr = new int[aVarArr.length];
        long[] jArr2 = new long[aVarArr.length];
        boolean[] zArr = new boolean[aVarArr.length];
        for (int i14 = 0; i14 < aVarArr.length; i14++) {
            jArr[i14] = new long[aVarArr[i14].f271688b.f271740b];
            jArr2[i14] = aVarArr[i14].f271688b.f271744f[0];
        }
        long j14 = 0;
        int i15 = 0;
        while (i15 < aVarArr.length) {
            long j15 = Long.MAX_VALUE;
            int i16 = -1;
            for (int i17 = 0; i17 < aVarArr.length; i17++) {
                if (!zArr[i17]) {
                    long j16 = jArr2[i17];
                    if (j16 <= j15) {
                        i16 = i17;
                        j15 = j16;
                    }
                }
            }
            int i18 = iArr[i16];
            long[] jArr3 = jArr[i16];
            jArr3[i18] = j14;
            C67949s c67949s = aVarArr[i16].f271688b;
            j14 += c67949s.f271742d[i18];
            int i19 = i18 + 1;
            iArr[i16] = i19;
            if (i19 < jArr3.length) {
                jArr2[i16] = c67949s.f271744f[i19];
            } else {
                zArr[i16] = true;
                i15++;
            }
        }
        return jArr;
    }

    /* renamed from: q */
    public static int m213328q(C67949s c67949s, long j14) {
        int iM213373a = c67949s.m213373a(j14);
        return iM213373a == -1 ? c67949s.m213374b(j14) : iM213373a;
    }

    /* renamed from: s */
    public static long m213329s(C67949s c67949s, long j14, long j15) {
        int iM213328q = m213328q(c67949s, j14);
        return iM213328q == -1 ? j15 : Math.min(c67949s.f271741c[iM213328q], j15);
    }

    /* renamed from: w */
    public static int m213330w(C4212y c4212y) {
        c4212y.m19401U(8);
        int iM213326m = m213326m(c4212y.m19420q());
        if (iM213326m != 0) {
            return iM213326m;
        }
        c4212y.m19402V(4);
        while (c4212y.m19404a() > 0) {
            int iM213326m2 = m213326m(c4212y.m19420q());
            if (iM213326m2 != 0) {
                return iM213326m2;
            }
        }
        return 0;
    }

    /* renamed from: A */
    public final boolean m213331A(InterfaceC6093r interfaceC6093r, C6076i0 c6076i0) throws IOException {
        boolean z14;
        long j14 = this.f271672l - this.f271673m;
        long position = interfaceC6093r.getPosition() + j14;
        C4212y c4212y = this.f271674n;
        if (c4212y != null) {
            interfaceC6093r.readFully(c4212y.m19408e(), this.f271673m, (int) j14);
            if (this.f271671k == 1718909296) {
                this.f271679s = true;
                this.f271685y = m213330w(c4212y);
            } else if (!this.f271667g.isEmpty()) {
                this.f271667g.peek().m213212e(new AbstractC67931a.b(this.f271671k, c4212y));
            }
        } else {
            if (!this.f271679s && this.f271671k == 1835295092) {
                this.f271685y = 1;
            }
            if (j14 >= 262144) {
                c6076i0.f31821a = interfaceC6093r.getPosition() + j14;
                z14 = true;
                m213339u(position);
                return (z14 || this.f271670j == 2) ? false : true;
            }
            interfaceC6093r.mo26888m((int) j14);
        }
        z14 = false;
        m213339u(position);
        if (z14) {
        }
    }

    /* renamed from: B */
    public final int m213332B(InterfaceC6093r interfaceC6093r, C6076i0 c6076i0) throws IOException {
        int i14;
        long position = interfaceC6093r.getPosition();
        if (this.f271675o == -1) {
            int iM213337r = m213337r(position);
            this.f271675o = iM213337r;
            if (iM213337r == -1) {
                return -1;
            }
        }
        a aVar = this.f271681u[this.f271675o];
        InterfaceC6086n0 interfaceC6086n0 = aVar.f271689c;
        int i15 = aVar.f271691e;
        C67949s c67949s = aVar.f271688b;
        long j14 = c67949s.f271741c[i15];
        int i16 = c67949s.f271742d[i15];
        C6088o0 c6088o0 = aVar.f271690d;
        long j15 = (j14 - position) + this.f271676p;
        if (j15 < 0 || j15 >= 262144) {
            c6076i0.f31821a = j14;
            return 1;
        }
        if (aVar.f271687a.f271711g == 1) {
            j15 += 8;
            i16 -= 8;
        }
        interfaceC6093r.mo26888m((int) j15);
        C67946p c67946p = aVar.f271687a;
        if (c67946p.f271714j == 0) {
            if ("audio/ac4".equals(c67946p.f271710f.f22776l)) {
                if (this.f271677q == 0) {
                    C6063c.m26902a(i16, this.f271665e);
                    interfaceC6086n0.m27025b(this.f271665e, 7);
                    this.f271677q += 7;
                }
                i16 += 7;
            } else if (c6088o0 != null) {
                c6088o0.m27030d(interfaceC6093r);
            }
            while (true) {
                int i17 = this.f271677q;
                if (i17 >= i16) {
                    break;
                }
                int iM27026d = interfaceC6086n0.m27026d(interfaceC6093r, i16 - i17, false);
                this.f271676p += iM27026d;
                this.f271677q += iM27026d;
                this.f271678r -= iM27026d;
            }
        } else {
            byte[] bArrM19408e = this.f271664d.m19408e();
            bArrM19408e[0] = 0;
            bArrM19408e[1] = 0;
            bArrM19408e[2] = 0;
            int i18 = aVar.f271687a.f271714j;
            int i19 = 4 - i18;
            while (this.f271677q < i16) {
                int i24 = this.f271678r;
                if (i24 == 0) {
                    interfaceC6093r.readFully(bArrM19408e, i19, i18);
                    this.f271676p += i18;
                    this.f271664d.m19401U(0);
                    int iM19420q = this.f271664d.m19420q();
                    if (iM19420q < 0) {
                        throw ParserException.m18851a("Invalid NAL length", null);
                    }
                    this.f271678r = iM19420q;
                    this.f271663c.m19401U(0);
                    interfaceC6086n0.m27025b(this.f271663c, 4);
                    this.f271677q += 4;
                    i16 += i19;
                } else {
                    int iM27026d2 = interfaceC6086n0.m27026d(interfaceC6093r, i24, false);
                    this.f271676p += iM27026d2;
                    this.f271677q += iM27026d2;
                    this.f271678r -= iM27026d2;
                }
            }
        }
        int i25 = i16;
        C67949s c67949s2 = aVar.f271688b;
        long j16 = c67949s2.f271744f[i15];
        int i26 = c67949s2.f271745g[i15];
        if (c6088o0 != null) {
            i14 = 0;
            c6088o0.m27029c(interfaceC6086n0, j16, i26, i25, 0, null);
            if (i15 + 1 == aVar.f271688b.f271740b) {
                c6088o0.m27027a(interfaceC6086n0, null);
            }
        } else {
            i14 = 0;
            interfaceC6086n0.mo21329e(j16, i26, i25, 0, null);
        }
        aVar.f271691e++;
        this.f271675o = -1;
        this.f271676p = i14;
        this.f271677q = i14;
        this.f271678r = i14;
        return i14;
    }

    /* renamed from: C */
    public final int m213333C(InterfaceC6093r interfaceC6093r, C6076i0 c6076i0) throws IOException {
        int iM213354c = this.f271668h.m213354c(interfaceC6093r, c6076i0, this.f271669i);
        if (iM213354c == 1 && c6076i0.f31821a == 0) {
            m213335o();
        }
        return iM213354c;
    }

    /* renamed from: F */
    public final void m213334F(a aVar, long j14) {
        C67949s c67949s = aVar.f271688b;
        int iM213373a = c67949s.m213373a(j14);
        if (iM213373a == -1) {
            iM213373a = c67949s.m213374b(j14);
        }
        aVar.f271691e = iM213373a;
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: a */
    public void mo21118a(long j14, long j15) {
        this.f271667g.clear();
        this.f271673m = 0;
        this.f271675o = -1;
        this.f271676p = 0;
        this.f271677q = 0;
        this.f271678r = 0;
        if (j14 == 0) {
            if (this.f271670j != 3) {
                m213335o();
                return;
            } else {
                this.f271668h.m213357g();
                this.f271669i.clear();
                return;
            }
        }
        for (a aVar : this.f271681u) {
            m213334F(aVar, j15);
            C6088o0 c6088o0 = aVar.f271690d;
            if (c6088o0 != null) {
                c6088o0.m27028b();
            }
        }
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: b */
    public void mo21119b(InterfaceC6095s interfaceC6095s) {
        if ((this.f271662b & 16) == 0) {
            interfaceC6095s = new C77311t(interfaceC6095s, this.f271661a);
        }
        this.f271680t = interfaceC6095s;
    }

    @Override // p037b6.InterfaceC6078j0
    /* renamed from: c */
    public InterfaceC6078j0.a mo26900c(long j14) {
        return m213336p(j14, -1);
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: e */
    public int mo21120e(InterfaceC6093r interfaceC6093r, C6076i0 c6076i0) throws IOException {
        while (true) {
            int i14 = this.f271670j;
            if (i14 != 0) {
                if (i14 != 1) {
                    if (i14 == 2) {
                        return m213332B(interfaceC6093r, c6076i0);
                    }
                    if (i14 == 3) {
                        return m213333C(interfaceC6093r, c6076i0);
                    }
                    throw new IllegalStateException();
                }
                if (m213331A(interfaceC6093r, c6076i0)) {
                    return 1;
                }
            } else if (!m213343z(interfaceC6093r)) {
                return -1;
            }
        }
    }

    @Override // p037b6.InterfaceC6078j0
    /* renamed from: f */
    public boolean mo26901f() {
        return true;
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: g */
    public boolean mo21121g(InterfaceC6093r interfaceC6093r) throws IOException {
        return C67945o.m213363d(interfaceC6093r, (this.f271662b & 2) != 0);
    }

    @Override // p037b6.InterfaceC6078j0
    /* renamed from: j */
    public long mo21257j() {
        return this.f271684x;
    }

    /* renamed from: o */
    public final void m213335o() {
        this.f271670j = 0;
        this.f271673m = 0;
    }

    /* renamed from: p */
    public InterfaceC6078j0.a m213336p(long j14, int i14) {
        long j15;
        long jM213329s;
        long j16;
        long j17;
        int iM213374b;
        long j18 = j14;
        a[] aVarArr = this.f271681u;
        if (aVarArr.length == 0) {
            return new InterfaceC6078j0.a(C6080k0.f31826c);
        }
        int i15 = i14 != -1 ? i14 : this.f271683w;
        if (i15 != -1) {
            C67949s c67949s = aVarArr[i15].f271688b;
            int iM213328q = m213328q(c67949s, j18);
            if (iM213328q == -1) {
                return new InterfaceC6078j0.a(C6080k0.f31826c);
            }
            long j19 = c67949s.f271744f[iM213328q];
            j15 = c67949s.f271741c[iM213328q];
            if (j19 >= j18 || iM213328q >= c67949s.f271740b - 1 || (iM213374b = c67949s.m213374b(j18)) == -1 || iM213374b == iM213328q) {
                j17 = -1;
                j16 = -9223372036854775807L;
            } else {
                j16 = c67949s.f271744f[iM213374b];
                j17 = c67949s.f271741c[iM213374b];
            }
            jM213329s = j17;
            j18 = j19;
        } else {
            j15 = Long.MAX_VALUE;
            jM213329s = -1;
            j16 = -9223372036854775807L;
        }
        if (i14 == -1) {
            int i16 = 0;
            while (true) {
                a[] aVarArr2 = this.f271681u;
                if (i16 >= aVarArr2.length) {
                    break;
                }
                if (i16 != this.f271683w) {
                    C67949s c67949s2 = aVarArr2[i16].f271688b;
                    long jM213329s2 = m213329s(c67949s2, j18, j15);
                    if (j16 != -9223372036854775807L) {
                        jM213329s = m213329s(c67949s2, j16, jM213329s);
                    }
                    j15 = jM213329s2;
                }
                i16++;
            }
        }
        C6080k0 c6080k0 = new C6080k0(j18, j15);
        return j16 == -9223372036854775807L ? new InterfaceC6078j0.a(c6080k0) : new InterfaceC6078j0.a(c6080k0, new C6080k0(j16, jM213329s));
    }

    /* renamed from: r */
    public final int m213337r(long j14) {
        int i14 = -1;
        int i15 = -1;
        int i16 = 0;
        long j15 = Long.MAX_VALUE;
        boolean z14 = true;
        long j16 = Long.MAX_VALUE;
        boolean z15 = true;
        long j17 = Long.MAX_VALUE;
        while (true) {
            a[] aVarArr = this.f271681u;
            if (i16 >= aVarArr.length) {
                break;
            }
            a aVar = aVarArr[i16];
            int i17 = aVar.f271691e;
            C67949s c67949s = aVar.f271688b;
            if (i17 != c67949s.f271740b) {
                long j18 = c67949s.f271741c[i17];
                long j19 = ((long[][]) C4197k0.m19260i(this.f271682v))[i16][i17];
                long j24 = j18 - j14;
                boolean z16 = j24 < 0 || j24 >= 262144;
                if ((!z16 && z15) || (z16 == z15 && j24 < j17)) {
                    j16 = j19;
                    z15 = z16;
                    i15 = i16;
                    j17 = j24;
                }
                if (j19 < j15) {
                    j15 = j19;
                    z14 = z16;
                    i14 = i16;
                }
            }
            i16++;
        }
        return (j15 == Long.MAX_VALUE || !z14 || j16 < j15 + 10485760) ? i15 : i14;
    }

    /* renamed from: t */
    public final void m213338t(InterfaceC6093r interfaceC6093r) throws IOException {
        this.f271665e.m19397Q(8);
        interfaceC6093r.mo26883h(this.f271665e.m19408e(), 0, 8);
        C67932b.m213226f(this.f271665e);
        interfaceC6093r.mo26888m(this.f271665e.m19409f());
        interfaceC6093r.mo26885j();
    }

    /* renamed from: u */
    public final void m213339u(long j14) throws ParserException {
        while (!this.f271667g.isEmpty() && this.f271667g.peek().f271562b == j14) {
            AbstractC67931a.a aVarPop = this.f271667g.pop();
            if (aVarPop.f271561a == 1836019574) {
                m213341x(aVarPop);
                this.f271667g.clear();
                this.f271670j = 2;
            } else if (!this.f271667g.isEmpty()) {
                this.f271667g.peek().m213211d(aVarPop);
            }
        }
        if (this.f271670j != 2) {
            m213335o();
        }
    }

    /* renamed from: v */
    public final void m213340v() {
        if (this.f271685y != 2 || (this.f271662b & 2) == 0) {
            return;
        }
        this.f271680t.mo21255m(0, 4).mo21330f(new C4165a.b().m18924b0(this.f271686z == null ? null : new Metadata(this.f271686z)).m18904H());
        this.f271680t.mo21254k();
        this.f271680t.mo21244a(new InterfaceC6078j0.b(-9223372036854775807L));
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0120  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m213341x(p597s6.AbstractC67931a.a r30) throws androidx.media3.common.ParserException {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p597s6.C67941k.m213341x(s6.a$a):void");
    }

    /* renamed from: y */
    public final void m213342y(long j14) {
        if (this.f271671k == 1836086884) {
            int i14 = this.f271673m;
            this.f271686z = new MotionPhotoMetadata(0L, j14, -9223372036854775807L, j14 + i14, this.f271672l - i14);
        }
    }

    /* renamed from: z */
    public final boolean m213343z(InterfaceC6093r interfaceC6093r) throws IOException {
        AbstractC67931a.a aVarPeek;
        if (this.f271673m == 0) {
            if (!interfaceC6093r.mo26881e(this.f271666f.m19408e(), 0, 8, true)) {
                m213340v();
                return false;
            }
            this.f271673m = 8;
            this.f271666f.m19401U(0);
            this.f271672l = this.f271666f.m19390J();
            this.f271671k = this.f271666f.m19420q();
        }
        long j14 = this.f271672l;
        if (j14 == 1) {
            interfaceC6093r.readFully(this.f271666f.m19408e(), 8, 8);
            this.f271673m += 8;
            this.f271672l = this.f271666f.m19393M();
        } else if (j14 == 0) {
            long length = interfaceC6093r.getLength();
            if (length == -1 && (aVarPeek = this.f271667g.peek()) != null) {
                length = aVarPeek.f271562b;
            }
            if (length != -1) {
                this.f271672l = (length - interfaceC6093r.getPosition()) + this.f271673m;
            }
        }
        if (this.f271672l < this.f271673m) {
            throw ParserException.m18854d("Atom size less than header length (unsupported).");
        }
        if (m213322D(this.f271671k)) {
            long position = interfaceC6093r.getPosition();
            long j15 = this.f271672l;
            int i14 = this.f271673m;
            long j16 = (position + j15) - i14;
            if (j15 != i14 && this.f271671k == 1835365473) {
                m213338t(interfaceC6093r);
            }
            this.f271667g.push(new AbstractC67931a.a(this.f271671k, j16));
            if (this.f271672l == this.f271673m) {
                m213339u(j16);
            } else {
                m213335o();
            }
        } else if (m213323E(this.f271671k)) {
            C4176a.m19076g(this.f271673m == 8);
            C4176a.m19076g(this.f271672l <= 2147483647L);
            C4212y c4212y = new C4212y((int) this.f271672l);
            System.arraycopy(this.f271666f.m19408e(), 0, c4212y.m19408e(), 0, 8);
            this.f271674n = c4212y;
            this.f271670j = 1;
        } else {
            m213342y(interfaceC6093r.getPosition() - this.f271673m);
            this.f271674n = null;
            this.f271670j = 1;
        }
        return true;
    }

    public C67941k(InterfaceC77309r.a aVar, int i14) {
        this.f271661a = aVar;
        this.f271662b = i14;
        this.f271670j = (i14 & 4) != 0 ? 3 : 0;
        this.f271668h = new C67943m();
        this.f271669i = new ArrayList();
        this.f271666f = new C4212y(16);
        this.f271667g = new ArrayDeque<>();
        this.f271663c = new C4212y(C31361a.f117454a);
        this.f271664d = new C4212y(4);
        this.f271665e = new C4212y();
        this.f271675o = -1;
        this.f271680t = InterfaceC6095s.f31911h0;
        this.f271681u = new a[0];
    }

    @Override // p037b6.InterfaceC6091q
    public void release() {
    }

    /* renamed from: k */
    public static /* synthetic */ C67946p m213324k(C67946p c67946p) {
        return c67946p;
    }
}
