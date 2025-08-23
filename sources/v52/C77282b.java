package v52;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsShoppingOfferContent;
import p714wr.FlightsShoppingTextSectionFragment;

/* compiled from: FlightsSecondarySectionContentData.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lwr/oc;", "Lv52/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwr/oc;)Lv52/a;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v52.b */
/* loaded from: classes19.dex */
public final class C77282b {
    @NotNull
    /* renamed from: a */
    public static final FlightsSecondarySectionContentData m242563a(@NotNull FlightsShoppingOfferContent flightsShoppingOfferContent) {
        Intrinsics.checkNotNullParameter(flightsShoppingOfferContent, "<this>");
        FlightsShoppingTextSectionFragment flightsShoppingTextSectionFragment = flightsShoppingOfferContent.m254818b().get(1).getFlightsShoppingTextSectionFragment();
        return new FlightsSecondarySectionContentData(flightsShoppingTextSectionFragment != null ? C77288h.m242578a(flightsShoppingTextSectionFragment) : null, flightsShoppingOfferContent.m254818b().get(0).getFlightsShoppingTimeLine());
    }
}
