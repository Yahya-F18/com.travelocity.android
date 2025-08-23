package p202e7;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4211x;
import androidx.media3.common.util.C4212y;
import java.io.EOFException;
import java.io.IOException;
import p037b6.C6073h;
import p037b6.C6076i0;
import p037b6.InterfaceC6078j0;
import p037b6.InterfaceC6091q;
import p037b6.InterfaceC6093r;
import p037b6.InterfaceC6095s;
import p037b6.InterfaceC6098v;
import p202e7.InterfaceC24270i0;

/* compiled from: AdtsExtractor.java */
/* renamed from: e7.h */
/* loaded from: classes12.dex */
public final class C24267h implements InterfaceC6091q {

    /* renamed from: m */
    public static final InterfaceC6098v f85853m = new InterfaceC6098v() { // from class: e7.g
        @Override // p037b6.InterfaceC6098v
        /* renamed from: d */
        public final InterfaceC6091q[] mo27002d() {
            return C24267h.m71554c();
        }
    };

    /* renamed from: a */
    public final int f85854a;

    /* renamed from: b */
    public final C24269i f85855b;

    /* renamed from: c */
    public final C4212y f85856c;

    /* renamed from: d */
    public final C4212y f85857d;

    /* renamed from: e */
    public final C4211x f85858e;

    /* renamed from: f */
    public InterfaceC6095s f85859f;

    /* renamed from: g */
    public long f85860g;

    /* renamed from: h */
    public long f85861h;

    /* renamed from: i */
    public int f85862i;

    /* renamed from: j */
    public boolean f85863j;

    /* renamed from: k */
    public boolean f85864k;

    /* renamed from: l */
    public boolean f85865l;

    public C24267h() {
        this(0);
    }

    /* renamed from: c */
    public static /* synthetic */ InterfaceC6091q[] m71554c() {
        return new InterfaceC6091q[]{new C24267h()};
    }

    /* renamed from: h */
    private static int m71555h(int i14, long j14) {
        return (int) ((i14 * 8000000) / j14);
    }

    /* renamed from: i */
    private InterfaceC6078j0 m71556i(long j14, boolean z14) {
        return new C6073h(j14, this.f85861h, m71555h(this.f85862i, this.f85855b.m71588k()), this.f85862i, z14);
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: a */
    public void mo21118a(long j14, long j15) {
        this.f85864k = false;
        this.f85855b.mo71528b();
        this.f85860g = j15;
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: b */
    public void mo21119b(InterfaceC6095s interfaceC6095s) {
        this.f85859f = interfaceC6095s;
        this.f85855b.mo71529c(interfaceC6095s, new InterfaceC24270i0.d(0, 1));
        interfaceC6095s.mo21254k();
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: e */
    public int mo21120e(InterfaceC6093r interfaceC6093r, C6076i0 c6076i0) throws IOException {
        C4176a.m19078i(this.f85859f);
        long length = interfaceC6093r.getLength();
        int i14 = this.f85854a;
        if ((i14 & 2) != 0 || ((i14 & 1) != 0 && length != -1)) {
            m71557f(interfaceC6093r);
        }
        int i15 = interfaceC6093r.read(this.f85856c.m19408e(), 0, 2048);
        boolean z14 = i15 == -1;
        m71558j(length, z14);
        if (z14) {
            return -1;
        }
        this.f85856c.m19401U(0);
        this.f85856c.m19400T(i15);
        if (!this.f85864k) {
            this.f85855b.mo71530d(this.f85860g, 4);
            this.f85864k = true;
        }
        this.f85855b.mo71527a(this.f85856c);
        return 0;
    }

    /* renamed from: f */
    public final void m71557f(InterfaceC6093r interfaceC6093r) throws IOException {
        int iM19369h;
        if (this.f85863j) {
            return;
        }
        this.f85862i = -1;
        interfaceC6093r.mo26885j();
        long j14 = 0;
        if (interfaceC6093r.getPosition() == 0) {
            m71559k(interfaceC6093r);
        }
        int i14 = 0;
        int i15 = 0;
        do {
            try {
                if (!interfaceC6093r.mo26884i(this.f85857d.m19408e(), 0, 2, true)) {
                    break;
                }
                this.f85857d.m19401U(0);
                if (!C24269i.m71583m(this.f85857d.m19394N())) {
                    break;
                }
                if (!interfaceC6093r.mo26884i(this.f85857d.m19408e(), 0, 4, true)) {
                    break;
                }
                this.f85858e.m19377p(14);
                iM19369h = this.f85858e.m19369h(13);
                if (iM19369h <= 6) {
                    this.f85863j = true;
                    throw ParserException.m18851a("Malformed ADTS stream", null);
                }
                j14 += iM19369h;
                i15++;
                if (i15 == 1000) {
                    break;
                }
            } catch (EOFException unused) {
            }
        } while (interfaceC6093r.mo26889n(iM19369h - 6, true));
        i14 = i15;
        interfaceC6093r.mo26885j();
        if (i14 > 0) {
            this.f85862i = (int) (j14 / i14);
        } else {
            this.f85862i = -1;
        }
        this.f85863j = true;
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: g */
    public boolean mo21121g(InterfaceC6093r interfaceC6093r) throws IOException {
        int iM71559k = m71559k(interfaceC6093r);
        int i14 = iM71559k;
        int i15 = 0;
        int i16 = 0;
        do {
            interfaceC6093r.mo26883h(this.f85857d.m19408e(), 0, 2);
            this.f85857d.m19401U(0);
            if (C24269i.m71583m(this.f85857d.m19394N())) {
                i15++;
                if (i15 >= 4 && i16 > 188) {
                    return true;
                }
                interfaceC6093r.mo26883h(this.f85857d.m19408e(), 0, 4);
                this.f85858e.m19377p(14);
                int iM19369h = this.f85858e.m19369h(13);
                if (iM19369h <= 6) {
                    i14++;
                    interfaceC6093r.mo26885j();
                    interfaceC6093r.mo26887l(i14);
                } else {
                    interfaceC6093r.mo26887l(iM19369h - 6);
                    i16 += iM19369h;
                }
            } else {
                i14++;
                interfaceC6093r.mo26885j();
                interfaceC6093r.mo26887l(i14);
            }
            i15 = 0;
            i16 = 0;
        } while (i14 - iM71559k < 8192);
        return false;
    }

    /* renamed from: j */
    public final void m71558j(long j14, boolean z14) {
        if (this.f85865l) {
            return;
        }
        boolean z15 = (this.f85854a & 1) != 0 && this.f85862i > 0;
        if (z15 && this.f85855b.m71588k() == -9223372036854775807L && !z14) {
            return;
        }
        if (!z15 || this.f85855b.m71588k() == -9223372036854775807L) {
            this.f85859f.mo21244a(new InterfaceC6078j0.b(-9223372036854775807L));
        } else {
            this.f85859f.mo21244a(m71556i(j14, (this.f85854a & 2) != 0));
        }
        this.f85865l = true;
    }

    /* renamed from: k */
    public final int m71559k(InterfaceC6093r interfaceC6093r) throws IOException {
        int i14 = 0;
        while (true) {
            interfaceC6093r.mo26883h(this.f85857d.m19408e(), 0, 10);
            this.f85857d.m19401U(0);
            if (this.f85857d.m19391K() != 4801587) {
                break;
            }
            this.f85857d.m19402V(3);
            int iM19387G = this.f85857d.m19387G();
            i14 += iM19387G + 10;
            interfaceC6093r.mo26887l(iM19387G);
        }
        interfaceC6093r.mo26885j();
        interfaceC6093r.mo26887l(i14);
        if (this.f85861h == -1) {
            this.f85861h = i14;
        }
        return i14;
    }

    public C24267h(int i14) {
        this.f85854a = (i14 & 2) != 0 ? i14 | 1 : i14;
        this.f85855b = new C24269i(true);
        this.f85856c = new C4212y(2048);
        this.f85862i = -1;
        this.f85861h = -1L;
        C4212y c4212y = new C4212y(10);
        this.f85857d = c4212y;
        this.f85858e = new C4211x(c4212y.m19408e());
    }

    @Override // p037b6.InterfaceC6091q
    public void release() {
    }
}
