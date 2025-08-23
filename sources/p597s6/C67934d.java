package p597s6;

import androidx.media3.common.util.C4197k0;
import okio.Segment;

/* compiled from: FixedSampleSizeRechunker.java */
/* renamed from: s6.d */
/* loaded from: classes12.dex */
public final class C67934d {

    /* compiled from: FixedSampleSizeRechunker.java */
    /* renamed from: s6.d$b */
    public static final class b {

        /* renamed from: a */
        public final long[] f271599a;

        /* renamed from: b */
        public final int[] f271600b;

        /* renamed from: c */
        public final int f271601c;

        /* renamed from: d */
        public final long[] f271602d;

        /* renamed from: e */
        public final int[] f271603e;

        /* renamed from: f */
        public final long f271604f;

        public b(long[] jArr, int[] iArr, int i14, long[] jArr2, int[] iArr2, long j14) {
            this.f271599a = jArr;
            this.f271600b = iArr;
            this.f271601c = i14;
            this.f271602d = jArr2;
            this.f271603e = iArr2;
            this.f271604f = j14;
        }
    }

    /* renamed from: a */
    public static b m213258a(int i14, long[] jArr, int[] iArr, long j14) {
        int i15 = Segment.SIZE / i14;
        int iM19266k = 0;
        for (int i16 : iArr) {
            iM19266k += C4197k0.m19266k(i16, i15);
        }
        long[] jArr2 = new long[iM19266k];
        int[] iArr2 = new int[iM19266k];
        long[] jArr3 = new long[iM19266k];
        int[] iArr3 = new int[iM19266k];
        int i17 = 0;
        int i18 = 0;
        int iMax = 0;
        for (int i19 = 0; i19 < iArr.length; i19++) {
            int i24 = iArr[i19];
            long j15 = jArr[i19];
            while (i24 > 0) {
                int iMin = Math.min(i15, i24);
                jArr2[i18] = j15;
                int i25 = i14 * iMin;
                iArr2[i18] = i25;
                iMax = Math.max(iMax, i25);
                jArr3[i18] = i17 * j14;
                iArr3[i18] = 1;
                j15 += iArr2[i18];
                i17 += iMin;
                i24 -= iMin;
                i18++;
            }
        }
        return new b(jArr2, iArr2, iMax, jArr3, iArr3, j14 * i17);
    }
}
