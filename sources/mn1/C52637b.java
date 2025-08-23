package mn1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.checkout.C9031R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Utility.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"", "buildVariant", "", "isDarkMode", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Z)I", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mn1.b */
/* loaded from: classes18.dex */
public final class C52637b {
    /* renamed from: a */
    public static final int m165372a(@NotNull String buildVariant, boolean z14) {
        Intrinsics.checkNotNullParameter(buildVariant, "buildVariant");
        return Intrinsics.m123810e(buildVariant, "hcom") ? z14 ? C9031R.drawable.dark__calendar__hcom : C9031R.drawable.light__calendar__hcom : z14 ? C9031R.drawable.dark__calendar : C9031R.drawable.light__calendar;
    }
}
