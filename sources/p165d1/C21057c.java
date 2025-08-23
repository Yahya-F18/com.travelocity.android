package p165d1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: GeometryUtils.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"", "", "digits", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FI)Ljava/lang/String;", "ui-geometry_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: d1.c */
/* loaded from: classes.dex */
public final class C21057c {
    @NotNull
    /* renamed from: a */
    public static final String m61870a(float f14, int i14) {
        if (Float.isNaN(f14)) {
            return "NaN";
        }
        if (Float.isInfinite(f14)) {
            return f14 < 0.0f ? "-Infinity" : "Infinity";
        }
        int iMax = Math.max(i14, 0);
        float fPow = (float) Math.pow(10.0f, iMax);
        float f15 = f14 * fPow;
        int i15 = (int) f15;
        if (f15 - i15 >= 0.5f) {
            i15++;
        }
        float f16 = i15 / fPow;
        return iMax > 0 ? String.valueOf(f16) : String.valueOf((int) f16);
    }
}
