package p422m2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: MathUtils.android.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ%\u0010\f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\tJ5\u0010\n\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lm2/d;", "", "<init>", "()V", "", "start", "stop", "amount", "b", "(FFF)F", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "value", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "rangeMin", "rangeMax", "valueMin", "valueMax", "(FFFFF)F", "ui-unit_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: m2.d */
/* loaded from: classes.dex */
public final class C45974d {

    /* renamed from: a */
    @NotNull
    public static final C45974d f184838a = new C45974d();

    /* renamed from: a */
    public final float m144842a(float rangeMin, float rangeMax, float valueMin, float valueMax, float value) {
        return m144843b(rangeMin, rangeMax, Math.max(0.0f, Math.min(1.0f, m144844c(valueMin, valueMax, value))));
    }

    /* renamed from: b */
    public final float m144843b(float start, float stop, float amount) {
        return start + ((stop - start) * amount);
    }

    /* renamed from: c */
    public final float m144844c(float a14, float b14, float value) {
        if (a14 == b14) {
            return 0.0f;
        }
        return (value - a14) / (b14 - a14);
    }
}
