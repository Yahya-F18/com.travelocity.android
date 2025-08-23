package vo3;

import android.util.SparseIntArray;
import androidx.annotation.NonNull;

/* compiled from: FrameMetricsCalculator.java */
/* renamed from: vo3.f */
/* loaded from: classes10.dex */
public class C78150f {

    /* compiled from: FrameMetricsCalculator.java */
    /* renamed from: vo3.f$a */
    public static class a {

        /* renamed from: a */
        public int f320134a;

        /* renamed from: b */
        public int f320135b;

        /* renamed from: c */
        public int f320136c;

        public a(int i14, int i15, int i16) {
            this.f320134a = i14;
            this.f320135b = i15;
            this.f320136c = i16;
        }

        /* renamed from: a */
        public a m245492a(a aVar) {
            return new a(this.f320134a - aVar.m245495d(), this.f320135b - aVar.m245494c(), this.f320136c - aVar.m245493b());
        }

        /* renamed from: b */
        public int m245493b() {
            return this.f320136c;
        }

        /* renamed from: c */
        public int m245494c() {
            return this.f320135b;
        }

        /* renamed from: d */
        public int m245495d() {
            return this.f320134a;
        }
    }

    @NonNull
    /* renamed from: a */
    public static a m245491a(SparseIntArray[] sparseIntArrayArr) {
        int i14;
        int i15;
        SparseIntArray sparseIntArray;
        int i16 = 0;
        if (sparseIntArrayArr == null || (sparseIntArray = sparseIntArrayArr[0]) == null) {
            i14 = 0;
            i15 = 0;
        } else {
            int i17 = 0;
            i14 = 0;
            i15 = 0;
            while (i16 < sparseIntArray.size()) {
                int iKeyAt = sparseIntArray.keyAt(i16);
                int iValueAt = sparseIntArray.valueAt(i16);
                i17 += iValueAt;
                if (iKeyAt > 700) {
                    i15 += iValueAt;
                }
                if (iKeyAt > 16) {
                    i14 += iValueAt;
                }
                i16++;
            }
            i16 = i17;
        }
        return new a(i16, i14, i15);
    }
}
