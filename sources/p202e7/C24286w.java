package p202e7;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4185e0;
import androidx.media3.common.util.C4203p;
import androidx.media3.common.util.C4211x;
import androidx.media3.common.util.C4212y;
import p037b6.InterfaceC6095s;
import p202e7.InterfaceC24270i0;

/* compiled from: PesReader.java */
/* renamed from: e7.w */
/* loaded from: classes12.dex */
public final class C24286w implements InterfaceC24270i0 {

    /* renamed from: a */
    public final InterfaceC24276m f86131a;

    /* renamed from: b */
    public final C4211x f86132b = new C4211x(new byte[10]);

    /* renamed from: c */
    public int f86133c = 0;

    /* renamed from: d */
    public int f86134d;

    /* renamed from: e */
    public C4185e0 f86135e;

    /* renamed from: f */
    public boolean f86136f;

    /* renamed from: g */
    public boolean f86137g;

    /* renamed from: h */
    public boolean f86138h;

    /* renamed from: i */
    public int f86139i;

    /* renamed from: j */
    public int f86140j;

    /* renamed from: k */
    public boolean f86141k;

    /* renamed from: l */
    public long f86142l;

    public C24286w(InterfaceC24276m interfaceC24276m) {
        this.f86131a = interfaceC24276m;
    }

    @Override // p202e7.InterfaceC24270i0
    /* renamed from: a */
    public final void mo71535a(C4212y c4212y, int i14) throws ParserException {
        C4176a.m19078i(this.f86135e);
        if ((i14 & 1) != 0) {
            int i15 = this.f86133c;
            if (i15 != 0 && i15 != 1) {
                if (i15 == 2) {
                    C4203p.m19342h("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (i15 != 3) {
                        throw new IllegalStateException();
                    }
                    if (this.f86140j != -1) {
                        C4203p.m19342h("PesReader", "Unexpected start indicator: expected " + this.f86140j + " more bytes");
                    }
                    this.f86131a.mo71531e(c4212y.m19410g() == 0);
                }
            }
            m71688g(1);
        }
        while (c4212y.m19404a() > 0) {
            int i16 = this.f86133c;
            if (i16 == 0) {
                c4212y.m19402V(c4212y.m19404a());
            } else if (i16 != 1) {
                if (i16 == 2) {
                    if (m71685d(c4212y, this.f86132b.f23068a, Math.min(10, this.f86139i)) && m71685d(c4212y, null, this.f86139i)) {
                        m71687f();
                        i14 |= this.f86141k ? 4 : 0;
                        this.f86131a.mo71530d(this.f86142l, i14);
                        m71688g(3);
                    }
                } else {
                    if (i16 != 3) {
                        throw new IllegalStateException();
                    }
                    int iM19404a = c4212y.m19404a();
                    int i17 = this.f86140j;
                    int i18 = i17 == -1 ? 0 : iM19404a - i17;
                    if (i18 > 0) {
                        iM19404a -= i18;
                        c4212y.m19400T(c4212y.m19409f() + iM19404a);
                    }
                    this.f86131a.mo71527a(c4212y);
                    int i19 = this.f86140j;
                    if (i19 != -1) {
                        int i24 = i19 - iM19404a;
                        this.f86140j = i24;
                        if (i24 == 0) {
                            this.f86131a.mo71531e(false);
                            m71688g(1);
                        }
                    }
                }
            } else if (m71685d(c4212y, this.f86132b.f23068a, 9)) {
                m71688g(m71686e() ? 2 : 0);
            }
        }
    }

    @Override // p202e7.InterfaceC24270i0
    /* renamed from: b */
    public final void mo71536b() {
        this.f86133c = 0;
        this.f86134d = 0;
        this.f86138h = false;
        this.f86131a.mo71528b();
    }

    @Override // p202e7.InterfaceC24270i0
    /* renamed from: c */
    public void mo71537c(C4185e0 c4185e0, InterfaceC6095s interfaceC6095s, InterfaceC24270i0.d dVar) {
        this.f86135e = c4185e0;
        this.f86131a.mo71529c(interfaceC6095s, dVar);
    }

    /* renamed from: d */
    public final boolean m71685d(C4212y c4212y, byte[] bArr, int i14) {
        int iMin = Math.min(c4212y.m19404a(), i14 - this.f86134d);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            c4212y.m19402V(iMin);
        } else {
            c4212y.m19415l(bArr, this.f86134d, iMin);
        }
        int i15 = this.f86134d + iMin;
        this.f86134d = i15;
        return i15 == i14;
    }

    /* renamed from: e */
    public final boolean m71686e() {
        this.f86132b.m19377p(0);
        int iM19369h = this.f86132b.m19369h(24);
        if (iM19369h != 1) {
            C4203p.m19342h("PesReader", "Unexpected start code prefix: " + iM19369h);
            this.f86140j = -1;
            return false;
        }
        this.f86132b.m19379r(8);
        int iM19369h2 = this.f86132b.m19369h(16);
        this.f86132b.m19379r(5);
        this.f86141k = this.f86132b.m19368g();
        this.f86132b.m19379r(2);
        this.f86136f = this.f86132b.m19368g();
        this.f86137g = this.f86132b.m19368g();
        this.f86132b.m19379r(6);
        int iM19369h3 = this.f86132b.m19369h(8);
        this.f86139i = iM19369h3;
        if (iM19369h2 == 0) {
            this.f86140j = -1;
        } else {
            int i14 = (iM19369h2 - 3) - iM19369h3;
            this.f86140j = i14;
            if (i14 < 0) {
                C4203p.m19342h("PesReader", "Found negative packet payload size: " + this.f86140j);
                this.f86140j = -1;
            }
        }
        return true;
    }

    /* renamed from: f */
    public final void m71687f() {
        this.f86132b.m19377p(0);
        this.f86142l = -9223372036854775807L;
        if (this.f86136f) {
            this.f86132b.m19379r(4);
            this.f86132b.m19379r(1);
            this.f86132b.m19379r(1);
            long jM19369h = (this.f86132b.m19369h(3) << 30) | (this.f86132b.m19369h(15) << 15) | this.f86132b.m19369h(15);
            this.f86132b.m19379r(1);
            if (!this.f86138h && this.f86137g) {
                this.f86132b.m19379r(4);
                this.f86132b.m19379r(1);
                this.f86132b.m19379r(1);
                this.f86132b.m19379r(1);
                this.f86135e.m19133b((this.f86132b.m19369h(3) << 30) | (this.f86132b.m19369h(15) << 15) | this.f86132b.m19369h(15));
                this.f86138h = true;
            }
            this.f86142l = this.f86135e.m19133b(jM19369h);
        }
    }

    /* renamed from: g */
    public final void m71688g(int i14) {
        this.f86133c = i14;
        this.f86134d = 0;
    }
}
