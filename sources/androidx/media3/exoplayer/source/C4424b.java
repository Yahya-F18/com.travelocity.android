package androidx.media3.exoplayer.source;

import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.C4350h1;
import androidx.media3.exoplayer.C4373k1;
import androidx.media3.exoplayer.C4382m2;
import androidx.media3.exoplayer.source.ClippingMediaSource;
import androidx.media3.exoplayer.source.InterfaceC4433k;
import java.io.IOException;
import p200e5.C24025v;
import p632u5.C74788i0;
import p632u5.InterfaceC74776c0;
import p728x5.InterfaceC81602y;

/* compiled from: ClippingMediaPeriod.java */
/* renamed from: androidx.media3.exoplayer.source.b */
/* loaded from: classes.dex */
public final class C4424b implements InterfaceC4433k, InterfaceC4433k.a {

    /* renamed from: d */
    public final InterfaceC4433k f24511d;

    /* renamed from: e */
    public InterfaceC4433k.a f24512e;

    /* renamed from: f */
    public a[] f24513f = new a[0];

    /* renamed from: g */
    public long f24514g;

    /* renamed from: h */
    public long f24515h;

    /* renamed from: i */
    public long f24516i;

    /* renamed from: j */
    public ClippingMediaSource.IllegalClippingException f24517j;

    /* compiled from: ClippingMediaPeriod.java */
    /* renamed from: androidx.media3.exoplayer.source.b$a */
    public final class a implements InterfaceC74776c0 {

        /* renamed from: a */
        public final InterfaceC74776c0 f24518a;

        /* renamed from: b */
        public boolean f24519b;

        public a(InterfaceC74776c0 interfaceC74776c0) {
            this.f24518a = interfaceC74776c0;
        }

        @Override // p632u5.InterfaceC74776c0
        /* renamed from: a */
        public int mo21082a(C4350h1 c4350h1, DecoderInputBuffer decoderInputBuffer, int i14) {
            if (C4424b.this.m21074n()) {
                return -3;
            }
            if (this.f24519b) {
                decoderInputBuffer.m135588x(4);
                return -4;
            }
            long jMo21065b = C4424b.this.mo21065b();
            int iMo21082a = this.f24518a.mo21082a(c4350h1, decoderInputBuffer, i14);
            if (iMo21082a == -5) {
                C4165a c4165a = (C4165a) C4176a.m19074e(c4350h1.f23928b);
                int i15 = c4165a.f22757B;
                if (i15 != 0 || c4165a.f22758C != 0) {
                    C4424b c4424b = C4424b.this;
                    if (c4424b.f24515h != 0) {
                        i15 = 0;
                    }
                    c4350h1.f23928b = c4165a.m18866a().m18914R(i15).m18915S(c4424b.f24516i == Long.MIN_VALUE ? c4165a.f22758C : 0).m18904H();
                }
                return -5;
            }
            long j14 = C4424b.this.f24516i;
            if (j14 == Long.MIN_VALUE || ((iMo21082a != -4 || decoderInputBuffer.f23227i < j14) && !(iMo21082a == -3 && jMo21065b == Long.MIN_VALUE && !decoderInputBuffer.f23226h))) {
                return iMo21082a;
            }
            decoderInputBuffer.mo19539m();
            decoderInputBuffer.m135588x(4);
            this.f24519b = true;
            return -4;
        }

        @Override // p632u5.InterfaceC74776c0
        /* renamed from: b */
        public void mo21083b() throws IOException {
            this.f24518a.mo21083b();
        }

        @Override // p632u5.InterfaceC74776c0
        /* renamed from: c */
        public int mo21084c(long j14) {
            if (C4424b.this.m21074n()) {
                return -3;
            }
            return this.f24518a.mo21084c(j14);
        }

        /* renamed from: d */
        public void m21085d() {
            this.f24519b = false;
        }

        @Override // p632u5.InterfaceC74776c0
        public boolean isReady() {
            return !C4424b.this.m21074n() && this.f24518a.isReady();
        }
    }

    public C4424b(InterfaceC4433k interfaceC4433k, boolean z14, long j14, long j15) {
        this.f24511d = interfaceC4433k;
        this.f24514g = z14 ? j14 : -9223372036854775807L;
        this.f24515h = j14;
        this.f24516i = j15;
    }

    /* renamed from: u */
    public static boolean m21064u(long j14, InterfaceC81602y[] interfaceC81602yArr) {
        if (j14 != 0) {
            for (InterfaceC81602y interfaceC81602y : interfaceC81602yArr) {
                if (interfaceC81602y != null) {
                    C4165a c4165aMo21197l = interfaceC81602y.mo21197l();
                    if (!C24025v.m70749a(c4165aMo21197l.f22776l, c4165aMo21197l.f22773i)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k, androidx.media3.exoplayer.source.InterfaceC4443u
    /* renamed from: b */
    public long mo21065b() {
        long jMo21065b = this.f24511d.mo21065b();
        if (jMo21065b != Long.MIN_VALUE) {
            long j14 = this.f24516i;
            if (j14 == Long.MIN_VALUE || jMo21065b < j14) {
                return jMo21065b;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k, androidx.media3.exoplayer.source.InterfaceC4443u
    /* renamed from: c */
    public void mo21066c(long j14) {
        this.f24511d.mo21066c(j14);
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k, androidx.media3.exoplayer.source.InterfaceC4443u
    /* renamed from: d */
    public boolean mo21067d(C4373k1 c4373k1) {
        return this.f24511d.mo21067d(c4373k1);
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k, androidx.media3.exoplayer.source.InterfaceC4443u
    /* renamed from: e */
    public long mo21068e() {
        long jMo21068e = this.f24511d.mo21068e();
        if (jMo21068e != Long.MIN_VALUE) {
            long j14 = this.f24516i;
            if (j14 == Long.MIN_VALUE || jMo21068e < j14) {
                return jMo21068e;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k.a
    /* renamed from: f */
    public void mo20289f(InterfaceC4433k interfaceC4433k) {
        if (this.f24517j != null) {
            return;
        }
        ((InterfaceC4433k.a) C4176a.m19074e(this.f24512e)).mo20289f(this);
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: g */
    public long mo21069g(long j14, C4382m2 c4382m2) {
        long j15 = this.f24515h;
        if (j14 == j15) {
            return j15;
        }
        return this.f24511d.mo21069g(j14, m21073m(j14, c4382m2));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long mo21070h(long r6) {
        /*
            r5 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5.f24514g = r0
            androidx.media3.exoplayer.source.b$a[] r0 = r5.f24513f
            int r1 = r0.length
            r2 = 0
            r3 = r2
        Lc:
            if (r3 >= r1) goto L18
            r4 = r0[r3]
            if (r4 == 0) goto L15
            r4.m21085d()
        L15:
            int r3 = r3 + 1
            goto Lc
        L18:
            androidx.media3.exoplayer.source.k r0 = r5.f24511d
            long r0 = r0.mo21070h(r6)
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 == 0) goto L34
            long r6 = r5.f24515h
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 < 0) goto L35
            long r5 = r5.f24516i
            r3 = -9223372036854775808
            int r7 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r7 == 0) goto L34
            int r5 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r5 > 0) goto L35
        L34:
            r2 = 1
        L35:
            androidx.media3.common.util.C4176a.m19076g(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.source.C4424b.mo21070h(long):long");
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: i */
    public long mo21071i() {
        if (m21074n()) {
            long j14 = this.f24514g;
            this.f24514g = -9223372036854775807L;
            long jMo21071i = mo21071i();
            return jMo21071i != -9223372036854775807L ? jMo21071i : j14;
        }
        long jMo21071i2 = this.f24511d.mo21071i();
        if (jMo21071i2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        C4176a.m19076g(jMo21071i2 >= this.f24515h);
        long j15 = this.f24516i;
        C4176a.m19076g(j15 == Long.MIN_VALUE || jMo21071i2 <= j15);
        return jMo21071i2;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k, androidx.media3.exoplayer.source.InterfaceC4443u
    public boolean isLoading() {
        return this.f24511d.isLoading();
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: l */
    public C74788i0 mo21072l() {
        return this.f24511d.mo21072l();
    }

    /* renamed from: m */
    public final C4382m2 m21073m(long j14, C4382m2 c4382m2) {
        long jM19284q = C4197k0.m19284q(c4382m2.f24206a, 0L, j14 - this.f24515h);
        long j15 = c4382m2.f24207b;
        long j16 = this.f24516i;
        long jM19284q2 = C4197k0.m19284q(j15, 0L, j16 == Long.MIN_VALUE ? Long.MAX_VALUE : j16 - j14);
        return (jM19284q == c4382m2.f24206a && jM19284q2 == c4382m2.f24207b) ? c4382m2 : new C4382m2(jM19284q, jM19284q2);
    }

    /* renamed from: n */
    public boolean m21074n() {
        return this.f24514g != -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4443u.a
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public void mo20298j(InterfaceC4433k interfaceC4433k) {
        ((InterfaceC4433k.a) C4176a.m19074e(this.f24512e)).mo20298j(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005d  */
    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long mo21076p(p728x5.InterfaceC81602y[] r10, boolean[] r11, p632u5.InterfaceC74776c0[] r12, boolean[] r13, long r14) {
        /*
            r9 = this;
            int r0 = r12.length
            androidx.media3.exoplayer.source.b$a[] r0 = new androidx.media3.exoplayer.source.C4424b.a[r0]
            r9.f24513f = r0
            int r0 = r12.length
            u5.c0[] r4 = new p632u5.InterfaceC74776c0[r0]
            r0 = 0
            r1 = r0
        La:
            int r2 = r12.length
            r8 = 0
            if (r1 >= r2) goto L1f
            androidx.media3.exoplayer.source.b$a[] r2 = r9.f24513f
            r3 = r12[r1]
            androidx.media3.exoplayer.source.b$a r3 = (androidx.media3.exoplayer.source.C4424b.a) r3
            r2[r1] = r3
            if (r3 == 0) goto L1a
            u5.c0 r8 = r3.f24518a
        L1a:
            r4[r1] = r8
            int r1 = r1 + 1
            goto La
        L1f:
            androidx.media3.exoplayer.source.k r1 = r9.f24511d
            r2 = r10
            r3 = r11
            r5 = r13
            r6 = r14
            long r10 = r1.mo21076p(r2, r3, r4, r5, r6)
            boolean r13 = r9.m21074n()
            if (r13 == 0) goto L3d
            long r13 = r9.f24515h
            int r15 = (r6 > r13 ? 1 : (r6 == r13 ? 0 : -1))
            if (r15 != 0) goto L3d
            boolean r13 = m21064u(r13, r2)
            if (r13 == 0) goto L3d
            r13 = r10
            goto L42
        L3d:
            r13 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L42:
            r9.f24514g = r13
            int r13 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r13 == 0) goto L5d
            long r13 = r9.f24515h
            int r13 = (r10 > r13 ? 1 : (r10 == r13 ? 0 : -1))
            if (r13 < 0) goto L5b
            long r13 = r9.f24516i
            r1 = -9223372036854775808
            int r15 = (r13 > r1 ? 1 : (r13 == r1 ? 0 : -1))
            if (r15 == 0) goto L5d
            int r13 = (r10 > r13 ? 1 : (r10 == r13 ? 0 : -1))
            if (r13 > 0) goto L5b
            goto L5d
        L5b:
            r13 = r0
            goto L5e
        L5d:
            r13 = 1
        L5e:
            androidx.media3.common.util.C4176a.m19076g(r13)
        L61:
            int r13 = r12.length
            if (r0 >= r13) goto L87
            r13 = r4[r0]
            if (r13 != 0) goto L6d
            androidx.media3.exoplayer.source.b$a[] r13 = r9.f24513f
            r13[r0] = r8
            goto L7e
        L6d:
            androidx.media3.exoplayer.source.b$a[] r14 = r9.f24513f
            r15 = r14[r0]
            if (r15 == 0) goto L77
            u5.c0 r15 = r15.f24518a
            if (r15 == r13) goto L7e
        L77:
            androidx.media3.exoplayer.source.b$a r15 = new androidx.media3.exoplayer.source.b$a
            r15.<init>(r13)
            r14[r0] = r15
        L7e:
            androidx.media3.exoplayer.source.b$a[] r13 = r9.f24513f
            r13 = r13[r0]
            r12[r0] = r13
            int r0 = r0 + 1
            goto L61
        L87:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.source.C4424b.mo21076p(x5.y[], boolean[], u5.c0[], boolean[], long):long");
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: q */
    public void mo21077q() throws IOException {
        ClippingMediaSource.IllegalClippingException illegalClippingException = this.f24517j;
        if (illegalClippingException != null) {
            throw illegalClippingException;
        }
        this.f24511d.mo21077q();
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: r */
    public void mo21078r(InterfaceC4433k.a aVar, long j14) {
        this.f24512e = aVar;
        this.f24511d.mo21078r(this, j14);
    }

    /* renamed from: s */
    public void m21079s(ClippingMediaSource.IllegalClippingException illegalClippingException) {
        this.f24517j = illegalClippingException;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: t */
    public void mo21080t(long j14, boolean z14) {
        this.f24511d.mo21080t(j14, z14);
    }

    /* renamed from: v */
    public void m21081v(long j14, long j15) {
        this.f24515h = j14;
        this.f24516i = j15;
    }
}
