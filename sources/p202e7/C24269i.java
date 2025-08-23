package p202e7;

import androidx.media3.common.C4165a;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import androidx.media3.common.util.C4211x;
import androidx.media3.common.util.C4212y;
import java.util.Arrays;
import java.util.Collections;
import p037b6.C6059a;
import p037b6.C6089p;
import p037b6.InterfaceC6086n0;
import p037b6.InterfaceC6095s;
import p202e7.InterfaceC24270i0;

/* compiled from: AdtsReader.java */
/* renamed from: e7.i */
/* loaded from: classes12.dex */
public final class C24269i implements InterfaceC24276m {

    /* renamed from: w */
    public static final byte[] f85895w = {73, 68, 51};

    /* renamed from: a */
    public final boolean f85896a;

    /* renamed from: b */
    public final C4211x f85897b;

    /* renamed from: c */
    public final C4212y f85898c;

    /* renamed from: d */
    public final String f85899d;

    /* renamed from: e */
    public final int f85900e;

    /* renamed from: f */
    public String f85901f;

    /* renamed from: g */
    public InterfaceC6086n0 f85902g;

    /* renamed from: h */
    public InterfaceC6086n0 f85903h;

    /* renamed from: i */
    public int f85904i;

    /* renamed from: j */
    public int f85905j;

    /* renamed from: k */
    public int f85906k;

    /* renamed from: l */
    public boolean f85907l;

    /* renamed from: m */
    public boolean f85908m;

    /* renamed from: n */
    public int f85909n;

    /* renamed from: o */
    public int f85910o;

    /* renamed from: p */
    public int f85911p;

    /* renamed from: q */
    public boolean f85912q;

    /* renamed from: r */
    public long f85913r;

    /* renamed from: s */
    public int f85914s;

    /* renamed from: t */
    public long f85915t;

    /* renamed from: u */
    public InterfaceC6086n0 f85916u;

    /* renamed from: v */
    public long f85917v;

    public C24269i(boolean z14) {
        this(z14, null, 0);
    }

    /* renamed from: i */
    private boolean m71582i(C4212y c4212y, byte[] bArr, int i14) {
        int iMin = Math.min(c4212y.m19404a(), i14 - this.f85905j);
        c4212y.m19415l(bArr, this.f85905j, iMin);
        int i15 = this.f85905j + iMin;
        this.f85905j = i15;
        return i15 == i14;
    }

    /* renamed from: m */
    public static boolean m71583m(int i14) {
        return (i14 & 65526) == 65520;
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: a */
    public void mo71527a(C4212y c4212y) throws ParserException {
        m71584f();
        while (c4212y.m19404a() > 0) {
            int i14 = this.f85904i;
            if (i14 == 0) {
                m71587j(c4212y);
            } else if (i14 == 1) {
                m71585g(c4212y);
            } else if (i14 != 2) {
                if (i14 == 3) {
                    if (m71582i(c4212y, this.f85897b.f23068a, this.f85907l ? 7 : 5)) {
                        m71590n();
                    }
                } else {
                    if (i14 != 4) {
                        throw new IllegalStateException();
                    }
                    m71592p(c4212y);
                }
            } else if (m71582i(c4212y, this.f85898c.m19408e(), 10)) {
                m71591o();
            }
        }
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: b */
    public void mo71528b() {
        this.f85915t = -9223372036854775807L;
        m71593q();
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: c */
    public void mo71529c(InterfaceC6095s interfaceC6095s, InterfaceC24270i0.d dVar) {
        dVar.m71603a();
        this.f85901f = dVar.m71604b();
        InterfaceC6086n0 interfaceC6086n0Mo21255m = interfaceC6095s.mo21255m(dVar.m71605c(), 1);
        this.f85902g = interfaceC6086n0Mo21255m;
        this.f85916u = interfaceC6086n0Mo21255m;
        if (!this.f85896a) {
            this.f85903h = new C6089p();
            return;
        }
        dVar.m71603a();
        InterfaceC6086n0 interfaceC6086n0Mo21255m2 = interfaceC6095s.mo21255m(dVar.m71605c(), 5);
        this.f85903h = interfaceC6086n0Mo21255m2;
        interfaceC6086n0Mo21255m2.mo21330f(new C4165a.b().m18919W(dVar.m71604b()).m18931i0("application/id3").m18904H());
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: d */
    public void mo71530d(long j14, int i14) {
        this.f85915t = j14;
    }

    /* renamed from: f */
    public final void m71584f() {
        C4176a.m19074e(this.f85902g);
        C4197k0.m19260i(this.f85916u);
        C4197k0.m19260i(this.f85903h);
    }

    /* renamed from: g */
    public final void m71585g(C4212y c4212y) {
        if (c4212y.m19404a() == 0) {
            return;
        }
        this.f85897b.f23068a[0] = c4212y.m19408e()[c4212y.m19409f()];
        this.f85897b.m19377p(2);
        int iM19369h = this.f85897b.m19369h(4);
        int i14 = this.f85910o;
        if (i14 != -1 && iM19369h != i14) {
            m71593q();
            return;
        }
        if (!this.f85908m) {
            this.f85908m = true;
            this.f85909n = this.f85911p;
            this.f85910o = iM19369h;
        }
        m71596t();
    }

    /* renamed from: h */
    public final boolean m71586h(C4212y c4212y, int i14) {
        c4212y.m19401U(i14 + 1);
        if (!m71599w(c4212y, this.f85897b.f23068a, 1)) {
            return false;
        }
        this.f85897b.m19377p(4);
        int iM19369h = this.f85897b.m19369h(1);
        int i15 = this.f85909n;
        if (i15 != -1 && iM19369h != i15) {
            return false;
        }
        if (this.f85910o != -1) {
            if (!m71599w(c4212y, this.f85897b.f23068a, 1)) {
                return true;
            }
            this.f85897b.m19377p(2);
            if (this.f85897b.m19369h(4) != this.f85910o) {
                return false;
            }
            c4212y.m19401U(i14 + 2);
        }
        if (!m71599w(c4212y, this.f85897b.f23068a, 4)) {
            return true;
        }
        this.f85897b.m19377p(14);
        int iM19369h2 = this.f85897b.m19369h(13);
        if (iM19369h2 < 7) {
            return false;
        }
        byte[] bArrM19408e = c4212y.m19408e();
        int iM19410g = c4212y.m19410g();
        int i16 = i14 + iM19369h2;
        if (i16 >= iM19410g) {
            return true;
        }
        byte b14 = bArrM19408e[i16];
        if (b14 == -1) {
            int i17 = i16 + 1;
            if (i17 == iM19410g) {
                return true;
            }
            return m71589l((byte) -1, bArrM19408e[i17]) && ((bArrM19408e[i17] & 8) >> 3) == iM19369h;
        }
        if (b14 != 73) {
            return false;
        }
        int i18 = i16 + 1;
        if (i18 == iM19410g) {
            return true;
        }
        if (bArrM19408e[i18] != 68) {
            return false;
        }
        int i19 = i16 + 2;
        return i19 == iM19410g || bArrM19408e[i19] == 51;
    }

    /* renamed from: j */
    public final void m71587j(C4212y c4212y) {
        byte[] bArrM19408e = c4212y.m19408e();
        int iM19409f = c4212y.m19409f();
        int iM19410g = c4212y.m19410g();
        while (iM19409f < iM19410g) {
            int i14 = iM19409f + 1;
            byte b14 = bArrM19408e[iM19409f];
            int i15 = b14 & 255;
            if (this.f85906k == 512 && m71589l((byte) -1, (byte) i15) && (this.f85908m || m71586h(c4212y, iM19409f - 1))) {
                this.f85911p = (b14 & 8) >> 3;
                this.f85907l = (b14 & 1) == 0;
                if (this.f85908m) {
                    m71596t();
                } else {
                    m71594r();
                }
                c4212y.m19401U(i14);
                return;
            }
            int i16 = this.f85906k;
            int i17 = i15 | i16;
            if (i17 == 329) {
                this.f85906k = 768;
            } else if (i17 == 511) {
                this.f85906k = 512;
            } else if (i17 == 836) {
                this.f85906k = 1024;
            } else if (i17 == 1075) {
                m71597u();
                c4212y.m19401U(i14);
                return;
            } else if (i16 != 256) {
                this.f85906k = 256;
            }
            iM19409f = i14;
        }
        c4212y.m19401U(iM19409f);
    }

    /* renamed from: k */
    public long m71588k() {
        return this.f85913r;
    }

    /* renamed from: l */
    public final boolean m71589l(byte b14, byte b15) {
        return m71583m(((b14 & 255) << 8) | (b15 & 255));
    }

    /* renamed from: n */
    public final void m71590n() throws ParserException {
        this.f85897b.m19377p(0);
        if (this.f85912q) {
            this.f85897b.m19379r(10);
        } else {
            int i14 = 2;
            int iM19369h = this.f85897b.m19369h(2) + 1;
            if (iM19369h != 2) {
                C4203p.m19342h("AdtsReader", "Detected audio object type: " + iM19369h + ", but assuming AAC LC.");
            } else {
                i14 = iM19369h;
            }
            this.f85897b.m19379r(5);
            byte[] bArrM26874a = C6059a.m26874a(i14, this.f85910o, this.f85897b.m19369h(3));
            C6059a.b bVarM26878e = C6059a.m26878e(bArrM26874a);
            C4165a c4165aM18904H = new C4165a.b().m18919W(this.f85901f).m18931i0("audio/mp4a-latm").m18908L(bVarM26878e.f31712c).m18907K(bVarM26878e.f31711b).m18932j0(bVarM26878e.f31710a).m18920X(Collections.singletonList(bArrM26874a)).m18922Z(this.f85899d).m18929g0(this.f85900e).m18904H();
            this.f85913r = 1024000000 / c4165aM18904H.f22790z;
            this.f85902g.mo21330f(c4165aM18904H);
            this.f85912q = true;
        }
        this.f85897b.m19379r(4);
        int iM19369h2 = this.f85897b.m19369h(13);
        int i15 = iM19369h2 - 7;
        if (this.f85907l) {
            i15 = iM19369h2 - 9;
        }
        m71598v(this.f85902g, this.f85913r, 0, i15);
    }

    /* renamed from: o */
    public final void m71591o() {
        this.f85903h.m27025b(this.f85898c, 10);
        this.f85898c.m19401U(6);
        m71598v(this.f85903h, 0L, 10, this.f85898c.m19387G() + 10);
    }

    /* renamed from: p */
    public final void m71592p(C4212y c4212y) {
        int iMin = Math.min(c4212y.m19404a(), this.f85914s - this.f85905j);
        this.f85916u.m27025b(c4212y, iMin);
        int i14 = this.f85905j + iMin;
        this.f85905j = i14;
        if (i14 == this.f85914s) {
            C4176a.m19076g(this.f85915t != -9223372036854775807L);
            this.f85916u.mo21329e(this.f85915t, 1, this.f85914s, 0, null);
            this.f85915t += this.f85917v;
            m71595s();
        }
    }

    /* renamed from: q */
    public final void m71593q() {
        this.f85908m = false;
        m71595s();
    }

    /* renamed from: r */
    public final void m71594r() {
        this.f85904i = 1;
        this.f85905j = 0;
    }

    /* renamed from: s */
    public final void m71595s() {
        this.f85904i = 0;
        this.f85905j = 0;
        this.f85906k = 256;
    }

    /* renamed from: t */
    public final void m71596t() {
        this.f85904i = 3;
        this.f85905j = 0;
    }

    /* renamed from: u */
    public final void m71597u() {
        this.f85904i = 2;
        this.f85905j = f85895w.length;
        this.f85914s = 0;
        this.f85898c.m19401U(0);
    }

    /* renamed from: v */
    public final void m71598v(InterfaceC6086n0 interfaceC6086n0, long j14, int i14, int i15) {
        this.f85904i = 4;
        this.f85905j = i14;
        this.f85916u = interfaceC6086n0;
        this.f85917v = j14;
        this.f85914s = i15;
    }

    /* renamed from: w */
    public final boolean m71599w(C4212y c4212y, byte[] bArr, int i14) {
        if (c4212y.m19404a() < i14) {
            return false;
        }
        c4212y.m19415l(bArr, 0, i14);
        return true;
    }

    public C24269i(boolean z14, String str, int i14) {
        this.f85897b = new C4211x(new byte[7]);
        this.f85898c = new C4212y(Arrays.copyOf(f85895w, 10));
        m71595s();
        this.f85909n = -1;
        this.f85910o = -1;
        this.f85913r = -9223372036854775807L;
        this.f85915t = -9223372036854775807L;
        this.f85896a = z14;
        this.f85899d = str;
        this.f85900e = i14;
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: e */
    public void mo71531e(boolean z14) {
    }
}
