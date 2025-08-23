package p597s6;

import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.common.C4165a;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4185e0;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import androidx.media3.common.util.C4212y;
import androidx.media3.extractor.metadata.emsg.EventMessage;
import com.expedia.bookings.data.SuggestionResultType;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import mm3.InterfaceC52600h;
import nm3.AbstractC55507l0;
import p037b6.C6063c;
import p037b6.C6064c0;
import p037b6.C6069f;
import p037b6.C6071g;
import p037b6.C6076i0;
import p037b6.InterfaceC6078j0;
import p037b6.InterfaceC6086n0;
import p037b6.InterfaceC6091q;
import p037b6.InterfaceC6093r;
import p037b6.InterfaceC6095s;
import p037b6.InterfaceC6098v;
import p279h5.C31361a;
import p400l6.C43069b;
import p597s6.AbstractC67931a;
import p664v6.C77311t;
import p664v6.InterfaceC77309r;

/* compiled from: FragmentedMp4Extractor.java */
/* renamed from: s6.g */
/* loaded from: classes12.dex */
public class C67937g implements InterfaceC6091q {

    /* renamed from: J */
    @Deprecated
    public static final InterfaceC6098v f271606J = new InterfaceC6098v() { // from class: s6.e
        @Override // p037b6.InterfaceC6098v
        /* renamed from: d */
        public final InterfaceC6091q[] mo27002d() {
            return C67937g.m213272c();
        }
    };

    /* renamed from: K */
    public static final byte[] f271607K = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};

    /* renamed from: L */
    public static final C4165a f271608L = new C4165a.b().m18931i0("application/x-emsg").m18904H();

    /* renamed from: A */
    public b f271609A;

    /* renamed from: B */
    public int f271610B;

    /* renamed from: C */
    public int f271611C;

    /* renamed from: D */
    public int f271612D;

    /* renamed from: E */
    public boolean f271613E;

    /* renamed from: F */
    public InterfaceC6095s f271614F;

    /* renamed from: G */
    public InterfaceC6086n0[] f271615G;

    /* renamed from: H */
    public InterfaceC6086n0[] f271616H;

    /* renamed from: I */
    public boolean f271617I;

    /* renamed from: a */
    public final InterfaceC77309r.a f271618a;

    /* renamed from: b */
    public final int f271619b;

    /* renamed from: c */
    public final C67946p f271620c;

    /* renamed from: d */
    public final List<C4165a> f271621d;

    /* renamed from: e */
    public final SparseArray<b> f271622e;

    /* renamed from: f */
    public final C4212y f271623f;

    /* renamed from: g */
    public final C4212y f271624g;

    /* renamed from: h */
    public final C4212y f271625h;

    /* renamed from: i */
    public final byte[] f271626i;

    /* renamed from: j */
    public final C4212y f271627j;

    /* renamed from: k */
    public final C4185e0 f271628k;

    /* renamed from: l */
    public final C43069b f271629l;

    /* renamed from: m */
    public final C4212y f271630m;

    /* renamed from: n */
    public final ArrayDeque<AbstractC67931a.a> f271631n;

    /* renamed from: o */
    public final ArrayDeque<a> f271632o;

    /* renamed from: p */
    public final InterfaceC6086n0 f271633p;

    /* renamed from: q */
    public int f271634q;

    /* renamed from: r */
    public int f271635r;

    /* renamed from: s */
    public long f271636s;

    /* renamed from: t */
    public int f271637t;

    /* renamed from: u */
    public C4212y f271638u;

    /* renamed from: v */
    public long f271639v;

    /* renamed from: w */
    public int f271640w;

    /* renamed from: x */
    public long f271641x;

    /* renamed from: y */
    public long f271642y;

    /* renamed from: z */
    public long f271643z;

    /* compiled from: FragmentedMp4Extractor.java */
    /* renamed from: s6.g$a */
    public static final class a {

        /* renamed from: a */
        public final long f271644a;

        /* renamed from: b */
        public final boolean f271645b;

        /* renamed from: c */
        public final int f271646c;

        public a(long j14, boolean z14, int i14) {
            this.f271644a = j14;
            this.f271645b = z14;
            this.f271646c = i14;
        }
    }

    /* compiled from: FragmentedMp4Extractor.java */
    /* renamed from: s6.g$b */
    public static final class b {

        /* renamed from: a */
        public final InterfaceC6086n0 f271647a;

        /* renamed from: d */
        public C67949s f271650d;

        /* renamed from: e */
        public C67933c f271651e;

        /* renamed from: f */
        public int f271652f;

        /* renamed from: g */
        public int f271653g;

        /* renamed from: h */
        public int f271654h;

        /* renamed from: i */
        public int f271655i;

        /* renamed from: l */
        public boolean f271658l;

        /* renamed from: b */
        public final C67948r f271648b = new C67948r();

        /* renamed from: c */
        public final C4212y f271649c = new C4212y();

        /* renamed from: j */
        public final C4212y f271656j = new C4212y(1);

        /* renamed from: k */
        public final C4212y f271657k = new C4212y();

        public b(InterfaceC6086n0 interfaceC6086n0, C67949s c67949s, C67933c c67933c) {
            this.f271647a = interfaceC6086n0;
            this.f271650d = c67949s;
            this.f271651e = c67933c;
            m213305j(c67949s, c67933c);
        }

        /* renamed from: c */
        public int m213298c() {
            int i14 = !this.f271658l ? this.f271650d.f271745g[this.f271652f] : this.f271648b.f271731k[this.f271652f] ? 1 : 0;
            return m213302g() != null ? 1073741824 | i14 : i14;
        }

        /* renamed from: d */
        public long m213299d() {
            return !this.f271658l ? this.f271650d.f271741c[this.f271652f] : this.f271648b.f271727g[this.f271654h];
        }

        /* renamed from: e */
        public long m213300e() {
            return !this.f271658l ? this.f271650d.f271744f[this.f271652f] : this.f271648b.m213368c(this.f271652f);
        }

        /* renamed from: f */
        public int m213301f() {
            return !this.f271658l ? this.f271650d.f271742d[this.f271652f] : this.f271648b.f271729i[this.f271652f];
        }

        /* renamed from: g */
        public C67947q m213302g() {
            if (!this.f271658l) {
                return null;
            }
            int i14 = ((C67933c) C4197k0.m19260i(this.f271648b.f271721a)).f271595a;
            C67947q c67947qM213364a = this.f271648b.f271734n;
            if (c67947qM213364a == null) {
                c67947qM213364a = this.f271650d.f271739a.m213364a(i14);
            }
            if (c67947qM213364a == null || !c67947qM213364a.f271716a) {
                return null;
            }
            return c67947qM213364a;
        }

        /* renamed from: h */
        public boolean m213303h() {
            this.f271652f++;
            if (!this.f271658l) {
                return false;
            }
            int i14 = this.f271653g + 1;
            this.f271653g = i14;
            int[] iArr = this.f271648b.f271728h;
            int i15 = this.f271654h;
            if (i14 != iArr[i15]) {
                return true;
            }
            this.f271654h = i15 + 1;
            this.f271653g = 0;
            return false;
        }

        /* renamed from: i */
        public int m213304i(int i14, int i15) {
            C4212y c4212y;
            C67947q c67947qM213302g = m213302g();
            if (c67947qM213302g == null) {
                return 0;
            }
            int length = c67947qM213302g.f271719d;
            if (length != 0) {
                c4212y = this.f271648b.f271735o;
            } else {
                byte[] bArr = (byte[]) C4197k0.m19260i(c67947qM213302g.f271720e);
                this.f271657k.m19399S(bArr, bArr.length);
                C4212y c4212y2 = this.f271657k;
                length = bArr.length;
                c4212y = c4212y2;
            }
            boolean zM213372g = this.f271648b.m213372g(this.f271652f);
            boolean z14 = zM213372g || i15 != 0;
            this.f271656j.m19408e()[0] = (byte) ((z14 ? 128 : 0) | length);
            this.f271656j.m19401U(0);
            this.f271647a.mo21324a(this.f271656j, 1, 1);
            this.f271647a.mo21324a(c4212y, length, 1);
            if (!z14) {
                return length + 1;
            }
            if (!zM213372g) {
                this.f271649c.m19397Q(8);
                byte[] bArrM19408e = this.f271649c.m19408e();
                bArrM19408e[0] = 0;
                bArrM19408e[1] = 1;
                bArrM19408e[2] = (byte) ((i15 >> 8) & SuggestionResultType.REGION);
                bArrM19408e[3] = (byte) (i15 & SuggestionResultType.REGION);
                bArrM19408e[4] = (byte) ((i14 >> 24) & SuggestionResultType.REGION);
                bArrM19408e[5] = (byte) ((i14 >> 16) & SuggestionResultType.REGION);
                bArrM19408e[6] = (byte) ((i14 >> 8) & SuggestionResultType.REGION);
                bArrM19408e[7] = (byte) (i14 & SuggestionResultType.REGION);
                this.f271647a.mo21324a(this.f271649c, 8, 1);
                return length + 9;
            }
            C4212y c4212y3 = this.f271648b.f271735o;
            int iM19394N = c4212y3.m19394N();
            c4212y3.m19402V(-2);
            int i16 = (iM19394N * 6) + 2;
            if (i15 != 0) {
                this.f271649c.m19397Q(i16);
                byte[] bArrM19408e2 = this.f271649c.m19408e();
                c4212y3.m19415l(bArrM19408e2, 0, i16);
                int i17 = (((bArrM19408e2[2] & 255) << 8) | (bArrM19408e2[3] & 255)) + i15;
                bArrM19408e2[2] = (byte) ((i17 >> 8) & SuggestionResultType.REGION);
                bArrM19408e2[3] = (byte) (i17 & SuggestionResultType.REGION);
                c4212y3 = this.f271649c;
            }
            this.f271647a.mo21324a(c4212y3, i16, 1);
            return length + 1 + i16;
        }

        /* renamed from: j */
        public void m213305j(C67949s c67949s, C67933c c67933c) {
            this.f271650d = c67949s;
            this.f271651e = c67933c;
            this.f271647a.mo21330f(c67949s.f271739a.f271710f);
            m213306k();
        }

        /* renamed from: k */
        public void m213306k() {
            this.f271648b.m213371f();
            this.f271652f = 0;
            this.f271654h = 0;
            this.f271653g = 0;
            this.f271655i = 0;
            this.f271658l = false;
        }

        /* renamed from: l */
        public void m213307l(long j14) {
            int i14 = this.f271652f;
            while (true) {
                C67948r c67948r = this.f271648b;
                if (i14 >= c67948r.f271726f || c67948r.m213368c(i14) > j14) {
                    return;
                }
                if (this.f271648b.f271731k[i14]) {
                    this.f271655i = i14;
                }
                i14++;
            }
        }

        /* renamed from: m */
        public void m213308m() {
            C67947q c67947qM213302g = m213302g();
            if (c67947qM213302g == null) {
                return;
            }
            C4212y c4212y = this.f271648b.f271735o;
            int i14 = c67947qM213302g.f271719d;
            if (i14 != 0) {
                c4212y.m19402V(i14);
            }
            if (this.f271648b.m213372g(this.f271652f)) {
                c4212y.m19402V(c4212y.m19394N() * 6);
            }
        }

        /* renamed from: n */
        public void m213309n(DrmInitData drmInitData) {
            C67947q c67947qM213364a = this.f271650d.f271739a.m213364a(((C67933c) C4197k0.m19260i(this.f271648b.f271721a)).f271595a);
            this.f271647a.mo21330f(this.f271650d.f271739a.f271710f.m18866a().m18913Q(drmInitData.m18831c(c67947qM213364a != null ? c67947qM213364a.f271717b : null)).m18904H());
        }
    }

    public C67937g(InterfaceC77309r.a aVar, int i14) {
        this(aVar, i14, null, null, AbstractC55507l0.m172888A(), null);
    }

    /* renamed from: A */
    public static void m213259A(C4212y c4212y, C67948r c67948r) throws ParserException {
        m213283z(c4212y, 0, c67948r);
    }

    /* renamed from: B */
    public static Pair<Long, C6071g> m213260B(C4212y c4212y, long j14) throws ParserException {
        long jM19393M;
        long jM19393M2;
        c4212y.m19401U(8);
        int iM213210c = AbstractC67931a.m213210c(c4212y.m19420q());
        c4212y.m19402V(4);
        long jM19390J = c4212y.m19390J();
        if (iM213210c == 0) {
            jM19393M = c4212y.m19390J();
            jM19393M2 = c4212y.m19390J();
        } else {
            jM19393M = c4212y.m19393M();
            jM19393M2 = c4212y.m19393M();
        }
        long j15 = j14 + jM19393M2;
        long jM19247d1 = C4197k0.m19247d1(jM19393M, 1000000L, jM19390J);
        c4212y.m19402V(2);
        int iM19394N = c4212y.m19394N();
        int[] iArr = new int[iM19394N];
        long[] jArr = new long[iM19394N];
        long[] jArr2 = new long[iM19394N];
        long[] jArr3 = new long[iM19394N];
        long j16 = j15;
        long jM19247d12 = jM19247d1;
        int i14 = 0;
        while (i14 < iM19394N) {
            int iM19420q = c4212y.m19420q();
            if ((Integer.MIN_VALUE & iM19420q) != 0) {
                throw ParserException.m18851a("Unhandled indirect reference", null);
            }
            long jM19390J2 = c4212y.m19390J();
            iArr[i14] = iM19420q & Integer.MAX_VALUE;
            jArr[i14] = j16;
            jArr3[i14] = jM19247d12;
            jM19393M += jM19390J2;
            long[] jArr4 = jArr3;
            jM19247d12 = C4197k0.m19247d1(jM19393M, 1000000L, jM19390J);
            jArr2[i14] = jM19247d12 - jArr4[i14];
            c4212y.m19402V(4);
            j16 += iArr[i14];
            i14++;
            jArr3 = jArr4;
        }
        return Pair.create(Long.valueOf(jM19247d1), new C6071g(iArr, jArr, jArr2, jArr3));
    }

    /* renamed from: C */
    public static long m213261C(C4212y c4212y) {
        c4212y.m19401U(8);
        return AbstractC67931a.m213210c(c4212y.m19420q()) == 1 ? c4212y.m19393M() : c4212y.m19390J();
    }

    /* renamed from: D */
    public static b m213262D(C4212y c4212y, SparseArray<b> sparseArray, boolean z14) {
        c4212y.m19401U(8);
        int iM213209b = AbstractC67931a.m213209b(c4212y.m19420q());
        b bVarValueAt = z14 ? sparseArray.valueAt(0) : sparseArray.get(c4212y.m19420q());
        if (bVarValueAt == null) {
            return null;
        }
        if ((iM213209b & 1) != 0) {
            long jM19393M = c4212y.m19393M();
            C67948r c67948r = bVarValueAt.f271648b;
            c67948r.f271723c = jM19393M;
            c67948r.f271724d = jM19393M;
        }
        C67933c c67933c = bVarValueAt.f271651e;
        bVarValueAt.f271648b.f271721a = new C67933c((iM213209b & 2) != 0 ? c4212y.m19420q() - 1 : c67933c.f271595a, (iM213209b & 8) != 0 ? c4212y.m19420q() : c67933c.f271596b, (iM213209b & 16) != 0 ? c4212y.m19420q() : c67933c.f271597c, (iM213209b & 32) != 0 ? c4212y.m19420q() : c67933c.f271598d);
        return bVarValueAt;
    }

    /* renamed from: E */
    public static void m213263E(AbstractC67931a.a aVar, SparseArray<b> sparseArray, boolean z14, int i14, byte[] bArr) throws ParserException {
        b bVarM213262D = m213262D(((AbstractC67931a.b) C4176a.m19074e(aVar.m213214g(1952868452))).f271565b, sparseArray, z14);
        if (bVarM213262D == null) {
            return;
        }
        C67948r c67948r = bVarM213262D.f271648b;
        long j14 = c67948r.f271737q;
        boolean z15 = c67948r.f271738r;
        bVarM213262D.m213306k();
        bVarM213262D.f271658l = true;
        AbstractC67931a.b bVarM213214g = aVar.m213214g(1952867444);
        if (bVarM213214g == null || (i14 & 2) != 0) {
            c67948r.f271737q = j14;
            c67948r.f271738r = z15;
        } else {
            c67948r.f271737q = m213261C(bVarM213214g.f271565b);
            c67948r.f271738r = true;
        }
        m213266H(aVar, bVarM213262D, i14);
        C67947q c67947qM213364a = bVarM213262D.f271650d.f271739a.m213364a(((C67933c) C4176a.m19074e(c67948r.f271721a)).f271595a);
        AbstractC67931a.b bVarM213214g2 = aVar.m213214g(1935763834);
        if (bVarM213214g2 != null) {
            m213281x((C67947q) C4176a.m19074e(c67947qM213364a), bVarM213214g2.f271565b, c67948r);
        }
        AbstractC67931a.b bVarM213214g3 = aVar.m213214g(1935763823);
        if (bVarM213214g3 != null) {
            m213280w(bVarM213214g3.f271565b, c67948r);
        }
        AbstractC67931a.b bVarM213214g4 = aVar.m213214g(1936027235);
        if (bVarM213214g4 != null) {
            m213259A(bVarM213214g4.f271565b, c67948r);
        }
        m213282y(aVar, c67947qM213364a != null ? c67947qM213364a.f271717b : null, c67948r);
        int size = aVar.f271563c.size();
        for (int i15 = 0; i15 < size; i15++) {
            AbstractC67931a.b bVar = aVar.f271563c.get(i15);
            if (bVar.f271561a == 1970628964) {
                m213267I(bVar.f271565b, c67948r, bArr);
            }
        }
    }

    /* renamed from: F */
    public static Pair<Integer, C67933c> m213264F(C4212y c4212y) {
        c4212y.m19401U(12);
        return Pair.create(Integer.valueOf(c4212y.m19420q()), new C67933c(c4212y.m19420q() - 1, c4212y.m19420q(), c4212y.m19420q(), c4212y.m19420q()));
    }

    /* renamed from: G */
    public static int m213265G(b bVar, int i14, int i15, C4212y c4212y, int i16) throws ParserException {
        boolean z14;
        int iM19420q;
        int i17;
        int iM19420q2;
        int i18;
        int iM19420q3;
        int i19;
        int iM19420q4;
        c4212y.m19401U(8);
        int iM213209b = AbstractC67931a.m213209b(c4212y.m19420q());
        C67946p c67946p = bVar.f271650d.f271739a;
        C67948r c67948r = bVar.f271648b;
        C67933c c67933c = (C67933c) C4197k0.m19260i(c67948r.f271721a);
        c67948r.f271728h[i14] = c4212y.m19392L();
        long[] jArr = c67948r.f271727g;
        long j14 = c67948r.f271723c;
        jArr[i14] = j14;
        if ((iM213209b & 1) != 0) {
            jArr[i14] = j14 + c4212y.m19420q();
        }
        boolean z15 = (iM213209b & 4) != 0;
        int iM19420q5 = c67933c.f271598d;
        if (z15) {
            iM19420q5 = c4212y.m19420q();
        }
        boolean z16 = (iM213209b & 256) != 0;
        boolean z17 = (iM213209b & 512) != 0;
        boolean z18 = (iM213209b & 1024) != 0;
        boolean z19 = (iM213209b & 2048) != 0;
        long j15 = m213277m(c67946p) ? ((long[]) C4197k0.m19260i(c67946p.f271713i))[0] : 0L;
        int[] iArr = c67948r.f271729i;
        long[] jArr2 = c67948r.f271730j;
        boolean[] zArr = c67948r.f271731k;
        boolean z24 = z19;
        boolean z25 = c67946p.f271706b == 2 && (i15 & 1) != 0;
        int i24 = i16 + c67948r.f271728h[i14];
        boolean z26 = z15;
        long j16 = c67946p.f271707c;
        long j17 = c67948r.f271737q;
        int i25 = i16;
        while (i25 < i24) {
            if (z16) {
                iM19420q = c4212y.m19420q();
                z14 = z25;
            } else {
                z14 = z25;
                iM19420q = c67933c.f271596b;
            }
            int iM213273f = m213273f(iM19420q);
            if (z17) {
                iM19420q2 = c4212y.m19420q();
                i17 = i24;
            } else {
                i17 = i24;
                iM19420q2 = c67933c.f271597c;
            }
            int iM213273f2 = m213273f(iM19420q2);
            if (z18) {
                i18 = iM213273f2;
                iM19420q3 = c4212y.m19420q();
            } else if (i25 == 0 && z26) {
                i18 = iM213273f2;
                iM19420q3 = iM19420q5;
            } else {
                i18 = iM213273f2;
                iM19420q3 = c67933c.f271598d;
            }
            if (z24) {
                i19 = iM19420q3;
                iM19420q4 = c4212y.m19420q();
            } else {
                i19 = iM19420q3;
                iM19420q4 = 0;
            }
            int i26 = i25;
            long jM19247d1 = C4197k0.m19247d1((iM19420q4 + j17) - j15, 1000000L, j16);
            jArr2[i26] = jM19247d1;
            if (!c67948r.f271738r) {
                jArr2[i26] = jM19247d1 + bVar.f271650d.f271746h;
            }
            iArr[i26] = i18;
            zArr[i26] = ((i19 >> 16) & 1) == 0 && (!z14 || i26 == 0);
            j17 += iM213273f;
            i25 = i26 + 1;
            i24 = i17;
            z25 = z14;
        }
        int i27 = i24;
        c67948r.f271737q = j17;
        return i27;
    }

    /* renamed from: H */
    public static void m213266H(AbstractC67931a.a aVar, b bVar, int i14) throws ParserException {
        List<AbstractC67931a.b> list = aVar.f271563c;
        int size = list.size();
        int i15 = 0;
        int i16 = 0;
        for (int i17 = 0; i17 < size; i17++) {
            AbstractC67931a.b bVar2 = list.get(i17);
            if (bVar2.f271561a == 1953658222) {
                C4212y c4212y = bVar2.f271565b;
                c4212y.m19401U(12);
                int iM19392L = c4212y.m19392L();
                if (iM19392L > 0) {
                    i16 += iM19392L;
                    i15++;
                }
            }
        }
        bVar.f271654h = 0;
        bVar.f271653g = 0;
        bVar.f271652f = 0;
        bVar.f271648b.m213370e(i15, i16);
        int i18 = 0;
        int iM213265G = 0;
        for (int i19 = 0; i19 < size; i19++) {
            AbstractC67931a.b bVar3 = list.get(i19);
            if (bVar3.f271561a == 1953658222) {
                iM213265G = m213265G(bVar, i18, i14, bVar3.f271565b, iM213265G);
                i18++;
            }
        }
    }

    /* renamed from: I */
    public static void m213267I(C4212y c4212y, C67948r c67948r, byte[] bArr) throws ParserException {
        c4212y.m19401U(8);
        c4212y.m19415l(bArr, 0, 16);
        if (Arrays.equals(bArr, f271607K)) {
            m213283z(c4212y, 16, c67948r);
        }
    }

    /* renamed from: J */
    private void m213268J(long j14) throws ParserException {
        while (!this.f271631n.isEmpty() && this.f271631n.peek().f271562b == j14) {
            m213290o(this.f271631n.pop());
        }
        m213274h();
    }

    /* renamed from: K */
    private boolean m213269K(InterfaceC6093r interfaceC6093r) throws IOException {
        if (this.f271637t == 0) {
            if (!interfaceC6093r.mo26881e(this.f271630m.m19408e(), 0, 8, true)) {
                return false;
            }
            this.f271637t = 8;
            this.f271630m.m19401U(0);
            this.f271636s = this.f271630m.m19390J();
            this.f271635r = this.f271630m.m19420q();
        }
        long j14 = this.f271636s;
        if (j14 == 1) {
            interfaceC6093r.readFully(this.f271630m.m19408e(), 8, 8);
            this.f271637t += 8;
            this.f271636s = this.f271630m.m19393M();
        } else if (j14 == 0) {
            long length = interfaceC6093r.getLength();
            if (length == -1 && !this.f271631n.isEmpty()) {
                length = this.f271631n.peek().f271562b;
            }
            if (length != -1) {
                this.f271636s = (length - interfaceC6093r.getPosition()) + this.f271637t;
            }
        }
        if (this.f271636s < this.f271637t) {
            throw ParserException.m18854d("Atom size less than header length (unsupported).");
        }
        long position = interfaceC6093r.getPosition() - this.f271637t;
        int i14 = this.f271635r;
        if ((i14 == 1836019558 || i14 == 1835295092) && !this.f271617I) {
            this.f271614F.mo21244a(new InterfaceC6078j0.b(this.f271642y, position));
            this.f271617I = true;
        }
        if (this.f271635r == 1836019558) {
            int size = this.f271622e.size();
            for (int i15 = 0; i15 < size; i15++) {
                C67948r c67948r = this.f271622e.valueAt(i15).f271648b;
                c67948r.f271722b = position;
                c67948r.f271724d = position;
                c67948r.f271723c = position;
            }
        }
        int i16 = this.f271635r;
        if (i16 == 1835295092) {
            this.f271609A = null;
            this.f271639v = position + this.f271636s;
            this.f271634q = 2;
            return true;
        }
        if (m213270O(i16)) {
            long position2 = (interfaceC6093r.getPosition() + this.f271636s) - 8;
            this.f271631n.push(new AbstractC67931a.a(this.f271635r, position2));
            if (this.f271636s == this.f271637t) {
                m213268J(position2);
            } else {
                m213274h();
            }
        } else if (m213271P(this.f271635r)) {
            if (this.f271637t != 8) {
                throw ParserException.m18854d("Leaf atom defines extended atom size (unsupported).");
            }
            if (this.f271636s > 2147483647L) {
                throw ParserException.m18854d("Leaf atom with length > 2147483647 (unsupported).");
            }
            C4212y c4212y = new C4212y((int) this.f271636s);
            System.arraycopy(this.f271630m.m19408e(), 0, c4212y.m19408e(), 0, 8);
            this.f271638u = c4212y;
            this.f271634q = 1;
        } else {
            if (this.f271636s > 2147483647L) {
                throw ParserException.m18854d("Skipping atom with length > 2147483647 (unsupported).");
            }
            this.f271638u = null;
            this.f271634q = 1;
        }
        return true;
    }

    /* renamed from: O */
    private static boolean m213270O(int i14) {
        return i14 == 1836019574 || i14 == 1953653099 || i14 == 1835297121 || i14 == 1835626086 || i14 == 1937007212 || i14 == 1836019558 || i14 == 1953653094 || i14 == 1836475768 || i14 == 1701082227;
    }

    /* renamed from: P */
    private static boolean m213271P(int i14) {
        return i14 == 1751411826 || i14 == 1835296868 || i14 == 1836476516 || i14 == 1936286840 || i14 == 1937011556 || i14 == 1937011827 || i14 == 1668576371 || i14 == 1937011555 || i14 == 1937011578 || i14 == 1937013298 || i14 == 1937007471 || i14 == 1668232756 || i14 == 1937011571 || i14 == 1952867444 || i14 == 1952868452 || i14 == 1953196132 || i14 == 1953654136 || i14 == 1953658222 || i14 == 1886614376 || i14 == 1935763834 || i14 == 1935763823 || i14 == 1936027235 || i14 == 1970628964 || i14 == 1935828848 || i14 == 1936158820 || i14 == 1701606260 || i14 == 1835362404 || i14 == 1701671783;
    }

    /* renamed from: c */
    public static /* synthetic */ InterfaceC6091q[] m213272c() {
        return new InterfaceC6091q[]{new C67937g(InterfaceC77309r.a.f314111a, 32)};
    }

    /* renamed from: f */
    public static int m213273f(int i14) throws ParserException {
        if (i14 >= 0) {
            return i14;
        }
        throw ParserException.m18851a("Unexpected negative value: " + i14, null);
    }

    /* renamed from: h */
    private void m213274h() {
        this.f271634q = 0;
        this.f271637t = 0;
    }

    /* renamed from: j */
    public static DrmInitData m213275j(List<AbstractC67931a.b> list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i14 = 0; i14 < size; i14++) {
            AbstractC67931a.b bVar = list.get(i14);
            if (bVar.f271561a == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArrM19408e = bVar.f271565b.m19408e();
                UUID uuidM213349f = C67942l.m213349f(bArrM19408e);
                if (uuidM213349f == null) {
                    C4203p.m19342h("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new DrmInitData.SchemeData(uuidM213349f, "video/mp4", bArrM19408e));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new DrmInitData(arrayList);
    }

    /* renamed from: k */
    public static b m213276k(SparseArray<b> sparseArray) {
        int size = sparseArray.size();
        b bVar = null;
        long j14 = Long.MAX_VALUE;
        for (int i14 = 0; i14 < size; i14++) {
            b bVarValueAt = sparseArray.valueAt(i14);
            if ((bVarValueAt.f271658l || bVarValueAt.f271652f != bVarValueAt.f271650d.f271740b) && (!bVarValueAt.f271658l || bVarValueAt.f271654h != bVarValueAt.f271648b.f271725e)) {
                long jM213299d = bVarValueAt.m213299d();
                if (jM213299d < j14) {
                    bVar = bVarValueAt;
                    j14 = jM213299d;
                }
            }
        }
        return bVar;
    }

    /* renamed from: m */
    public static boolean m213277m(C67946p c67946p) {
        long[] jArr;
        long[] jArr2 = c67946p.f271712h;
        if (jArr2 != null && jArr2.length == 1 && (jArr = c67946p.f271713i) != null) {
            long j14 = jArr2[0];
            if (j14 == 0 || C4197k0.m19247d1(j14 + jArr[0], 1000000L, c67946p.f271708d) >= c67946p.f271709e) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: u */
    public static long m213278u(C4212y c4212y) {
        c4212y.m19401U(8);
        return AbstractC67931a.m213210c(c4212y.m19420q()) == 0 ? c4212y.m19390J() : c4212y.m19393M();
    }

    /* renamed from: v */
    public static void m213279v(AbstractC67931a.a aVar, SparseArray<b> sparseArray, boolean z14, int i14, byte[] bArr) throws ParserException {
        int size = aVar.f271564d.size();
        for (int i15 = 0; i15 < size; i15++) {
            AbstractC67931a.a aVar2 = aVar.f271564d.get(i15);
            if (aVar2.f271561a == 1953653094) {
                m213263E(aVar2, sparseArray, z14, i14, bArr);
            }
        }
    }

    /* renamed from: w */
    public static void m213280w(C4212y c4212y, C67948r c67948r) throws ParserException {
        c4212y.m19401U(8);
        int iM19420q = c4212y.m19420q();
        if ((AbstractC67931a.m213209b(iM19420q) & 1) == 1) {
            c4212y.m19402V(8);
        }
        int iM19392L = c4212y.m19392L();
        if (iM19392L == 1) {
            c67948r.f271724d += AbstractC67931a.m213210c(iM19420q) == 0 ? c4212y.m19390J() : c4212y.m19393M();
        } else {
            throw ParserException.m18851a("Unexpected saio entry count: " + iM19392L, null);
        }
    }

    /* renamed from: x */
    public static void m213281x(C67947q c67947q, C4212y c4212y, C67948r c67948r) throws ParserException {
        int i14;
        int i15 = c67947q.f271719d;
        c4212y.m19401U(8);
        if ((AbstractC67931a.m213209b(c4212y.m19420q()) & 1) == 1) {
            c4212y.m19402V(8);
        }
        int iM19388H = c4212y.m19388H();
        int iM19392L = c4212y.m19392L();
        if (iM19392L > c67948r.f271726f) {
            throw ParserException.m18851a("Saiz sample count " + iM19392L + " is greater than fragment sample count" + c67948r.f271726f, null);
        }
        if (iM19388H == 0) {
            boolean[] zArr = c67948r.f271733m;
            i14 = 0;
            for (int i16 = 0; i16 < iM19392L; i16++) {
                int iM19388H2 = c4212y.m19388H();
                i14 += iM19388H2;
                zArr[i16] = iM19388H2 > i15;
            }
        } else {
            i14 = iM19388H * iM19392L;
            Arrays.fill(c67948r.f271733m, 0, iM19392L, iM19388H > i15);
        }
        Arrays.fill(c67948r.f271733m, iM19392L, c67948r.f271726f, false);
        if (i14 > 0) {
            c67948r.m213369d(i14);
        }
    }

    /* renamed from: y */
    public static void m213282y(AbstractC67931a.a aVar, String str, C67948r c67948r) throws ParserException {
        byte[] bArr = null;
        C4212y c4212y = null;
        C4212y c4212y2 = null;
        for (int i14 = 0; i14 < aVar.f271563c.size(); i14++) {
            AbstractC67931a.b bVar = aVar.f271563c.get(i14);
            C4212y c4212y3 = bVar.f271565b;
            int i15 = bVar.f271561a;
            if (i15 == 1935828848) {
                c4212y3.m19401U(12);
                if (c4212y3.m19420q() == 1936025959) {
                    c4212y = c4212y3;
                }
            } else if (i15 == 1936158820) {
                c4212y3.m19401U(12);
                if (c4212y3.m19420q() == 1936025959) {
                    c4212y2 = c4212y3;
                }
            }
        }
        if (c4212y == null || c4212y2 == null) {
            return;
        }
        c4212y.m19401U(8);
        int iM213210c = AbstractC67931a.m213210c(c4212y.m19420q());
        c4212y.m19402V(4);
        if (iM213210c == 1) {
            c4212y.m19402V(4);
        }
        if (c4212y.m19420q() != 1) {
            throw ParserException.m18854d("Entry count in sbgp != 1 (unsupported).");
        }
        c4212y2.m19401U(8);
        int iM213210c2 = AbstractC67931a.m213210c(c4212y2.m19420q());
        c4212y2.m19402V(4);
        if (iM213210c2 == 1) {
            if (c4212y2.m19390J() == 0) {
                throw ParserException.m18854d("Variable length description in sgpd found (unsupported)");
            }
        } else if (iM213210c2 >= 2) {
            c4212y2.m19402V(4);
        }
        if (c4212y2.m19390J() != 1) {
            throw ParserException.m18854d("Entry count in sgpd != 1 (unsupported).");
        }
        c4212y2.m19402V(1);
        int iM19388H = c4212y2.m19388H();
        int i16 = (iM19388H & 240) >> 4;
        int i17 = iM19388H & 15;
        boolean z14 = c4212y2.m19388H() == 1;
        if (z14) {
            int iM19388H2 = c4212y2.m19388H();
            byte[] bArr2 = new byte[16];
            c4212y2.m19415l(bArr2, 0, 16);
            if (iM19388H2 == 0) {
                int iM19388H3 = c4212y2.m19388H();
                bArr = new byte[iM19388H3];
                c4212y2.m19415l(bArr, 0, iM19388H3);
            }
            c67948r.f271732l = true;
            c67948r.f271734n = new C67947q(z14, str, iM19388H2, bArr2, i16, i17, bArr);
        }
    }

    /* renamed from: z */
    public static void m213283z(C4212y c4212y, int i14, C67948r c67948r) throws ParserException {
        c4212y.m19401U(i14 + 8);
        int iM213209b = AbstractC67931a.m213209b(c4212y.m19420q());
        if ((iM213209b & 1) != 0) {
            throw ParserException.m18854d("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z14 = (iM213209b & 2) != 0;
        int iM19392L = c4212y.m19392L();
        if (iM19392L == 0) {
            Arrays.fill(c67948r.f271733m, 0, c67948r.f271726f, false);
            return;
        }
        if (iM19392L == c67948r.f271726f) {
            Arrays.fill(c67948r.f271733m, 0, iM19392L, z14);
            c67948r.m213369d(c4212y.m19404a());
            c67948r.m213366a(c4212y);
        } else {
            throw ParserException.m18851a("Senc sample count " + iM19392L + " is different from fragment sample count" + c67948r.f271726f, null);
        }
    }

    /* renamed from: L */
    public final void m213284L(InterfaceC6093r interfaceC6093r) throws IOException {
        int i14 = ((int) this.f271636s) - this.f271637t;
        C4212y c4212y = this.f271638u;
        if (c4212y != null) {
            interfaceC6093r.readFully(c4212y.m19408e(), 8, i14);
            m213292q(new AbstractC67931a.b(this.f271635r, c4212y), interfaceC6093r.getPosition());
        } else {
            interfaceC6093r.mo26888m(i14);
        }
        m213268J(interfaceC6093r.getPosition());
    }

    /* renamed from: M */
    public final void m213285M(InterfaceC6093r interfaceC6093r) throws IOException {
        int size = this.f271622e.size();
        long j14 = Long.MAX_VALUE;
        b bVarValueAt = null;
        for (int i14 = 0; i14 < size; i14++) {
            C67948r c67948r = this.f271622e.valueAt(i14).f271648b;
            if (c67948r.f271736p) {
                long j15 = c67948r.f271724d;
                if (j15 < j14) {
                    bVarValueAt = this.f271622e.valueAt(i14);
                    j14 = j15;
                }
            }
        }
        if (bVarValueAt == null) {
            this.f271634q = 3;
            return;
        }
        int position = (int) (j14 - interfaceC6093r.getPosition());
        if (position < 0) {
            throw ParserException.m18851a("Offset to encryption data was negative.", null);
        }
        interfaceC6093r.mo26888m(position);
        bVarValueAt.f271648b.m213367b(interfaceC6093r);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: N */
    public final boolean m213286N(InterfaceC6093r interfaceC6093r) throws IOException {
        boolean z14;
        int i14;
        int iM27026d;
        b bVarM213276k = this.f271609A;
        Throwable th4 = null;
        if (bVarM213276k == null) {
            bVarM213276k = m213276k(this.f271622e);
            if (bVarM213276k == null) {
                int position = (int) (this.f271639v - interfaceC6093r.getPosition());
                if (position < 0) {
                    throw ParserException.m18851a("Offset to end of mdat was negative.", null);
                }
                interfaceC6093r.mo26888m(position);
                m213274h();
                return false;
            }
            int iM213299d = (int) (bVarM213276k.m213299d() - interfaceC6093r.getPosition());
            if (iM213299d < 0) {
                C4203p.m19342h("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                iM213299d = 0;
            }
            interfaceC6093r.mo26888m(iM213299d);
            this.f271609A = bVarM213276k;
        }
        int i15 = 4;
        int i16 = 1;
        if (this.f271634q == 3) {
            int iM213301f = bVarM213276k.m213301f();
            this.f271610B = iM213301f;
            if (bVarM213276k.f271652f < bVarM213276k.f271655i) {
                interfaceC6093r.mo26888m(iM213301f);
                bVarM213276k.m213308m();
                if (!bVarM213276k.m213303h()) {
                    this.f271609A = null;
                }
                this.f271634q = 3;
                return true;
            }
            if (bVarM213276k.f271650d.f271739a.f271711g == 1) {
                this.f271610B = iM213301f - 8;
                interfaceC6093r.mo26888m(8);
            }
            if ("audio/ac4".equals(bVarM213276k.f271650d.f271739a.f271710f.f22776l)) {
                this.f271611C = bVarM213276k.m213304i(this.f271610B, 7);
                C6063c.m26902a(this.f271610B, this.f271627j);
                bVarM213276k.f271647a.m27025b(this.f271627j, 7);
                this.f271611C += 7;
            } else {
                this.f271611C = bVarM213276k.m213304i(this.f271610B, 0);
            }
            this.f271610B += this.f271611C;
            this.f271634q = 4;
            this.f271612D = 0;
        }
        C67946p c67946p = bVarM213276k.f271650d.f271739a;
        InterfaceC6086n0 interfaceC6086n0 = bVarM213276k.f271647a;
        long jM213300e = bVarM213276k.m213300e();
        C4185e0 c4185e0 = this.f271628k;
        if (c4185e0 != null) {
            jM213300e = c4185e0.m19132a(jM213300e);
        }
        if (c67946p.f271714j == 0) {
            z14 = 1;
            while (true) {
                int i17 = this.f271611C;
                int i18 = this.f271610B;
                if (i17 >= i18) {
                    break;
                }
                this.f271611C += interfaceC6086n0.m27026d(interfaceC6093r, i18 - i17, false);
            }
        } else {
            byte[] bArrM19408e = this.f271624g.m19408e();
            bArrM19408e[0] = 0;
            bArrM19408e[1] = 0;
            bArrM19408e[2] = 0;
            int i19 = c67946p.f271714j;
            int i24 = i19 + 1;
            int i25 = 4 - i19;
            while (this.f271611C < this.f271610B) {
                int i26 = this.f271612D;
                if (i26 == 0) {
                    interfaceC6093r.readFully(bArrM19408e, i25, i24);
                    this.f271624g.m19401U(0);
                    int iM19420q = this.f271624g.m19420q();
                    if (iM19420q < i16) {
                        throw ParserException.m18851a("Invalid NAL length", th4);
                    }
                    this.f271612D = iM19420q - 1;
                    this.f271623f.m19401U(0);
                    interfaceC6086n0.m27025b(this.f271623f, i15);
                    interfaceC6086n0.m27025b(this.f271624g, i16);
                    this.f271613E = (this.f271616H.length <= 0 || !C31361a.m93439g(c67946p.f271710f.f22776l, bArrM19408e[i15])) ? 0 : i16;
                    this.f271611C += 5;
                    this.f271610B += i25;
                } else {
                    if (this.f271613E) {
                        this.f271625h.m19397Q(i26);
                        interfaceC6093r.readFully(this.f271625h.m19408e(), 0, this.f271612D);
                        interfaceC6086n0.m27025b(this.f271625h, this.f271612D);
                        iM27026d = this.f271612D;
                        int iM93449q = C31361a.m93449q(this.f271625h.m19408e(), this.f271625h.m19410g());
                        i14 = i16;
                        this.f271625h.m19401U("video/hevc".equals(c67946p.f271710f.f22776l) ? 1 : 0);
                        this.f271625h.m19400T(iM93449q);
                        C6069f.m26955a(jM213300e, this.f271625h, this.f271616H);
                    } else {
                        i14 = i16;
                        iM27026d = interfaceC6086n0.m27026d(interfaceC6093r, i26, false);
                    }
                    this.f271611C += iM27026d;
                    this.f271612D -= iM27026d;
                    i16 = i14;
                    th4 = null;
                    i15 = 4;
                }
            }
            z14 = i16;
        }
        int iM213298c = bVarM213276k.m213298c();
        C67947q c67947qM213302g = bVarM213276k.m213302g();
        interfaceC6086n0.mo21329e(jM213300e, iM213298c, this.f271610B, 0, c67947qM213302g != null ? c67947qM213302g.f271718c : null);
        m213295t(jM213300e);
        if (!bVarM213276k.m213303h()) {
            this.f271609A = null;
        }
        this.f271634q = 3;
        return z14;
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: a */
    public void mo21118a(long j14, long j15) {
        int size = this.f271622e.size();
        for (int i14 = 0; i14 < size; i14++) {
            this.f271622e.valueAt(i14).m213306k();
        }
        this.f271632o.clear();
        this.f271640w = 0;
        this.f271641x = j15;
        this.f271631n.clear();
        m213274h();
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: b */
    public void mo21119b(InterfaceC6095s interfaceC6095s) {
        this.f271614F = (this.f271619b & 32) == 0 ? new C77311t(interfaceC6095s, this.f271618a) : interfaceC6095s;
        m213274h();
        m213288l();
        C67946p c67946p = this.f271620c;
        if (c67946p != null) {
            this.f271622e.put(0, new b(interfaceC6095s.mo21255m(0, c67946p.f271706b), new C67949s(this.f271620c, new long[0], new int[0], 0, new long[0], new int[0], 0L), new C67933c(0, 0, 0, 0)));
            this.f271614F.mo21254k();
        }
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: e */
    public int mo21120e(InterfaceC6093r interfaceC6093r, C6076i0 c6076i0) throws IOException {
        while (true) {
            int i14 = this.f271634q;
            if (i14 != 0) {
                if (i14 == 1) {
                    m213284L(interfaceC6093r);
                } else if (i14 == 2) {
                    m213285M(interfaceC6093r);
                } else if (m213286N(interfaceC6093r)) {
                    return 0;
                }
            } else if (!m213269K(interfaceC6093r)) {
                return -1;
            }
        }
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: g */
    public boolean mo21121g(InterfaceC6093r interfaceC6093r) throws IOException {
        return C67945o.m213361b(interfaceC6093r);
    }

    /* renamed from: i */
    public final C67933c m213287i(SparseArray<C67933c> sparseArray, int i14) {
        return sparseArray.size() == 1 ? sparseArray.valueAt(0) : (C67933c) C4176a.m19074e(sparseArray.get(i14));
    }

    /* renamed from: l */
    public final void m213288l() {
        int i14;
        InterfaceC6086n0[] interfaceC6086n0Arr = new InterfaceC6086n0[2];
        this.f271615G = interfaceC6086n0Arr;
        InterfaceC6086n0 interfaceC6086n0 = this.f271633p;
        int i15 = 0;
        if (interfaceC6086n0 != null) {
            interfaceC6086n0Arr[0] = interfaceC6086n0;
            i14 = 1;
        } else {
            i14 = 0;
        }
        int i16 = 100;
        if ((this.f271619b & 4) != 0) {
            interfaceC6086n0Arr[i14] = this.f271614F.mo21255m(100, 5);
            i16 = 101;
            i14++;
        }
        InterfaceC6086n0[] interfaceC6086n0Arr2 = (InterfaceC6086n0[]) C4197k0.m19229W0(this.f271615G, i14);
        this.f271615G = interfaceC6086n0Arr2;
        for (InterfaceC6086n0 interfaceC6086n02 : interfaceC6086n0Arr2) {
            interfaceC6086n02.mo21330f(f271608L);
        }
        this.f271616H = new InterfaceC6086n0[this.f271621d.size()];
        while (i15 < this.f271616H.length) {
            InterfaceC6086n0 interfaceC6086n0Mo21255m = this.f271614F.mo21255m(i16, 3);
            interfaceC6086n0Mo21255m.mo21330f(this.f271621d.get(i15));
            this.f271616H[i15] = interfaceC6086n0Mo21255m;
            i15++;
            i16++;
        }
    }

    /* renamed from: o */
    public final void m213290o(AbstractC67931a.a aVar) throws ParserException {
        int i14 = aVar.f271561a;
        if (i14 == 1836019574) {
            m213294s(aVar);
        } else if (i14 == 1836019558) {
            m213293r(aVar);
        } else {
            if (this.f271631n.isEmpty()) {
                return;
            }
            this.f271631n.peek().m213211d(aVar);
        }
    }

    /* renamed from: p */
    public final void m213291p(C4212y c4212y) {
        String str;
        String str2;
        long jM19247d1;
        long jM19247d12;
        long jM19390J;
        long jM19132a;
        if (this.f271615G.length == 0) {
            return;
        }
        c4212y.m19401U(8);
        int iM213210c = AbstractC67931a.m213210c(c4212y.m19420q());
        if (iM213210c == 0) {
            str = (String) C4176a.m19074e(c4212y.m19382B());
            str2 = (String) C4176a.m19074e(c4212y.m19382B());
            long jM19390J2 = c4212y.m19390J();
            jM19247d1 = C4197k0.m19247d1(c4212y.m19390J(), 1000000L, jM19390J2);
            long j14 = this.f271643z;
            long j15 = j14 != -9223372036854775807L ? j14 + jM19247d1 : -9223372036854775807L;
            jM19247d12 = C4197k0.m19247d1(c4212y.m19390J(), 1000L, jM19390J2);
            jM19390J = c4212y.m19390J();
            jM19132a = j15;
        } else {
            if (iM213210c != 1) {
                C4203p.m19342h("FragmentedMp4Extractor", "Skipping unsupported emsg version: " + iM213210c);
                return;
            }
            long jM19390J3 = c4212y.m19390J();
            jM19132a = C4197k0.m19247d1(c4212y.m19393M(), 1000000L, jM19390J3);
            long jM19247d13 = C4197k0.m19247d1(c4212y.m19390J(), 1000L, jM19390J3);
            long jM19390J4 = c4212y.m19390J();
            str = (String) C4176a.m19074e(c4212y.m19382B());
            str2 = (String) C4176a.m19074e(c4212y.m19382B());
            jM19247d12 = jM19247d13;
            jM19390J = jM19390J4;
            jM19247d1 = -9223372036854775807L;
        }
        String str3 = str;
        String str4 = str2;
        byte[] bArr = new byte[c4212y.m19404a()];
        c4212y.m19415l(bArr, 0, c4212y.m19404a());
        C4212y c4212y2 = new C4212y(this.f271629l.m135800a(new EventMessage(str3, str4, jM19247d12, jM19390J, bArr)));
        int iM19404a = c4212y2.m19404a();
        for (InterfaceC6086n0 interfaceC6086n0 : this.f271615G) {
            c4212y2.m19401U(0);
            interfaceC6086n0.m27025b(c4212y2, iM19404a);
        }
        if (jM19132a == -9223372036854775807L) {
            this.f271632o.addLast(new a(jM19247d1, true, iM19404a));
            this.f271640w += iM19404a;
            return;
        }
        if (!this.f271632o.isEmpty()) {
            this.f271632o.addLast(new a(jM19132a, false, iM19404a));
            this.f271640w += iM19404a;
            return;
        }
        C4185e0 c4185e0 = this.f271628k;
        if (c4185e0 != null && !c4185e0.m19138g()) {
            this.f271632o.addLast(new a(jM19132a, false, iM19404a));
            this.f271640w += iM19404a;
            return;
        }
        C4185e0 c4185e02 = this.f271628k;
        if (c4185e02 != null) {
            jM19132a = c4185e02.m19132a(jM19132a);
        }
        long j16 = jM19132a;
        for (InterfaceC6086n0 interfaceC6086n02 : this.f271615G) {
            interfaceC6086n02.mo21329e(j16, 1, iM19404a, 0, null);
        }
    }

    /* renamed from: q */
    public final void m213292q(AbstractC67931a.b bVar, long j14) throws ParserException {
        if (!this.f271631n.isEmpty()) {
            this.f271631n.peek().m213212e(bVar);
            return;
        }
        int i14 = bVar.f271561a;
        if (i14 != 1936286840) {
            if (i14 == 1701671783) {
                m213291p(bVar.f271565b);
            }
        } else {
            Pair<Long, C6071g> pairM213260B = m213260B(bVar.f271565b, j14);
            this.f271643z = ((Long) pairM213260B.first).longValue();
            this.f271614F.mo21244a((InterfaceC6078j0) pairM213260B.second);
            this.f271617I = true;
        }
    }

    /* renamed from: r */
    public final void m213293r(AbstractC67931a.a aVar) throws ParserException {
        m213279v(aVar, this.f271622e, this.f271620c != null, this.f271619b, this.f271626i);
        DrmInitData drmInitDataM213275j = m213275j(aVar.f271563c);
        if (drmInitDataM213275j != null) {
            int size = this.f271622e.size();
            for (int i14 = 0; i14 < size; i14++) {
                this.f271622e.valueAt(i14).m213309n(drmInitDataM213275j);
            }
        }
        if (this.f271641x != -9223372036854775807L) {
            int size2 = this.f271622e.size();
            for (int i15 = 0; i15 < size2; i15++) {
                this.f271622e.valueAt(i15).m213307l(this.f271641x);
            }
            this.f271641x = -9223372036854775807L;
        }
    }

    /* renamed from: s */
    public final void m213294s(AbstractC67931a.a aVar) throws ParserException {
        int i14 = 0;
        C4176a.m19077h(this.f271620c == null, "Unexpected moov box.");
        DrmInitData drmInitDataM213275j = m213275j(aVar.f271563c);
        AbstractC67931a.a aVar2 = (AbstractC67931a.a) C4176a.m19074e(aVar.m213213f(1836475768));
        SparseArray<C67933c> sparseArray = new SparseArray<>();
        int size = aVar2.f271563c.size();
        long jM213278u = -9223372036854775807L;
        for (int i15 = 0; i15 < size; i15++) {
            AbstractC67931a.b bVar = aVar2.f271563c.get(i15);
            int i16 = bVar.f271561a;
            if (i16 == 1953654136) {
                Pair<Integer, C67933c> pairM213264F = m213264F(bVar.f271565b);
                sparseArray.put(((Integer) pairM213264F.first).intValue(), (C67933c) pairM213264F.second);
            } else if (i16 == 1835362404) {
                jM213278u = m213278u(bVar.f271565b);
            }
        }
        List<C67949s> listM213216B = C67932b.m213216B(aVar, new C6064c0(), jM213278u, drmInitDataM213275j, (this.f271619b & 16) != 0, false, new InterfaceC52600h() { // from class: s6.f
            @Override // mm3.InterfaceC52600h
            public final Object apply(Object obj) {
                return this.f271605d.m213289n((C67946p) obj);
            }
        });
        int size2 = listM213216B.size();
        if (this.f271622e.size() != 0) {
            C4176a.m19076g(this.f271622e.size() == size2);
            while (i14 < size2) {
                C67949s c67949s = listM213216B.get(i14);
                C67946p c67946p = c67949s.f271739a;
                this.f271622e.get(c67946p.f271705a).m213305j(c67949s, m213287i(sparseArray, c67946p.f271705a));
                i14++;
            }
            return;
        }
        while (i14 < size2) {
            C67949s c67949s2 = listM213216B.get(i14);
            C67946p c67946p2 = c67949s2.f271739a;
            this.f271622e.put(c67946p2.f271705a, new b(this.f271614F.mo21255m(i14, c67946p2.f271706b), c67949s2, m213287i(sparseArray, c67946p2.f271705a)));
            this.f271642y = Math.max(this.f271642y, c67946p2.f271709e);
            i14++;
        }
        this.f271614F.mo21254k();
    }

    /* renamed from: t */
    public final void m213295t(long j14) {
        while (!this.f271632o.isEmpty()) {
            a aVarRemoveFirst = this.f271632o.removeFirst();
            this.f271640w -= aVarRemoveFirst.f271646c;
            long jM19132a = aVarRemoveFirst.f271644a;
            if (aVarRemoveFirst.f271645b) {
                jM19132a += j14;
            }
            C4185e0 c4185e0 = this.f271628k;
            if (c4185e0 != null) {
                jM19132a = c4185e0.m19132a(jM19132a);
            }
            long j15 = jM19132a;
            for (InterfaceC6086n0 interfaceC6086n0 : this.f271615G) {
                interfaceC6086n0.mo21329e(j15, 1, aVarRemoveFirst.f271646c, this.f271640w, null);
            }
        }
    }

    public C67937g(InterfaceC77309r.a aVar, int i14, C4185e0 c4185e0, C67946p c67946p, List<C4165a> list, InterfaceC6086n0 interfaceC6086n0) {
        this.f271618a = aVar;
        this.f271619b = i14;
        this.f271628k = c4185e0;
        this.f271620c = c67946p;
        this.f271621d = Collections.unmodifiableList(list);
        this.f271633p = interfaceC6086n0;
        this.f271629l = new C43069b();
        this.f271630m = new C4212y(16);
        this.f271623f = new C4212y(C31361a.f117454a);
        this.f271624g = new C4212y(5);
        this.f271625h = new C4212y();
        byte[] bArr = new byte[16];
        this.f271626i = bArr;
        this.f271627j = new C4212y(bArr);
        this.f271631n = new ArrayDeque<>();
        this.f271632o = new ArrayDeque<>();
        this.f271622e = new SparseArray<>();
        this.f271642y = -9223372036854775807L;
        this.f271641x = -9223372036854775807L;
        this.f271643z = -9223372036854775807L;
        this.f271614F = InterfaceC6095s.f31911h0;
        this.f271615G = new InterfaceC6086n0[0];
        this.f271616H = new InterfaceC6086n0[0];
    }

    @Override // p037b6.InterfaceC6091q
    public void release() {
    }

    /* renamed from: n */
    public C67946p m213289n(C67946p c67946p) {
        return c67946p;
    }
}
