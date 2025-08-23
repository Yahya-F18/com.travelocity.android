package p202e7;

import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4211x;
import androidx.media3.common.util.C4212y;
import p037b6.C6063c;
import p037b6.InterfaceC6086n0;
import p037b6.InterfaceC6095s;
import p202e7.InterfaceC24270i0;

/* compiled from: Ac4Reader.java */
/* renamed from: e7.f */
/* loaded from: classes12.dex */
public final class C24263f implements InterfaceC24276m {

    /* renamed from: a */
    public final C4211x f85830a;

    /* renamed from: b */
    public final C4212y f85831b;

    /* renamed from: c */
    public final String f85832c;

    /* renamed from: d */
    public final int f85833d;

    /* renamed from: e */
    public String f85834e;

    /* renamed from: f */
    public InterfaceC6086n0 f85835f;

    /* renamed from: g */
    public int f85836g;

    /* renamed from: h */
    public int f85837h;

    /* renamed from: i */
    public boolean f85838i;

    /* renamed from: j */
    public boolean f85839j;

    /* renamed from: k */
    public long f85840k;

    /* renamed from: l */
    public C4165a f85841l;

    /* renamed from: m */
    public int f85842m;

    /* renamed from: n */
    public long f85843n;

    public C24263f() {
        this(null, 0);
    }

    /* renamed from: f */
    private boolean m71542f(C4212y c4212y, byte[] bArr, int i14) {
        int iMin = Math.min(c4212y.m19404a(), i14 - this.f85837h);
        c4212y.m19415l(bArr, this.f85837h, iMin);
        int i15 = this.f85837h + iMin;
        this.f85837h = i15;
        return i15 == i14;
    }

    /* renamed from: g */
    private void m71543g() {
        this.f85830a.m19377p(0);
        C6063c.b bVarM26905d = C6063c.m26905d(this.f85830a);
        C4165a c4165a = this.f85841l;
        if (c4165a == null || bVarM26905d.f31731c != c4165a.f22789y || bVarM26905d.f31730b != c4165a.f22790z || !"audio/ac4".equals(c4165a.f22776l)) {
            C4165a c4165aM18904H = new C4165a.b().m18919W(this.f85834e).m18931i0("audio/ac4").m18907K(bVarM26905d.f31731c).m18932j0(bVarM26905d.f31730b).m18922Z(this.f85832c).m18929g0(this.f85833d).m18904H();
            this.f85841l = c4165aM18904H;
            this.f85835f.mo21330f(c4165aM18904H);
        }
        this.f85842m = bVarM26905d.f31732d;
        this.f85840k = (bVarM26905d.f31733e * 1000000) / this.f85841l.f22790z;
    }

    /* renamed from: h */
    private boolean m71544h(C4212y c4212y) {
        int iM19388H;
        while (true) {
            if (c4212y.m19404a() <= 0) {
                return false;
            }
            if (this.f85838i) {
                iM19388H = c4212y.m19388H();
                this.f85838i = iM19388H == 172;
                if (iM19388H == 64 || iM19388H == 65) {
                    break;
                }
            } else {
                this.f85838i = c4212y.m19388H() == 172;
            }
        }
        this.f85839j = iM19388H == 65;
        return true;
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: a */
    public void mo71527a(C4212y c4212y) {
        C4176a.m19078i(this.f85835f);
        while (c4212y.m19404a() > 0) {
            int i14 = this.f85836g;
            if (i14 != 0) {
                if (i14 != 1) {
                    if (i14 == 2) {
                        int iMin = Math.min(c4212y.m19404a(), this.f85842m - this.f85837h);
                        this.f85835f.m27025b(c4212y, iMin);
                        int i15 = this.f85837h + iMin;
                        this.f85837h = i15;
                        if (i15 == this.f85842m) {
                            C4176a.m19076g(this.f85843n != -9223372036854775807L);
                            this.f85835f.mo21329e(this.f85843n, 1, this.f85842m, 0, null);
                            this.f85843n += this.f85840k;
                            this.f85836g = 0;
                        }
                    }
                } else if (m71542f(c4212y, this.f85831b.m19408e(), 16)) {
                    m71543g();
                    this.f85831b.m19401U(0);
                    this.f85835f.m27025b(this.f85831b, 16);
                    this.f85836g = 2;
                }
            } else if (m71544h(c4212y)) {
                this.f85836g = 1;
                this.f85831b.m19408e()[0] = -84;
                this.f85831b.m19408e()[1] = (byte) (this.f85839j ? 65 : 64);
                this.f85837h = 2;
            }
        }
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: b */
    public void mo71528b() {
        this.f85836g = 0;
        this.f85837h = 0;
        this.f85838i = false;
        this.f85839j = false;
        this.f85843n = -9223372036854775807L;
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: c */
    public void mo71529c(InterfaceC6095s interfaceC6095s, InterfaceC24270i0.d dVar) {
        dVar.m71603a();
        this.f85834e = dVar.m71604b();
        this.f85835f = interfaceC6095s.mo21255m(dVar.m71605c(), 1);
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: d */
    public void mo71530d(long j14, int i14) {
        this.f85843n = j14;
    }

    public C24263f(String str, int i14) {
        C4211x c4211x = new C4211x(new byte[16]);
        this.f85830a = c4211x;
        this.f85831b = new C4212y(c4211x.f23068a);
        this.f85836g = 0;
        this.f85837h = 0;
        this.f85838i = false;
        this.f85839j = false;
        this.f85843n = -9223372036854775807L;
        this.f85832c = str;
        this.f85833d = i14;
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: e */
    public void mo71531e(boolean z14) {
    }
}
