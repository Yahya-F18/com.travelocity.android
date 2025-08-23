package p202e7;

import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4184e;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4212y;
import java.util.Collections;
import p037b6.InterfaceC6086n0;
import p037b6.InterfaceC6095s;
import p200e5.C24013j;
import p202e7.InterfaceC24270i0;
import p279h5.C31361a;

/* compiled from: H265Reader.java */
/* renamed from: e7.q */
/* loaded from: classes12.dex */
public final class C24280q implements InterfaceC24276m {

    /* renamed from: a */
    public final C24260d0 f86055a;

    /* renamed from: b */
    public String f86056b;

    /* renamed from: c */
    public InterfaceC6086n0 f86057c;

    /* renamed from: d */
    public a f86058d;

    /* renamed from: e */
    public boolean f86059e;

    /* renamed from: l */
    public long f86066l;

    /* renamed from: f */
    public final boolean[] f86060f = new boolean[3];

    /* renamed from: g */
    public final C24284u f86061g = new C24284u(32, 128);

    /* renamed from: h */
    public final C24284u f86062h = new C24284u(33, 128);

    /* renamed from: i */
    public final C24284u f86063i = new C24284u(34, 128);

    /* renamed from: j */
    public final C24284u f86064j = new C24284u(39, 128);

    /* renamed from: k */
    public final C24284u f86065k = new C24284u(40, 128);

    /* renamed from: m */
    public long f86067m = -9223372036854775807L;

    /* renamed from: n */
    public final C4212y f86068n = new C4212y();

    /* compiled from: H265Reader.java */
    /* renamed from: e7.q$a */
    public static final class a {

        /* renamed from: a */
        public final InterfaceC6086n0 f86069a;

        /* renamed from: b */
        public long f86070b;

        /* renamed from: c */
        public boolean f86071c;

        /* renamed from: d */
        public int f86072d;

        /* renamed from: e */
        public long f86073e;

        /* renamed from: f */
        public boolean f86074f;

        /* renamed from: g */
        public boolean f86075g;

        /* renamed from: h */
        public boolean f86076h;

        /* renamed from: i */
        public boolean f86077i;

        /* renamed from: j */
        public boolean f86078j;

        /* renamed from: k */
        public long f86079k;

        /* renamed from: l */
        public long f86080l;

        /* renamed from: m */
        public boolean f86081m;

        public a(InterfaceC6086n0 interfaceC6086n0) {
            this.f86069a = interfaceC6086n0;
        }

        /* renamed from: c */
        public static boolean m71660c(int i14) {
            return (32 <= i14 && i14 <= 35) || i14 == 39;
        }

        /* renamed from: d */
        public static boolean m71661d(int i14) {
            return i14 < 32 || i14 == 40;
        }

        /* renamed from: a */
        public void m71662a(long j14) {
            this.f86070b = j14;
            m71664e(0);
            this.f86077i = false;
        }

        /* renamed from: b */
        public void m71663b(long j14, int i14, boolean z14) {
            if (this.f86078j && this.f86075g) {
                this.f86081m = this.f86071c;
                this.f86078j = false;
            } else if (this.f86076h || this.f86075g) {
                if (z14 && this.f86077i) {
                    m71664e(i14 + ((int) (j14 - this.f86070b)));
                }
                this.f86079k = this.f86070b;
                this.f86080l = this.f86073e;
                this.f86081m = this.f86071c;
                this.f86077i = true;
            }
        }

        /* renamed from: e */
        public final void m71664e(int i14) {
            long j14 = this.f86080l;
            if (j14 == -9223372036854775807L) {
                return;
            }
            boolean z14 = this.f86081m;
            this.f86069a.mo21329e(j14, z14 ? 1 : 0, (int) (this.f86070b - this.f86079k), i14, null);
        }

        /* renamed from: f */
        public void m71665f(byte[] bArr, int i14, int i15) {
            if (this.f86074f) {
                int i16 = this.f86072d;
                int i17 = (i14 + 2) - i16;
                if (i17 >= i15) {
                    this.f86072d = i16 + (i15 - i14);
                } else {
                    this.f86075g = (bArr[i17] & 128) != 0;
                    this.f86074f = false;
                }
            }
        }

        /* renamed from: g */
        public void m71666g() {
            this.f86074f = false;
            this.f86075g = false;
            this.f86076h = false;
            this.f86077i = false;
            this.f86078j = false;
        }

        /* renamed from: h */
        public void m71667h(long j14, int i14, int i15, long j15, boolean z14) {
            this.f86075g = false;
            this.f86076h = false;
            this.f86073e = j15;
            this.f86072d = 0;
            this.f86070b = j14;
            if (!m71661d(i15)) {
                if (this.f86077i && !this.f86078j) {
                    if (z14) {
                        m71664e(i14);
                    }
                    this.f86077i = false;
                }
                if (m71660c(i15)) {
                    this.f86076h = !this.f86078j;
                    this.f86078j = true;
                }
            }
            boolean z15 = i15 >= 16 && i15 <= 21;
            this.f86071c = z15;
            this.f86074f = z15 || i15 <= 9;
        }
    }

    public C24280q(C24260d0 c24260d0) {
        this.f86055a = c24260d0;
    }

    /* renamed from: f */
    private void m71655f() {
        C4176a.m19078i(this.f86057c);
        C4197k0.m19260i(this.f86058d);
    }

    /* renamed from: g */
    private void m71656g(long j14, int i14, int i15, long j15) {
        this.f86058d.m71663b(j14, i14, this.f86059e);
        if (!this.f86059e) {
            this.f86061g.m71680b(i15);
            this.f86062h.m71680b(i15);
            this.f86063i.m71680b(i15);
            if (this.f86061g.m71681c() && this.f86062h.m71681c() && this.f86063i.m71681c()) {
                this.f86057c.mo21330f(m71658i(this.f86056b, this.f86061g, this.f86062h, this.f86063i));
                this.f86059e = true;
            }
        }
        if (this.f86064j.m71680b(i15)) {
            C24284u c24284u = this.f86064j;
            this.f86068n.m19399S(this.f86064j.f86126d, C31361a.m93449q(c24284u.f86126d, c24284u.f86127e));
            this.f86068n.m19402V(5);
            this.f86055a.m71538a(j15, this.f86068n);
        }
        if (this.f86065k.m71680b(i15)) {
            C24284u c24284u2 = this.f86065k;
            this.f86068n.m19399S(this.f86065k.f86126d, C31361a.m93449q(c24284u2.f86126d, c24284u2.f86127e));
            this.f86068n.m19402V(5);
            this.f86055a.m71538a(j15, this.f86068n);
        }
    }

    /* renamed from: h */
    private void m71657h(byte[] bArr, int i14, int i15) {
        this.f86058d.m71665f(bArr, i14, i15);
        if (!this.f86059e) {
            this.f86061g.m71679a(bArr, i14, i15);
            this.f86062h.m71679a(bArr, i14, i15);
            this.f86063i.m71679a(bArr, i14, i15);
        }
        this.f86064j.m71679a(bArr, i14, i15);
        this.f86065k.m71679a(bArr, i14, i15);
    }

    /* renamed from: i */
    public static C4165a m71658i(String str, C24284u c24284u, C24284u c24284u2, C24284u c24284u3) {
        int i14 = c24284u.f86127e;
        byte[] bArr = new byte[c24284u2.f86127e + i14 + c24284u3.f86127e];
        System.arraycopy(c24284u.f86126d, 0, bArr, 0, i14);
        System.arraycopy(c24284u2.f86126d, 0, bArr, c24284u.f86127e, c24284u2.f86127e);
        System.arraycopy(c24284u3.f86126d, 0, bArr, c24284u.f86127e + c24284u2.f86127e, c24284u3.f86127e);
        C31361a.a aVarM93440h = C31361a.m93440h(c24284u2.f86126d, 3, c24284u2.f86127e);
        return new C4165a.b().m18919W(str).m18931i0("video/hevc").m18908L(C4184e.m19125c(aVarM93440h.f117458a, aVarM93440h.f117459b, aVarM93440h.f117460c, aVarM93440h.f117461d, aVarM93440h.f117465h, aVarM93440h.f117466i)).m18938p0(aVarM93440h.f117468k).m18917U(aVarM93440h.f117469l).m18909M(new C24013j.b().m70662d(aVarM93440h.f117471n).m70661c(aVarM93440h.f117472o).m70663e(aVarM93440h.f117473p).m70665g(aVarM93440h.f117463f + 8).m70660b(aVarM93440h.f117464g + 8).m70659a()).m18927e0(aVarM93440h.f117470m).m18920X(Collections.singletonList(bArr)).m18904H();
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: a */
    public void mo71527a(C4212y c4212y) {
        m71655f();
        while (c4212y.m19404a() > 0) {
            int iM19409f = c4212y.m19409f();
            int iM19410g = c4212y.m19410g();
            byte[] bArrM19408e = c4212y.m19408e();
            this.f86066l += c4212y.m19404a();
            this.f86057c.m27025b(c4212y, c4212y.m19404a());
            while (iM19409f < iM19410g) {
                int iM93435c = C31361a.m93435c(bArrM19408e, iM19409f, iM19410g, this.f86060f);
                if (iM93435c == iM19410g) {
                    m71657h(bArrM19408e, iM19409f, iM19410g);
                    return;
                }
                int iM93437e = C31361a.m93437e(bArrM19408e, iM93435c);
                int i14 = iM93435c - iM19409f;
                if (i14 > 0) {
                    m71657h(bArrM19408e, iM19409f, iM93435c);
                }
                int i15 = iM19410g - iM93435c;
                long j14 = this.f86066l - i15;
                m71656g(j14, i15, i14 < 0 ? -i14 : 0, this.f86067m);
                m71659j(j14, i15, iM93437e, this.f86067m);
                iM19409f = iM93435c + 3;
            }
        }
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: b */
    public void mo71528b() {
        this.f86066l = 0L;
        this.f86067m = -9223372036854775807L;
        C31361a.m93433a(this.f86060f);
        this.f86061g.m71682d();
        this.f86062h.m71682d();
        this.f86063i.m71682d();
        this.f86064j.m71682d();
        this.f86065k.m71682d();
        a aVar = this.f86058d;
        if (aVar != null) {
            aVar.m71666g();
        }
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: c */
    public void mo71529c(InterfaceC6095s interfaceC6095s, InterfaceC24270i0.d dVar) {
        dVar.m71603a();
        this.f86056b = dVar.m71604b();
        InterfaceC6086n0 interfaceC6086n0Mo21255m = interfaceC6095s.mo21255m(dVar.m71605c(), 2);
        this.f86057c = interfaceC6086n0Mo21255m;
        this.f86058d = new a(interfaceC6086n0Mo21255m);
        this.f86055a.m71539b(interfaceC6095s, dVar);
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: d */
    public void mo71530d(long j14, int i14) {
        this.f86067m = j14;
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: e */
    public void mo71531e(boolean z14) {
        m71655f();
        if (z14) {
            this.f86058d.m71662a(this.f86066l);
        }
    }

    /* renamed from: j */
    public final void m71659j(long j14, int i14, int i15, long j15) {
        this.f86058d.m71667h(j14, i14, i15, j15, this.f86059e);
        if (!this.f86059e) {
            this.f86061g.m71683e(i15);
            this.f86062h.m71683e(i15);
            this.f86063i.m71683e(i15);
        }
        this.f86064j.m71683e(i15);
        this.f86065k.m71683e(i15);
    }
}
