package kotlin;

import com.expedia.cars.search.suggestion.CarSuggestionAdapterViewModel;
import com.expedia.hotels.constants.HotelErrorTrackingConstantsKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18515R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: getIconValue.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"", "id", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)I", "help-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: o72.h */
/* loaded from: classes19.dex */
public final class C57063h {
    /* renamed from: a */
    public static final int m177912a(@NotNull String id4) {
        Intrinsics.checkNotNullParameter(id4, "id");
        return StringsKt.m130301U(id4, "flights", false, 2, null) ? C18515R.drawable.icon__lob_flights : StringsKt.m130301U(id4, CarSuggestionAdapterViewModel.LINE_OF_BUSINESS, false, 2, null) ? C18515R.drawable.icon__lob_cars : StringsKt.m130301U(id4, "insurance", false, 2, null) ? C18515R.drawable.icon__insurance : StringsKt.m130301U(id4, HotelErrorTrackingConstantsKt.HOTELV2_LOB, false, 2, null) ? C18515R.drawable.icon__lob_hotels : C18515R.drawable.icon__lob_activities;
    }
}
