package androidx.media3.exoplayer;

import androidx.media3.common.util.C4176a;

/* compiled from: SeekParameters.java */
/* renamed from: androidx.media3.exoplayer.m2 */
/* loaded from: classes.dex */
public final class C4382m2 {

    /* renamed from: c */
    public static final C4382m2 f24201c;

    /* renamed from: d */
    public static final C4382m2 f24202d;

    /* renamed from: e */
    public static final C4382m2 f24203e;

    /* renamed from: f */
    public static final C4382m2 f24204f;

    /* renamed from: g */
    public static final C4382m2 f24205g;

    /* renamed from: a */
    public final long f24206a;

    /* renamed from: b */
    public final long f24207b;

    static {
        C4382m2 c4382m2 = new C4382m2(0L, 0L);
        f24201c = c4382m2;
        f24202d = new C4382m2(Long.MAX_VALUE, Long.MAX_VALUE);
        f24203e = new C4382m2(Long.MAX_VALUE, 0L);
        f24204f = new C4382m2(0L, Long.MAX_VALUE);
        f24205g = c4382m2;
    }

    public C4382m2(long j14, long j15) {
        C4176a.m19070a(j14 >= 0);
        C4176a.m19070a(j15 >= 0);
        this.f24206a = j14;
        this.f24207b = j15;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0051 A[RETURN] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long m20627a(long r8, long r10, long r12) {
        /*
            r7 = this;
            long r2 = r7.f24206a
            r0 = 0
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 != 0) goto Lf
            long r4 = r7.f24207b
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 != 0) goto Lf
            return r8
        Lf:
            r4 = -9223372036854775808
            r0 = r8
            long r8 = androidx.media3.common.util.C4197k0.m19280o1(r0, r2, r4)
            long r2 = r7.f24207b
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            long r2 = androidx.media3.common.util.C4197k0.m19239b(r0, r2, r4)
            int r7 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            r4 = 0
            r5 = 1
            if (r7 > 0) goto L2d
            int r7 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r7 > 0) goto L2d
            r7 = r5
            goto L2e
        L2d:
            r7 = r4
        L2e:
            int r6 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r6 > 0) goto L37
            int r2 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r2 > 0) goto L37
            r4 = r5
        L37:
            if (r7 == 0) goto L4c
            if (r4 == 0) goto L4c
            long r7 = r10 - r0
            long r7 = java.lang.Math.abs(r7)
            long r0 = r12 - r0
            long r0 = java.lang.Math.abs(r0)
            int r7 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r7 > 0) goto L51
            goto L4e
        L4c:
            if (r7 == 0) goto L4f
        L4e:
            return r10
        L4f:
            if (r4 == 0) goto L52
        L51:
            return r12
        L52:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.C4382m2.m20627a(long, long, long):long");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C4382m2.class == obj.getClass()) {
            C4382m2 c4382m2 = (C4382m2) obj;
            if (this.f24206a == c4382m2.f24206a && this.f24207b == c4382m2.f24207b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((int) this.f24206a) * 31) + ((int) this.f24207b);
    }
}
