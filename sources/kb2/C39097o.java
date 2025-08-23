package kb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import eb2.C24453m;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l10.ShoppingSearchCriteriaFragment;
import org.jetbrains.annotations.NotNull;
import s30.FlightSearchCriteria;

/* compiled from: FlightSearchCriteria.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Ls30/w;", "Lkb2/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ls30/w;)Lkb2/n;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kb2.o */
/* loaded from: classes19.dex */
public final class C39097o {
    @NotNull
    /* renamed from: a */
    public static final FlightSearchCriteriaData m116781a(@NotNull FlightSearchCriteria flightSearchCriteria) {
        ShoppingSearchCriteriaFragment shoppingSearchCriteriaFragment;
        Intrinsics.checkNotNullParameter(flightSearchCriteria, "<this>");
        PrimaryFlightCriteriaData primaryFlightCriteriaDataM72234f = C24453m.m72234f(flightSearchCriteria.getPrimary().getPrimaryFlightCriteria());
        FlightSearchCriteria.Secondary secondary = flightSearchCriteria.getSecondary();
        return new FlightSearchCriteriaData(primaryFlightCriteriaDataM72234f, (secondary == null || (shoppingSearchCriteriaFragment = secondary.getShoppingSearchCriteriaFragment()) == null) ? null : C24453m.m72235g(shoppingSearchCriteriaFragment));
    }
}
