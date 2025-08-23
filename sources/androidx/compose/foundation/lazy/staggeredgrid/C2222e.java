package androidx.compose.foundation.lazy.staggeredgrid;

import kotlin.Metadata;

/* compiled from: LazyStaggeredGridCells.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\u001a'\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"", "gridSize", "slotCount", "spacing", "", "b", "(III)[I", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.lazy.staggeredgrid.e */
/* loaded from: classes.dex */
public final class C2222e {
    /* renamed from: b */
    public static final int[] m8302b(int i14, int i15, int i16) {
        int i17;
        int i18 = i14 - (i16 * (i15 - 1));
        int i19 = i18 / i15;
        int i24 = i18 % i15;
        int[] iArr = new int[i15];
        int i25 = 0;
        while (i25 < i15) {
            if (i19 < 0) {
                i17 = 0;
            } else {
                i17 = (i25 < i24 ? 1 : 0) + i19;
            }
            iArr[i25] = i17;
            i25++;
        }
        return iArr;
    }
}
