package p202e7;

import android.util.SparseArray;
import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4184e;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4212y;
import java.util.ArrayList;
import java.util.Arrays;
import p037b6.InterfaceC6086n0;
import p037b6.InterfaceC6095s;
import p200e5.C24013j;
import p202e7.InterfaceC24270i0;
import p279h5.C31361a;
import p279h5.C31362b;

/* compiled from: H264Reader.java */
/* renamed from: e7.p */
/* loaded from: classes12.dex */
public final class C24279p implements InterfaceC24276m {

    /* renamed from: a */
    public final C24260d0 f86005a;

    /* renamed from: b */
    public final boolean f86006b;

    /* renamed from: c */
    public final boolean f86007c;

    /* renamed from: g */
    public long f86011g;

    /* renamed from: i */
    public String f86013i;

    /* renamed from: j */
    public InterfaceC6086n0 f86014j;

    /* renamed from: k */
    public b f86015k;

    /* renamed from: l */
    public boolean f86016l;

    /* renamed from: n */
    public boolean f86018n;

    /* renamed from: h */
    public final boolean[] f86012h = new boolean[3];

    /* renamed from: d */
    public final C24284u f86008d = new C24284u(7, 128);

    /* renamed from: e */
    public final C24284u f86009e = new C24284u(8, 128);

    /* renamed from: f */
    public final C24284u f86010f = new C24284u(6, 128);

    /* renamed from: m */
    public long f86017m = -9223372036854775807L;

    /* renamed from: o */
    public final C4212y f86019o = new C4212y();

    /* compiled from: H264Reader.java */
    /* renamed from: e7.p$b */
    public static final class b {

        /* renamed from: a */
        public final InterfaceC6086n0 f86020a;

        /* renamed from: b */
        public final boolean f86021b;

        /* renamed from: c */
        public final boolean f86022c;

        /* renamed from: d */
        public final SparseArray<C31361a.c> f86023d = new SparseArray<>();

        /* renamed from: e */
        public final SparseArray<C31361a.b> f86024e = new SparseArray<>();

        /* renamed from: f */
        public final C31362b f86025f;

        /* renamed from: g */
        public byte[] f86026g;

        /* renamed from: h */
        public int f86027h;

        /* renamed from: i */
        public int f86028i;

        /* renamed from: j */
        public long f86029j;

        /* renamed from: k */
        public boolean f86030k;

        /* renamed from: l */
        public long f86031l;

        /* renamed from: m */
        public a f86032m;

        /* renamed from: n */
        public a f86033n;

        /* renamed from: o */
        public boolean f86034o;

        /* renamed from: p */
        public long f86035p;

        /* renamed from: q */
        public long f86036q;

        /* renamed from: r */
        public boolean f86037r;

        /* renamed from: s */
        public boolean f86038s;

        /* compiled from: H264Reader.java */
        /* renamed from: e7.p$b$a */
        public static final class a {

            /* renamed from: a */
            public boolean f86039a;

            /* renamed from: b */
            public boolean f86040b;

            /* renamed from: c */
            public C31361a.c f86041c;

            /* renamed from: d */
            public int f86042d;

            /* renamed from: e */
            public int f86043e;

            /* renamed from: f */
            public int f86044f;

            /* renamed from: g */
            public int f86045g;

            /* renamed from: h */
            public boolean f86046h;

            /* renamed from: i */
            public boolean f86047i;

            /* renamed from: j */
            public boolean f86048j;

            /* renamed from: k */
            public boolean f86049k;

            /* renamed from: l */
            public int f86050l;

            /* renamed from: m */
            public int f86051m;

            /* renamed from: n */
            public int f86052n;

            /* renamed from: o */
            public int f86053o;

            /* renamed from: p */
            public int f86054p;

            public a() {
            }

            /* renamed from: b */
            public void m71650b() {
                this.f86040b = false;
                this.f86039a = false;
            }

            /* renamed from: c */
            public final boolean m71651c(a aVar) {
                int i14;
                int i15;
                int i16;
                boolean z14;
                if (!this.f86039a) {
                    return false;
                }
                if (!aVar.f86039a) {
                    return true;
                }
                C31361a.c cVar = (C31361a.c) C4176a.m19078i(this.f86041c);
                C31361a.c cVar2 = (C31361a.c) C4176a.m19078i(aVar.f86041c);
                return (this.f86044f == aVar.f86044f && this.f86045g == aVar.f86045g && this.f86046h == aVar.f86046h && (!this.f86047i || !aVar.f86047i || this.f86048j == aVar.f86048j) && (((i14 = this.f86042d) == (i15 = aVar.f86042d) || (i14 != 0 && i15 != 0)) && (((i16 = cVar.f117490n) != 0 || cVar2.f117490n != 0 || (this.f86051m == aVar.f86051m && this.f86052n == aVar.f86052n)) && ((i16 != 1 || cVar2.f117490n != 1 || (this.f86053o == aVar.f86053o && this.f86054p == aVar.f86054p)) && (z14 = this.f86049k) == aVar.f86049k && (!z14 || this.f86050l == aVar.f86050l))))) ? false : true;
            }

            /* renamed from: d */
            public boolean m71652d() {
                if (!this.f86040b) {
                    return false;
                }
                int i14 = this.f86043e;
                return i14 == 7 || i14 == 2;
            }

            /* renamed from: e */
            public void m71653e(C31361a.c cVar, int i14, int i15, int i16, int i17, boolean z14, boolean z15, boolean z16, boolean z17, int i18, int i19, int i24, int i25, int i26) {
                this.f86041c = cVar;
                this.f86042d = i14;
                this.f86043e = i15;
                this.f86044f = i16;
                this.f86045g = i17;
                this.f86046h = z14;
                this.f86047i = z15;
                this.f86048j = z16;
                this.f86049k = z17;
                this.f86050l = i18;
                this.f86051m = i19;
                this.f86052n = i24;
                this.f86053o = i25;
                this.f86054p = i26;
                this.f86039a = true;
                this.f86040b = true;
            }

            /* renamed from: f */
            public void m71654f(int i14) {
                this.f86043e = i14;
                this.f86040b = true;
            }
        }

        public b(InterfaceC6086n0 interfaceC6086n0, boolean z14, boolean z15) {
            this.f86020a = interfaceC6086n0;
            this.f86021b = z14;
            this.f86022c = z15;
            this.f86032m = new a();
            this.f86033n = new a();
            byte[] bArr = new byte[128];
            this.f86026g = bArr;
            this.f86025f = new C31362b(bArr, 0, 0);
            m71647h();
        }

        /* JADX WARN: Removed duplicated region for block: B:53:0x0109  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x010c  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x0110  */
        /* JADX WARN: Removed duplicated region for block: B:60:0x0123  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x0129  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x0161  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void m71640a(byte[] r24, int r25, int r26) {
            /*
                Method dump skipped, instructions count: 426
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p202e7.C24279p.b.m71640a(byte[], int, int):void");
        }

        /* renamed from: b */
        public void m71641b(long j14) {
            this.f86029j = j14;
            m71644e(0);
            this.f86034o = false;
        }

        /* renamed from: c */
        public boolean m71642c(long j14, int i14, boolean z14) {
            boolean z15 = false;
            if (this.f86028i == 9 || (this.f86022c && this.f86033n.m71651c(this.f86032m))) {
                if (z14 && this.f86034o) {
                    m71644e(i14 + ((int) (j14 - this.f86029j)));
                }
                this.f86035p = this.f86029j;
                this.f86036q = this.f86031l;
                this.f86037r = false;
                this.f86034o = true;
            }
            boolean zM71652d = this.f86021b ? this.f86033n.m71652d() : this.f86038s;
            boolean z16 = this.f86037r;
            int i15 = this.f86028i;
            if (i15 == 5 || (zM71652d && i15 == 1)) {
                z15 = true;
            }
            boolean z17 = z16 | z15;
            this.f86037r = z17;
            return z17;
        }

        /* renamed from: d */
        public boolean m71643d() {
            return this.f86022c;
        }

        /* renamed from: e */
        public final void m71644e(int i14) {
            long j14 = this.f86036q;
            if (j14 == -9223372036854775807L) {
                return;
            }
            boolean z14 = this.f86037r;
            this.f86020a.mo21329e(j14, z14 ? 1 : 0, (int) (this.f86029j - this.f86035p), i14, null);
        }

        /* renamed from: f */
        public void m71645f(C31361a.b bVar) {
            this.f86024e.append(bVar.f117474a, bVar);
        }

        /* renamed from: g */
        public void m71646g(C31361a.c cVar) {
            this.f86023d.append(cVar.f117480d, cVar);
        }

        /* renamed from: h */
        public void m71647h() {
            this.f86030k = false;
            this.f86034o = false;
            this.f86033n.m71650b();
        }

        /* renamed from: i */
        public void m71648i(long j14, int i14, long j15, boolean z14) {
            this.f86028i = i14;
            this.f86031l = j15;
            this.f86029j = j14;
            this.f86038s = z14;
            if (!this.f86021b || i14 != 1) {
                if (!this.f86022c) {
                    return;
                }
                if (i14 != 5 && i14 != 1 && i14 != 2) {
                    return;
                }
            }
            a aVar = this.f86032m;
            this.f86032m = this.f86033n;
            this.f86033n = aVar;
            aVar.m71650b();
            this.f86027h = 0;
            this.f86030k = true;
        }
    }

    public C24279p(C24260d0 c24260d0, boolean z14, boolean z15) {
        this.f86005a = c24260d0;
        this.f86006b = z14;
        this.f86007c = z15;
    }

    /* renamed from: f */
    private void m71636f() {
        C4176a.m19078i(this.f86014j);
        C4197k0.m19260i(this.f86015k);
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: a */
    public void mo71527a(C4212y c4212y) {
        m71636f();
        int iM19409f = c4212y.m19409f();
        int iM19410g = c4212y.m19410g();
        byte[] bArrM19408e = c4212y.m19408e();
        this.f86011g += c4212y.m19404a();
        this.f86014j.m27025b(c4212y, c4212y.m19404a());
        while (true) {
            int iM93435c = C31361a.m93435c(bArrM19408e, iM19409f, iM19410g, this.f86012h);
            if (iM93435c == iM19410g) {
                this.m71638h(bArrM19408e, iM19409f, iM19410g);
                return;
            }
            int iM93438f = C31361a.m93438f(bArrM19408e, iM93435c);
            int i14 = iM93435c - iM19409f;
            if (i14 > 0) {
                this.m71638h(bArrM19408e, iM19409f, iM93435c);
            }
            int i15 = iM19410g - iM93435c;
            long j14 = this.f86011g - i15;
            C24279p c24279p = this;
            c24279p.m71637g(j14, i15, i14 < 0 ? -i14 : 0, this.f86017m);
            c24279p.m71639i(j14, iM93438f, c24279p.f86017m);
            iM19409f = iM93435c + 3;
            this = c24279p;
        }
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: b */
    public void mo71528b() {
        this.f86011g = 0L;
        this.f86018n = false;
        this.f86017m = -9223372036854775807L;
        C31361a.m93433a(this.f86012h);
        this.f86008d.m71682d();
        this.f86009e.m71682d();
        this.f86010f.m71682d();
        b bVar = this.f86015k;
        if (bVar != null) {
            bVar.m71647h();
        }
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: c */
    public void mo71529c(InterfaceC6095s interfaceC6095s, InterfaceC24270i0.d dVar) {
        dVar.m71603a();
        this.f86013i = dVar.m71604b();
        InterfaceC6086n0 interfaceC6086n0Mo21255m = interfaceC6095s.mo21255m(dVar.m71605c(), 2);
        this.f86014j = interfaceC6086n0Mo21255m;
        this.f86015k = new b(interfaceC6086n0Mo21255m, this.f86006b, this.f86007c);
        this.f86005a.m71539b(interfaceC6095s, dVar);
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: d */
    public void mo71530d(long j14, int i14) {
        this.f86017m = j14;
        this.f86018n |= (i14 & 2) != 0;
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: e */
    public void mo71531e(boolean z14) {
        m71636f();
        if (z14) {
            this.f86015k.m71641b(this.f86011g);
        }
    }

    /* renamed from: g */
    public final void m71637g(long j14, int i14, int i15, long j15) {
        if (!this.f86016l || this.f86015k.m71643d()) {
            this.f86008d.m71680b(i15);
            this.f86009e.m71680b(i15);
            if (this.f86016l) {
                if (this.f86008d.m71681c()) {
                    C24284u c24284u = this.f86008d;
                    this.f86015k.m71646g(C31361a.m93444l(c24284u.f86126d, 3, c24284u.f86127e));
                    this.f86008d.m71682d();
                } else if (this.f86009e.m71681c()) {
                    C24284u c24284u2 = this.f86009e;
                    this.f86015k.m71645f(C31361a.m93442j(c24284u2.f86126d, 3, c24284u2.f86127e));
                    this.f86009e.m71682d();
                }
            } else if (this.f86008d.m71681c() && this.f86009e.m71681c()) {
                ArrayList arrayList = new ArrayList();
                C24284u c24284u3 = this.f86008d;
                arrayList.add(Arrays.copyOf(c24284u3.f86126d, c24284u3.f86127e));
                C24284u c24284u4 = this.f86009e;
                arrayList.add(Arrays.copyOf(c24284u4.f86126d, c24284u4.f86127e));
                C24284u c24284u5 = this.f86008d;
                C31361a.c cVarM93444l = C31361a.m93444l(c24284u5.f86126d, 3, c24284u5.f86127e);
                C24284u c24284u6 = this.f86009e;
                C31361a.b bVarM93442j = C31361a.m93442j(c24284u6.f86126d, 3, c24284u6.f86127e);
                this.f86014j.mo21330f(new C4165a.b().m18919W(this.f86013i).m18931i0("video/avc").m18908L(C4184e.m19123a(cVarM93444l.f117477a, cVarM93444l.f117478b, cVarM93444l.f117479c)).m18938p0(cVarM93444l.f117482f).m18917U(cVarM93444l.f117483g).m18909M(new C24013j.b().m70662d(cVarM93444l.f117493q).m70661c(cVarM93444l.f117494r).m70663e(cVarM93444l.f117495s).m70665g(cVarM93444l.f117485i + 8).m70660b(cVarM93444l.f117486j + 8).m70659a()).m18927e0(cVarM93444l.f117484h).m18920X(arrayList).m18904H());
                this.f86016l = true;
                this.f86015k.m71646g(cVarM93444l);
                this.f86015k.m71645f(bVarM93442j);
                this.f86008d.m71682d();
                this.f86009e.m71682d();
            }
        }
        if (this.f86010f.m71680b(i15)) {
            C24284u c24284u7 = this.f86010f;
            this.f86019o.m19399S(this.f86010f.f86126d, C31361a.m93449q(c24284u7.f86126d, c24284u7.f86127e));
            this.f86019o.m19401U(4);
            this.f86005a.m71538a(j15, this.f86019o);
        }
        if (this.f86015k.m71642c(j14, i14, this.f86016l)) {
            this.f86018n = false;
        }
    }

    /* renamed from: h */
    public final void m71638h(byte[] bArr, int i14, int i15) {
        if (!this.f86016l || this.f86015k.m71643d()) {
            this.f86008d.m71679a(bArr, i14, i15);
            this.f86009e.m71679a(bArr, i14, i15);
        }
        this.f86010f.m71679a(bArr, i14, i15);
        this.f86015k.m71640a(bArr, i14, i15);
    }

    /* renamed from: i */
    public final void m71639i(long j14, int i14, long j15) {
        if (!this.f86016l || this.f86015k.m71643d()) {
            this.f86008d.m71683e(i14);
            this.f86009e.m71683e(i14);
        }
        this.f86010f.m71683e(i14);
        this.f86015k.m71648i(j14, i14, j15, this.f86018n);
    }
}
