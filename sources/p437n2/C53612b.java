package p437n2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MathHelpers.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\u001a%\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a%\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"", "start", "stop", "fraction", "b", "(FFF)F", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(IIF)I", "x", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)F", "ui-util_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: n2.b */
/* loaded from: classes.dex */
public final class C53612b {
    /* renamed from: a */
    public static final float m168072a(float f14) {
        float fIntBitsToFloat = Float.intBitsToFloat(((int) ((Float.floatToRawIntBits(f14) & 8589934591L) / 3)) + 709952852);
        float f15 = fIntBitsToFloat - ((fIntBitsToFloat - (f14 / (fIntBitsToFloat * fIntBitsToFloat))) * 0.33333334f);
        return f15 - ((f15 - (f14 / (f15 * f15))) * 0.33333334f);
    }

    /* renamed from: b */
    public static final float m168073b(float f14, float f15, float f16) {
        return ((1 - f16) * f14) + (f16 * f15);
    }

    /* renamed from: c */
    public static final int m168074c(int i14, int i15, float f14) {
        return i14 + ((int) Math.round((i15 - i14) * f14));
    }
}
