package kt1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;

/* compiled from: FloatExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a\u001f\u0010\u0003\u001a\u00020\u0002*\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u0002*\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u001f\u0010\u0006\u001a\u00020\u0002*\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0004\u001a\u001f\u0010\u0007\u001a\u00020\u0002*\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\u0004¨\u0006\b"}, m122960d2 = {"", "compareTo", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Float;Ljava/lang/Float;)Z", "b", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kt1.a */
/* loaded from: classes18.dex */
public final class C41790a {
    /* renamed from: a */
    public static final boolean m131604a(Float f14, Float f15) {
        if (f15 != null) {
            if ((f14 != null ? f14.floatValue() : Float.MIN_VALUE) > f15.floatValue()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public static final boolean m131605b(Float f14, Float f15) {
        if (f15 != null) {
            if ((f14 != null ? f14.floatValue() : Float.MIN_VALUE) >= f15.floatValue()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public static final boolean m131606c(Float f14, Float f15) {
        if (f15 != null) {
            if ((f14 != null ? f14.floatValue() : Float.MAX_VALUE) < f15.floatValue()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public static final boolean m131607d(Float f14, Float f15) {
        if (f15 != null) {
            if ((f14 != null ? f14.floatValue() : Float.MAX_VALUE) <= f15.floatValue()) {
                return true;
            }
        }
        return false;
    }
}
