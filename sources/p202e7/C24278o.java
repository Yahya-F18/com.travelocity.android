package p202e7;

import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import androidx.media3.common.util.C4211x;
import androidx.media3.common.util.C4212y;
import java.util.Arrays;
import java.util.Collections;
import org.msgpack.core.MessagePack;
import p037b6.InterfaceC6086n0;
import p037b6.InterfaceC6095s;
import p202e7.InterfaceC24270i0;
import p279h5.C31361a;

/* compiled from: H263Reader.java */
/* renamed from: e7.o */
/* loaded from: classes12.dex */
public final class C24278o implements InterfaceC24276m {

    /* renamed from: l */
    public static final float[] f85979l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};

    /* renamed from: a */
    public final C24274k0 f85980a;

    /* renamed from: b */
    public final C4212y f85981b;

    /* renamed from: e */
    public final C24284u f85984e;

    /* renamed from: f */
    public b f85985f;

    /* renamed from: g */
    public long f85986g;

    /* renamed from: h */
    public String f85987h;

    /* renamed from: i */
    public InterfaceC6086n0 f85988i;

    /* renamed from: j */
    public boolean f85989j;

    /* renamed from: c */
    public final boolean[] f85982c = new boolean[4];

    /* renamed from: d */
    public final a f85983d = new a(128);

    /* renamed from: k */
    public long f85990k = -9223372036854775807L;

    /* compiled from: H263Reader.java */
    /* renamed from: e7.o$a */
    public static final class a {

        /* renamed from: f */
        public static final byte[] f85991f = {0, 0, 1};

        /* renamed from: a */
        public boolean f85992a;

        /* renamed from: b */
        public int f85993b;

        /* renamed from: c */
        public int f85994c;

        /* renamed from: d */
        public int f85995d;

        /* renamed from: e */
        public byte[] f85996e;

        public a(int i14) {
            this.f85996e = new byte[i14];
        }

        /* renamed from: a */
        public void m71629a(byte[] bArr, int i14, int i15) {
            if (this.f85992a) {
                int i16 = i15 - i14;
                byte[] bArr2 = this.f85996e;
                int length = bArr2.length;
                int i17 = this.f85994c;
                if (length < i17 + i16) {
                    this.f85996e = Arrays.copyOf(bArr2, (i17 + i16) * 2);
                }
                System.arraycopy(bArr, i14, this.f85996e, this.f85994c, i16);
                this.f85994c += i16;
            }
        }

        /* renamed from: b */
        public boolean m71630b(int i14, int i15) {
            int i16 = this.f85993b;
            if (i16 != 0) {
                if (i16 != 1) {
                    if (i16 != 2) {
                        if (i16 != 3) {
                            if (i16 != 4) {
                                throw new IllegalStateException();
                            }
                            if (i14 == 179 || i14 == 181) {
                                this.f85994c -= i15;
                                this.f85992a = false;
                                return true;
                            }
                        } else if ((i14 & 240) != 32) {
                            C4203p.m19342h("H263Reader", "Unexpected start code value");
                            m71631c();
                        } else {
                            this.f85995d = this.f85994c;
                            this.f85993b = 4;
                        }
                    } else if (i14 > 31) {
                        C4203p.m19342h("H263Reader", "Unexpected start code value");
                        m71631c();
                    } else {
                        this.f85993b = 3;
                    }
                } else if (i14 != 181) {
                    C4203p.m19342h("H263Reader", "Unexpected start code value");
                    m71631c();
                } else {
                    this.f85993b = 2;
                }
            } else if (i14 == 176) {
                this.f85993b = 1;
                this.f85992a = true;
            }
            byte[] bArr = f85991f;
            m71629a(bArr, 0, bArr.length);
            return false;
        }

        /* renamed from: c */
        public void m71631c() {
            this.f85992a = false;
            this.f85994c = 0;
            this.f85993b = 0;
        }
    }

    /* compiled from: H263Reader.java */
    /* renamed from: e7.o$b */
    public static final class b {

        /* renamed from: a */
        public final InterfaceC6086n0 f85997a;

        /* renamed from: b */
        public boolean f85998b;

        /* renamed from: c */
        public boolean f85999c;

        /* renamed from: d */
        public boolean f86000d;

        /* renamed from: e */
        public int f86001e;

        /* renamed from: f */
        public int f86002f;

        /* renamed from: g */
        public long f86003g;

        /* renamed from: h */
        public long f86004h;

        public b(InterfaceC6086n0 interfaceC6086n0) {
            this.f85997a = interfaceC6086n0;
        }

        /* renamed from: a */
        public void m71632a(byte[] bArr, int i14, int i15) {
            if (this.f85999c) {
                int i16 = this.f86002f;
                int i17 = (i14 + 1) - i16;
                if (i17 >= i15) {
                    this.f86002f = i16 + (i15 - i14);
                } else {
                    this.f86000d = ((bArr[i17] & MessagePack.Code.NIL) >> 6) == 0;
                    this.f85999c = false;
                }
            }
        }

        /* renamed from: b */
        public void m71633b(long j14, int i14, boolean z14) {
            C4176a.m19076g(this.f86004h != -9223372036854775807L);
            if (this.f86001e == 182 && z14 && this.f85998b) {
                this.f85997a.mo21329e(this.f86004h, this.f86000d ? 1 : 0, (int) (j14 - this.f86003g), i14, null);
            }
            if (this.f86001e != 179) {
                this.f86003g = j14;
            }
        }

        /* renamed from: c */
        public void m71634c(int i14, long j14) {
            this.f86001e = i14;
            this.f86000d = false;
            this.f85998b = i14 == 182 || i14 == 179;
            this.f85999c = i14 == 182;
            this.f86002f = 0;
            this.f86004h = j14;
        }

        /* renamed from: d */
        public void m71635d() {
            this.f85998b = false;
            this.f85999c = false;
            this.f86000d = false;
            this.f86001e = -1;
        }
    }

    public C24278o(C24274k0 c24274k0) {
        this.f85980a = c24274k0;
        if (c24274k0 != null) {
            this.f85984e = new C24284u(178, 128);
            this.f85981b = new C4212y();
        } else {
            this.f85984e = null;
            this.f85981b = null;
        }
    }

    /* renamed from: f */
    public static C4165a m71628f(a aVar, int i14, String str) {
        byte[] bArrCopyOf = Arrays.copyOf(aVar.f85996e, aVar.f85994c);
        C4211x c4211x = new C4211x(bArrCopyOf);
        c4211x.m19380s(i14);
        c4211x.m19380s(4);
        c4211x.m19378q();
        c4211x.m19379r(8);
        if (c4211x.m19368g()) {
            c4211x.m19379r(4);
            c4211x.m19379r(3);
        }
        int iM19369h = c4211x.m19369h(4);
        float f14 = 1.0f;
        if (iM19369h == 15) {
            int iM19369h2 = c4211x.m19369h(8);
            int iM19369h3 = c4211x.m19369h(8);
            if (iM19369h3 == 0) {
                C4203p.m19342h("H263Reader", "Invalid aspect ratio");
            } else {
                f14 = iM19369h2 / iM19369h3;
            }
        } else {
            float[] fArr = f85979l;
            if (iM19369h < fArr.length) {
                f14 = fArr[iM19369h];
            } else {
                C4203p.m19342h("H263Reader", "Invalid aspect ratio");
            }
        }
        if (c4211x.m19368g()) {
            c4211x.m19379r(2);
            c4211x.m19379r(1);
            if (c4211x.m19368g()) {
                c4211x.m19379r(15);
                c4211x.m19378q();
                c4211x.m19379r(15);
                c4211x.m19378q();
                c4211x.m19379r(15);
                c4211x.m19378q();
                c4211x.m19379r(3);
                c4211x.m19379r(11);
                c4211x.m19378q();
                c4211x.m19379r(15);
                c4211x.m19378q();
            }
        }
        if (c4211x.m19369h(2) != 0) {
            C4203p.m19342h("H263Reader", "Unhandled video object layer shape");
        }
        c4211x.m19378q();
        int iM19369h4 = c4211x.m19369h(16);
        c4211x.m19378q();
        if (c4211x.m19368g()) {
            if (iM19369h4 == 0) {
                C4203p.m19342h("H263Reader", "Invalid vop_increment_time_resolution");
            } else {
                int i15 = 0;
                for (int i16 = iM19369h4 - 1; i16 > 0; i16 >>= 1) {
                    i15++;
                }
                c4211x.m19379r(i15);
            }
        }
        c4211x.m19378q();
        int iM19369h5 = c4211x.m19369h(13);
        c4211x.m19378q();
        int iM19369h6 = c4211x.m19369h(13);
        c4211x.m19378q();
        c4211x.m19378q();
        return new C4165a.b().m18919W(str).m18931i0("video/mp4v-es").m18938p0(iM19369h5).m18917U(iM19369h6).m18927e0(f14).m18920X(Collections.singletonList(bArrCopyOf)).m18904H();
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: a */
    public void mo71527a(C4212y c4212y) {
        C4176a.m19078i(this.f85985f);
        C4176a.m19078i(this.f85988i);
        int iM19409f = c4212y.m19409f();
        int iM19410g = c4212y.m19410g();
        byte[] bArrM19408e = c4212y.m19408e();
        this.f85986g += c4212y.m19404a();
        this.f85988i.m27025b(c4212y, c4212y.m19404a());
        while (true) {
            int iM93435c = C31361a.m93435c(bArrM19408e, iM19409f, iM19410g, this.f85982c);
            if (iM93435c == iM19410g) {
                break;
            }
            int i14 = iM93435c + 3;
            int i15 = c4212y.m19408e()[i14] & 255;
            int i16 = iM93435c - iM19409f;
            int i17 = 0;
            if (!this.f85989j) {
                if (i16 > 0) {
                    this.f85983d.m71629a(bArrM19408e, iM19409f, iM93435c);
                }
                if (this.f85983d.m71630b(i15, i16 < 0 ? -i16 : 0)) {
                    InterfaceC6086n0 interfaceC6086n0 = this.f85988i;
                    a aVar = this.f85983d;
                    interfaceC6086n0.mo21330f(m71628f(aVar, aVar.f85995d, (String) C4176a.m19074e(this.f85987h)));
                    this.f85989j = true;
                }
            }
            this.f85985f.m71632a(bArrM19408e, iM19409f, iM93435c);
            C24284u c24284u = this.f85984e;
            if (c24284u != null) {
                if (i16 > 0) {
                    c24284u.m71679a(bArrM19408e, iM19409f, iM93435c);
                } else {
                    i17 = -i16;
                }
                if (this.f85984e.m71680b(i17)) {
                    C24284u c24284u2 = this.f85984e;
                    ((C4212y) C4197k0.m19260i(this.f85981b)).m19399S(this.f85984e.f86126d, C31361a.m93449q(c24284u2.f86126d, c24284u2.f86127e));
                    ((C24274k0) C4197k0.m19260i(this.f85980a)).m71621a(this.f85990k, this.f85981b);
                }
                if (i15 == 178 && c4212y.m19408e()[iM93435c + 2] == 1) {
                    this.f85984e.m71683e(i15);
                }
            }
            int i18 = iM19410g - iM93435c;
            this.f85985f.m71633b(this.f85986g - i18, i18, this.f85989j);
            this.f85985f.m71634c(i15, this.f85990k);
            iM19409f = i14;
        }
        if (!this.f85989j) {
            this.f85983d.m71629a(bArrM19408e, iM19409f, iM19410g);
        }
        this.f85985f.m71632a(bArrM19408e, iM19409f, iM19410g);
        C24284u c24284u3 = this.f85984e;
        if (c24284u3 != null) {
            c24284u3.m71679a(bArrM19408e, iM19409f, iM19410g);
        }
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: b */
    public void mo71528b() {
        C31361a.m93433a(this.f85982c);
        this.f85983d.m71631c();
        b bVar = this.f85985f;
        if (bVar != null) {
            bVar.m71635d();
        }
        C24284u c24284u = this.f85984e;
        if (c24284u != null) {
            c24284u.m71682d();
        }
        this.f85986g = 0L;
        this.f85990k = -9223372036854775807L;
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: c */
    public void mo71529c(InterfaceC6095s interfaceC6095s, InterfaceC24270i0.d dVar) {
        dVar.m71603a();
        this.f85987h = dVar.m71604b();
        InterfaceC6086n0 interfaceC6086n0Mo21255m = interfaceC6095s.mo21255m(dVar.m71605c(), 2);
        this.f85988i = interfaceC6086n0Mo21255m;
        this.f85985f = new b(interfaceC6086n0Mo21255m);
        C24274k0 c24274k0 = this.f85980a;
        if (c24274k0 != null) {
            c24274k0.m71622b(interfaceC6095s, dVar);
        }
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: d */
    public void mo71530d(long j14, int i14) {
        this.f85990k = j14;
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: e */
    public void mo71531e(boolean z14) {
        C4176a.m19078i(this.f85985f);
        if (z14) {
            this.f85985f.m71633b(this.f85986g, 0, this.f85989j);
            this.f85985f.m71635d();
        }
    }
}
