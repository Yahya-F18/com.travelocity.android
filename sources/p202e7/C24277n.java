package p202e7;

import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4212y;
import java.util.Arrays;
import p037b6.InterfaceC6086n0;
import p037b6.InterfaceC6095s;
import p202e7.InterfaceC24270i0;
import p279h5.C31361a;

/* compiled from: H262Reader.java */
/* renamed from: e7.n */
/* loaded from: classes12.dex */
public final class C24277n implements InterfaceC24276m {

    /* renamed from: q */
    public static final double[] f85957q = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* renamed from: a */
    public String f85958a;

    /* renamed from: b */
    public InterfaceC6086n0 f85959b;

    /* renamed from: c */
    public final C24274k0 f85960c;

    /* renamed from: d */
    public final C4212y f85961d;

    /* renamed from: e */
    public final C24284u f85962e;

    /* renamed from: f */
    public final boolean[] f85963f;

    /* renamed from: g */
    public final a f85964g;

    /* renamed from: h */
    public long f85965h;

    /* renamed from: i */
    public boolean f85966i;

    /* renamed from: j */
    public boolean f85967j;

    /* renamed from: k */
    public long f85968k;

    /* renamed from: l */
    public long f85969l;

    /* renamed from: m */
    public long f85970m;

    /* renamed from: n */
    public long f85971n;

    /* renamed from: o */
    public boolean f85972o;

    /* renamed from: p */
    public boolean f85973p;

    /* compiled from: H262Reader.java */
    /* renamed from: e7.n$a */
    public static final class a {

        /* renamed from: e */
        public static final byte[] f85974e = {0, 0, 1};

        /* renamed from: a */
        public boolean f85975a;

        /* renamed from: b */
        public int f85976b;

        /* renamed from: c */
        public int f85977c;

        /* renamed from: d */
        public byte[] f85978d;

        public a(int i14) {
            this.f85978d = new byte[i14];
        }

        /* renamed from: a */
        public void m71625a(byte[] bArr, int i14, int i15) {
            if (this.f85975a) {
                int i16 = i15 - i14;
                byte[] bArr2 = this.f85978d;
                int length = bArr2.length;
                int i17 = this.f85976b;
                if (length < i17 + i16) {
                    this.f85978d = Arrays.copyOf(bArr2, (i17 + i16) * 2);
                }
                System.arraycopy(bArr, i14, this.f85978d, this.f85976b, i16);
                this.f85976b += i16;
            }
        }

        /* renamed from: b */
        public boolean m71626b(int i14, int i15) {
            if (this.f85975a) {
                int i16 = this.f85976b - i15;
                this.f85976b = i16;
                if (this.f85977c != 0 || i14 != 181) {
                    this.f85975a = false;
                    return true;
                }
                this.f85977c = i16;
            } else if (i14 == 179) {
                this.f85975a = true;
            }
            byte[] bArr = f85974e;
            m71625a(bArr, 0, bArr.length);
            return false;
        }

        /* renamed from: c */
        public void m71627c() {
            this.f85975a = false;
            this.f85976b = 0;
            this.f85977c = 0;
        }
    }

    public C24277n() {
        this(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0098  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.util.Pair<androidx.media3.common.C4165a, java.lang.Long> m71624f(p202e7.C24277n.a r8, java.lang.String r9) {
        /*
            byte[] r0 = r8.f85978d
            int r1 = r8.f85976b
            byte[] r0 = java.util.Arrays.copyOf(r0, r1)
            r1 = 4
            r2 = r0[r1]
            r2 = r2 & 255(0xff, float:3.57E-43)
            r3 = 5
            r4 = r0[r3]
            r5 = r4 & 255(0xff, float:3.57E-43)
            r6 = 6
            r6 = r0[r6]
            r6 = r6 & 255(0xff, float:3.57E-43)
            int r2 = r2 << r1
            int r5 = r5 >> r1
            r2 = r2 | r5
            r4 = r4 & 15
            int r4 = r4 << 8
            r4 = r4 | r6
            r5 = 7
            r6 = r0[r5]
            r6 = r6 & 240(0xf0, float:3.36E-43)
            int r6 = r6 >> r1
            r7 = 2
            if (r6 == r7) goto L3e
            r7 = 3
            if (r6 == r7) goto L38
            if (r6 == r1) goto L30
            r1 = 1065353216(0x3f800000, float:1.0)
            goto L44
        L30:
            int r1 = r4 * 121
            float r1 = (float) r1
            int r6 = r2 * 100
        L35:
            float r6 = (float) r6
            float r1 = r1 / r6
            goto L44
        L38:
            int r1 = r4 * 16
            float r1 = (float) r1
            int r6 = r2 * 9
            goto L35
        L3e:
            int r1 = r4 * 4
            float r1 = (float) r1
            int r6 = r2 * 3
            goto L35
        L44:
            androidx.media3.common.a$b r6 = new androidx.media3.common.a$b
            r6.<init>()
            androidx.media3.common.a$b r9 = r6.m18919W(r9)
            java.lang.String r6 = "video/mpeg2"
            androidx.media3.common.a$b r9 = r9.m18931i0(r6)
            androidx.media3.common.a$b r9 = r9.m18938p0(r2)
            androidx.media3.common.a$b r9 = r9.m18917U(r4)
            androidx.media3.common.a$b r9 = r9.m18927e0(r1)
            java.util.List r1 = java.util.Collections.singletonList(r0)
            androidx.media3.common.a$b r9 = r9.m18920X(r1)
            androidx.media3.common.a r9 = r9.m18904H()
            r1 = r0[r5]
            r1 = r1 & 15
            int r1 = r1 + (-1)
            if (r1 < 0) goto L98
            double[] r2 = p202e7.C24277n.f85957q
            int r4 = r2.length
            if (r1 >= r4) goto L98
            r1 = r2[r1]
            int r8 = r8.f85977c
            int r8 = r8 + 9
            r8 = r0[r8]
            r0 = r8 & 96
            int r0 = r0 >> r3
            r8 = r8 & 31
            if (r0 == r8) goto L90
            double r3 = (double) r0
            r5 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r3 = r3 + r5
            int r8 = r8 + 1
            double r5 = (double) r8
            double r3 = r3 / r5
            double r1 = r1 * r3
        L90:
            r3 = 4696837146684686336(0x412e848000000000, double:1000000.0)
            double r3 = r3 / r1
            long r0 = (long) r3
            goto L9a
        L98:
            r0 = 0
        L9a:
            java.lang.Long r8 = java.lang.Long.valueOf(r0)
            android.util.Pair r8 = android.util.Pair.create(r9, r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p202e7.C24277n.m71624f(e7.n$a, java.lang.String):android.util.Pair");
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0142  */
    @Override // p202e7.InterfaceC24276m
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo71527a(androidx.media3.common.util.C4212y r20) {
        /*
            Method dump skipped, instructions count: 329
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p202e7.C24277n.mo71527a(androidx.media3.common.util.y):void");
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: b */
    public void mo71528b() {
        C31361a.m93433a(this.f85963f);
        this.f85964g.m71627c();
        C24284u c24284u = this.f85962e;
        if (c24284u != null) {
            c24284u.m71682d();
        }
        this.f85965h = 0L;
        this.f85966i = false;
        this.f85969l = -9223372036854775807L;
        this.f85971n = -9223372036854775807L;
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: c */
    public void mo71529c(InterfaceC6095s interfaceC6095s, InterfaceC24270i0.d dVar) {
        dVar.m71603a();
        this.f85958a = dVar.m71604b();
        this.f85959b = interfaceC6095s.mo21255m(dVar.m71605c(), 2);
        C24274k0 c24274k0 = this.f85960c;
        if (c24274k0 != null) {
            c24274k0.m71622b(interfaceC6095s, dVar);
        }
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: d */
    public void mo71530d(long j14, int i14) {
        this.f85969l = j14;
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: e */
    public void mo71531e(boolean z14) {
        C4176a.m19078i(this.f85959b);
        if (z14) {
            boolean z15 = this.f85972o;
            this.f85959b.mo21329e(this.f85971n, z15 ? 1 : 0, (int) (this.f85965h - this.f85970m), 0, null);
        }
    }

    public C24277n(C24274k0 c24274k0) {
        this.f85960c = c24274k0;
        this.f85963f = new boolean[4];
        this.f85964g = new a(128);
        if (c24274k0 != null) {
            this.f85962e = new C24284u(178, 128);
            this.f85961d = new C4212y();
        } else {
            this.f85962e = null;
            this.f85961d = null;
        }
        this.f85969l = -9223372036854775807L;
        this.f85971n = -9223372036854775807L;
    }
}
