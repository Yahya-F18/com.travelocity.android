package p760y0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SnapshotIdSet.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u001b\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"", "", "value", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "([II)I", "runtime_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: y0.o */
/* loaded from: classes.dex */
public final class C84460o {
    /* renamed from: a */
    public static final int m265812a(@NotNull int[] iArr, int i14) {
        int length = iArr.length - 1;
        int i15 = 0;
        while (i15 <= length) {
            int i16 = (i15 + length) >>> 1;
            int i17 = iArr[i16];
            if (i14 > i17) {
                i15 = i16 + 1;
            } else {
                if (i14 >= i17) {
                    return i16;
                }
                length = i16 - 1;
            }
        }
        return -(i15 + 1);
    }
}
