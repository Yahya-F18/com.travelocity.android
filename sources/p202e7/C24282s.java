package p202e7;

import androidx.media3.common.C4165a;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4211x;
import androidx.media3.common.util.C4212y;
import java.util.Collections;
import p037b6.C6059a;
import p037b6.InterfaceC6086n0;
import p037b6.InterfaceC6095s;
import p202e7.InterfaceC24270i0;

/* compiled from: LatmReader.java */
/* renamed from: e7.s */
/* loaded from: classes12.dex */
public final class C24282s implements InterfaceC24276m {

    /* renamed from: a */
    public final String f86088a;

    /* renamed from: b */
    public final int f86089b;

    /* renamed from: c */
    public final C4212y f86090c;

    /* renamed from: d */
    public final C4211x f86091d;

    /* renamed from: e */
    public InterfaceC6086n0 f86092e;

    /* renamed from: f */
    public String f86093f;

    /* renamed from: g */
    public C4165a f86094g;

    /* renamed from: h */
    public int f86095h;

    /* renamed from: i */
    public int f86096i;

    /* renamed from: j */
    public int f86097j;

    /* renamed from: k */
    public int f86098k;

    /* renamed from: l */
    public long f86099l;

    /* renamed from: m */
    public boolean f86100m;

    /* renamed from: n */
    public int f86101n;

    /* renamed from: o */
    public int f86102o;

    /* renamed from: p */
    public int f86103p;

    /* renamed from: q */
    public boolean f86104q;

    /* renamed from: r */
    public long f86105r;

    /* renamed from: s */
    public int f86106s;

    /* renamed from: t */
    public long f86107t;

    /* renamed from: u */
    public int f86108u;

    /* renamed from: v */
    public String f86109v;

    public C24282s(String str, int i14) {
        this.f86088a = str;
        this.f86089b = i14;
        C4212y c4212y = new C4212y(1024);
        this.f86090c = c4212y;
        this.f86091d = new C4211x(c4212y.m19408e());
        this.f86099l = -9223372036854775807L;
    }

    /* renamed from: f */
    public static long m71668f(C4211x c4211x) {
        return c4211x.m19369h((c4211x.m19369h(2) + 1) * 8);
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: a */
    public void mo71527a(C4212y c4212y) throws ParserException {
        C4176a.m19078i(this.f86092e);
        while (c4212y.m19404a() > 0) {
            int i14 = this.f86095h;
            if (i14 != 0) {
                if (i14 == 1) {
                    int iM19388H = c4212y.m19388H();
                    if ((iM19388H & 224) == 224) {
                        this.f86098k = iM19388H;
                        this.f86095h = 2;
                    } else if (iM19388H != 86) {
                        this.f86095h = 0;
                    }
                } else if (i14 == 2) {
                    int iM19388H2 = ((this.f86098k & (-225)) << 8) | c4212y.m19388H();
                    this.f86097j = iM19388H2;
                    if (iM19388H2 > this.f86090c.m19408e().length) {
                        m71675m(this.f86097j);
                    }
                    this.f86096i = 0;
                    this.f86095h = 3;
                } else {
                    if (i14 != 3) {
                        throw new IllegalStateException();
                    }
                    int iMin = Math.min(c4212y.m19404a(), this.f86097j - this.f86096i);
                    c4212y.m19415l(this.f86091d.f23068a, this.f86096i, iMin);
                    int i15 = this.f86096i + iMin;
                    this.f86096i = i15;
                    if (i15 == this.f86097j) {
                        this.f86091d.m19377p(0);
                        m71669g(this.f86091d);
                        this.f86095h = 0;
                    }
                }
            } else if (c4212y.m19388H() == 86) {
                this.f86095h = 1;
            }
        }
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: b */
    public void mo71528b() {
        this.f86095h = 0;
        this.f86099l = -9223372036854775807L;
        this.f86100m = false;
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: c */
    public void mo71529c(InterfaceC6095s interfaceC6095s, InterfaceC24270i0.d dVar) {
        dVar.m71603a();
        this.f86092e = interfaceC6095s.mo21255m(dVar.m71605c(), 1);
        this.f86093f = dVar.m71604b();
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: d */
    public void mo71530d(long j14, int i14) {
        this.f86099l = j14;
    }

    /* renamed from: g */
    public final void m71669g(C4211x c4211x) throws ParserException {
        if (!c4211x.m19368g()) {
            this.f86100m = true;
            m71674l(c4211x);
        } else if (!this.f86100m) {
            return;
        }
        if (this.f86101n != 0) {
            throw ParserException.m18851a(null, null);
        }
        if (this.f86102o != 0) {
            throw ParserException.m18851a(null, null);
        }
        m71673k(c4211x, m71672j(c4211x));
        if (this.f86104q) {
            c4211x.m19379r((int) this.f86105r);
        }
    }

    /* renamed from: h */
    public final int m71670h(C4211x c4211x) throws ParserException {
        int iM19363b = c4211x.m19363b();
        C6059a.b bVarM26877d = C6059a.m26877d(c4211x, true);
        this.f86109v = bVarM26877d.f31712c;
        this.f86106s = bVarM26877d.f31710a;
        this.f86108u = bVarM26877d.f31711b;
        return iM19363b - c4211x.m19363b();
    }

    /* renamed from: i */
    public final void m71671i(C4211x c4211x) {
        int iM19369h = c4211x.m19369h(3);
        this.f86103p = iM19369h;
        if (iM19369h == 0) {
            c4211x.m19379r(8);
            return;
        }
        if (iM19369h == 1) {
            c4211x.m19379r(9);
            return;
        }
        if (iM19369h == 3 || iM19369h == 4 || iM19369h == 5) {
            c4211x.m19379r(6);
        } else {
            if (iM19369h != 6 && iM19369h != 7) {
                throw new IllegalStateException();
            }
            c4211x.m19379r(1);
        }
    }

    /* renamed from: j */
    public final int m71672j(C4211x c4211x) throws ParserException {
        int iM19369h;
        if (this.f86103p != 0) {
            throw ParserException.m18851a(null, null);
        }
        int i14 = 0;
        do {
            iM19369h = c4211x.m19369h(8);
            i14 += iM19369h;
        } while (iM19369h == 255);
        return i14;
    }

    /* renamed from: k */
    public final void m71673k(C4211x c4211x, int i14) {
        int iM19366e = c4211x.m19366e();
        if ((iM19366e & 7) == 0) {
            this.f86090c.m19401U(iM19366e >> 3);
        } else {
            c4211x.m19370i(this.f86090c.m19408e(), 0, i14 * 8);
            this.f86090c.m19401U(0);
        }
        this.f86092e.m27025b(this.f86090c, i14);
        C4176a.m19076g(this.f86099l != -9223372036854775807L);
        this.f86092e.mo21329e(this.f86099l, 1, i14, 0, null);
        this.f86099l += this.f86107t;
    }

    /* renamed from: l */
    public final void m71674l(C4211x c4211x) throws ParserException {
        boolean zM19368g;
        int iM19369h = c4211x.m19369h(1);
        int iM19369h2 = iM19369h == 1 ? c4211x.m19369h(1) : 0;
        this.f86101n = iM19369h2;
        if (iM19369h2 != 0) {
            throw ParserException.m18851a(null, null);
        }
        if (iM19369h == 1) {
            m71668f(c4211x);
        }
        if (!c4211x.m19368g()) {
            throw ParserException.m18851a(null, null);
        }
        this.f86102o = c4211x.m19369h(6);
        int iM19369h3 = c4211x.m19369h(4);
        int iM19369h4 = c4211x.m19369h(3);
        if (iM19369h3 != 0 || iM19369h4 != 0) {
            throw ParserException.m18851a(null, null);
        }
        if (iM19369h == 0) {
            int iM19366e = c4211x.m19366e();
            int iM71670h = m71670h(c4211x);
            c4211x.m19377p(iM19366e);
            byte[] bArr = new byte[(iM71670h + 7) / 8];
            c4211x.m19370i(bArr, 0, iM71670h);
            C4165a c4165aM18904H = new C4165a.b().m18919W(this.f86093f).m18931i0("audio/mp4a-latm").m18908L(this.f86109v).m18907K(this.f86108u).m18932j0(this.f86106s).m18920X(Collections.singletonList(bArr)).m18922Z(this.f86088a).m18929g0(this.f86089b).m18904H();
            if (!c4165aM18904H.equals(this.f86094g)) {
                this.f86094g = c4165aM18904H;
                this.f86107t = 1024000000 / c4165aM18904H.f22790z;
                this.f86092e.mo21330f(c4165aM18904H);
            }
        } else {
            c4211x.m19379r(((int) m71668f(c4211x)) - m71670h(c4211x));
        }
        m71671i(c4211x);
        boolean zM19368g2 = c4211x.m19368g();
        this.f86104q = zM19368g2;
        this.f86105r = 0L;
        if (zM19368g2) {
            if (iM19369h == 1) {
                this.f86105r = m71668f(c4211x);
            } else {
                do {
                    zM19368g = c4211x.m19368g();
                    this.f86105r = (this.f86105r << 8) + c4211x.m19369h(8);
                } while (zM19368g);
            }
        }
        if (c4211x.m19368g()) {
            c4211x.m19379r(8);
        }
    }

    /* renamed from: m */
    public final void m71675m(int i14) {
        this.f86090c.m19397Q(i14);
        this.f86091d.m19375n(this.f86090c.m19408e());
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: e */
    public void mo71531e(boolean z14) {
    }
}
