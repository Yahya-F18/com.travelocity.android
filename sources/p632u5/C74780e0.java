package p632u5;

import android.net.Uri;
import androidx.media3.common.util.C4176a;
import p200e5.AbstractC23998b0;
import p200e5.C24023t;

/* compiled from: SinglePeriodTimeline.java */
/* renamed from: u5.e0 */
/* loaded from: classes.dex */
public final class C74780e0 extends AbstractC23998b0 {

    /* renamed from: s */
    public static final Object f302344s = new Object();

    /* renamed from: t */
    public static final C24023t f302345t = new C24023t.c().m70692d("SinglePeriodTimeline").m70695g(Uri.EMPTY).m70689a();

    /* renamed from: f */
    public final long f302346f;

    /* renamed from: g */
    public final long f302347g;

    /* renamed from: h */
    public final long f302348h;

    /* renamed from: i */
    public final long f302349i;

    /* renamed from: j */
    public final long f302350j;

    /* renamed from: k */
    public final long f302351k;

    /* renamed from: l */
    public final long f302352l;

    /* renamed from: m */
    public final boolean f302353m;

    /* renamed from: n */
    public final boolean f302354n;

    /* renamed from: o */
    public final boolean f302355o;

    /* renamed from: p */
    public final Object f302356p;

    /* renamed from: q */
    public final C24023t f302357q;

    /* renamed from: r */
    public final C24023t.g f302358r;

    public C74780e0(long j14, boolean z14, boolean z15, boolean z16, Object obj, C24023t c24023t) {
        this(j14, j14, 0L, 0L, z14, z15, z16, obj, c24023t);
    }

    @Override // p200e5.AbstractC23998b0
    /* renamed from: b */
    public int mo19571b(Object obj) {
        return f302344s.equals(obj) ? 0 : -1;
    }

    @Override // p200e5.AbstractC23998b0
    /* renamed from: g */
    public AbstractC23998b0.b mo19574g(int i14, AbstractC23998b0.b bVar, boolean z14) {
        C4176a.m19072c(i14, 0, 1);
        return bVar.m70521s(null, z14 ? f302344s : null, 0, this.f302349i, -this.f302351k);
    }

    @Override // p200e5.AbstractC23998b0
    /* renamed from: i */
    public int mo20393i() {
        return 1;
    }

    @Override // p200e5.AbstractC23998b0
    /* renamed from: m */
    public Object mo19577m(int i14) {
        C4176a.m19072c(i14, 0, 1);
        return f302344s;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002e A[PHI: r1
  0x002e: PHI (r1v2 long) = (r1v1 long), (r1v1 long), (r1v1 long), (r1v4 long) binds: [B:3:0x000d, B:5:0x0011, B:7:0x0017, B:12:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p200e5.AbstractC23998b0
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public p200e5.AbstractC23998b0.c mo19578o(int r25, p200e5.AbstractC23998b0.c r26, long r27) {
        /*
            r24 = this;
            r0 = r24
            r1 = 0
            r2 = 1
            r3 = r25
            androidx.media3.common.util.C4176a.m19072c(r3, r1, r2)
            long r1 = r0.f302352l
            boolean r14 = r0.f302354n
            if (r14 == 0) goto L2e
            boolean r3 = r0.f302355o
            if (r3 != 0) goto L2e
            r3 = 0
            int r3 = (r27 > r3 ? 1 : (r27 == r3 ? 0 : -1))
            if (r3 == 0) goto L2e
            long r3 = r0.f302350j
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 != 0) goto L27
        L24:
            r16 = r5
            goto L30
        L27:
            long r1 = r1 + r27
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 <= 0) goto L2e
            goto L24
        L2e:
            r16 = r1
        L30:
            java.lang.Object r4 = p200e5.AbstractC23998b0.c.f84284r
            e5.t r5 = r0.f302357q
            java.lang.Object r6 = r0.f302356p
            long r7 = r0.f302346f
            long r9 = r0.f302347g
            long r11 = r0.f302348h
            boolean r13 = r0.f302353m
            e5.t$g r15 = r0.f302358r
            long r1 = r0.f302350j
            r21 = 0
            r18 = r1
            long r0 = r0.f302351k
            r20 = 0
            r3 = r26
            r22 = r0
            e5.b0$c r0 = r3.m70529g(r4, r5, r6, r7, r9, r11, r13, r14, r15, r16, r18, r20, r21, r22)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p632u5.C74780e0.mo19578o(int, e5.b0$c, long):e5.b0$c");
    }

    @Override // p200e5.AbstractC23998b0
    /* renamed from: p */
    public int mo20394p() {
        return 1;
    }

    public C74780e0(long j14, long j15, long j16, long j17, boolean z14, boolean z15, boolean z16, Object obj, C24023t c24023t) {
        this(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, j14, j15, j16, j17, z14, z15, false, obj, c24023t, z16 ? c24023t.f84567d : null);
    }

    public C74780e0(long j14, long j15, long j16, long j17, long j18, long j19, long j24, boolean z14, boolean z15, boolean z16, Object obj, C24023t c24023t, C24023t.g gVar) {
        this.f302346f = j14;
        this.f302347g = j15;
        this.f302348h = j16;
        this.f302349i = j17;
        this.f302350j = j18;
        this.f302351k = j19;
        this.f302352l = j24;
        this.f302353m = z14;
        this.f302354n = z15;
        this.f302355o = z16;
        this.f302356p = obj;
        this.f302357q = (C24023t) C4176a.m19074e(c24023t);
        this.f302358r = gVar;
    }
}
