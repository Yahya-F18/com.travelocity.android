package p202e7;

import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4211x;
import androidx.media3.common.util.C4212y;
import p037b6.C6061b;
import p037b6.InterfaceC6086n0;
import p037b6.InterfaceC6095s;
import p202e7.InterfaceC24270i0;

/* compiled from: Ac3Reader.java */
/* renamed from: e7.c */
/* loaded from: classes12.dex */
public final class C24257c implements InterfaceC24276m {

    /* renamed from: a */
    public final C4211x f85801a;

    /* renamed from: b */
    public final C4212y f85802b;

    /* renamed from: c */
    public final String f85803c;

    /* renamed from: d */
    public final int f85804d;

    /* renamed from: e */
    public String f85805e;

    /* renamed from: f */
    public InterfaceC6086n0 f85806f;

    /* renamed from: g */
    public int f85807g;

    /* renamed from: h */
    public int f85808h;

    /* renamed from: i */
    public boolean f85809i;

    /* renamed from: j */
    public long f85810j;

    /* renamed from: k */
    public C4165a f85811k;

    /* renamed from: l */
    public int f85812l;

    /* renamed from: m */
    public long f85813m;

    public C24257c() {
        this(null, 0);
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: a */
    public void mo71527a(C4212y c4212y) {
        C4176a.m19078i(this.f85806f);
        while (c4212y.m19404a() > 0) {
            int i14 = this.f85807g;
            if (i14 != 0) {
                if (i14 != 1) {
                    if (i14 == 2) {
                        int iMin = Math.min(c4212y.m19404a(), this.f85812l - this.f85808h);
                        this.f85806f.m27025b(c4212y, iMin);
                        int i15 = this.f85808h + iMin;
                        this.f85808h = i15;
                        if (i15 == this.f85812l) {
                            C4176a.m19076g(this.f85813m != -9223372036854775807L);
                            this.f85806f.mo21329e(this.f85813m, 1, this.f85812l, 0, null);
                            this.f85813m += this.f85810j;
                            this.f85807g = 0;
                        }
                    }
                } else if (m71532f(c4212y, this.f85802b.m19408e(), 128)) {
                    m71533g();
                    this.f85802b.m19401U(0);
                    this.f85806f.m27025b(this.f85802b, 128);
                    this.f85807g = 2;
                }
            } else if (m71534h(c4212y)) {
                this.f85807g = 1;
                this.f85802b.m19408e()[0] = 11;
                this.f85802b.m19408e()[1] = 119;
                this.f85808h = 2;
            }
        }
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: b */
    public void mo71528b() {
        this.f85807g = 0;
        this.f85808h = 0;
        this.f85809i = false;
        this.f85813m = -9223372036854775807L;
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: c */
    public void mo71529c(InterfaceC6095s interfaceC6095s, InterfaceC24270i0.d dVar) {
        dVar.m71603a();
        this.f85805e = dVar.m71604b();
        this.f85806f = interfaceC6095s.mo21255m(dVar.m71605c(), 1);
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: d */
    public void mo71530d(long j14, int i14) {
        this.f85813m = j14;
    }

    /* renamed from: f */
    public final boolean m71532f(C4212y c4212y, byte[] bArr, int i14) {
        int iMin = Math.min(c4212y.m19404a(), i14 - this.f85808h);
        c4212y.m19415l(bArr, this.f85808h, iMin);
        int i15 = this.f85808h + iMin;
        this.f85808h = i15;
        return i15 == i14;
    }

    /* renamed from: g */
    public final void m71533g() {
        this.f85801a.m19377p(0);
        C6061b.b bVarM26895f = C6061b.m26895f(this.f85801a);
        C4165a c4165a = this.f85811k;
        if (c4165a == null || bVarM26895f.f31723d != c4165a.f22789y || bVarM26895f.f31722c != c4165a.f22790z || !C4197k0.m19242c(bVarM26895f.f31720a, c4165a.f22776l)) {
            C4165a.b bVarM18926d0 = new C4165a.b().m18919W(this.f85805e).m18931i0(bVarM26895f.f31720a).m18907K(bVarM26895f.f31723d).m18932j0(bVarM26895f.f31722c).m18922Z(this.f85803c).m18929g0(this.f85804d).m18926d0(bVarM26895f.f31726g);
            if ("audio/ac3".equals(bVarM26895f.f31720a)) {
                bVarM18926d0.m18906J(bVarM26895f.f31726g);
            }
            C4165a c4165aM18904H = bVarM18926d0.m18904H();
            this.f85811k = c4165aM18904H;
            this.f85806f.mo21330f(c4165aM18904H);
        }
        this.f85812l = bVarM26895f.f31724e;
        this.f85810j = (bVarM26895f.f31725f * 1000000) / this.f85811k.f22790z;
    }

    /* renamed from: h */
    public final boolean m71534h(C4212y c4212y) {
        while (true) {
            if (c4212y.m19404a() <= 0) {
                return false;
            }
            if (this.f85809i) {
                int iM19388H = c4212y.m19388H();
                if (iM19388H == 119) {
                    this.f85809i = false;
                    return true;
                }
                this.f85809i = iM19388H == 11;
            } else {
                this.f85809i = c4212y.m19388H() == 11;
            }
        }
    }

    public C24257c(String str, int i14) {
        C4211x c4211x = new C4211x(new byte[128]);
        this.f85801a = c4211x;
        this.f85802b = new C4212y(c4211x.f23068a);
        this.f85807g = 0;
        this.f85813m = -9223372036854775807L;
        this.f85803c = str;
        this.f85804d = i14;
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: e */
    public void mo71531e(boolean z14) {
    }
}
