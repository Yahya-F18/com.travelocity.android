package d62;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p584rr.FlightListingsLoadingQuery;
import tr.LoadingListingResultFragment;

/* compiled from: FlightListingsExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lrr/b$c;", "", "Ltr/k$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lrr/b$c;)Ljava/util/List;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: d62.b */
/* loaded from: classes19.dex */
public final class C21291b {
    /* renamed from: a */
    public static final List<LoadingListingResultFragment.PaginationConfig> m62525a(@NotNull FlightListingsLoadingQuery.FlightsSearch flightsSearch) {
        LoadingListingResultFragment loadingListingResultFragment;
        Intrinsics.checkNotNullParameter(flightsSearch, "<this>");
        FlightListingsLoadingQuery.ListingResult listingResult = flightsSearch.getListingResult();
        if (listingResult == null || (loadingListingResultFragment = listingResult.getLoadingListingResultFragment()) == null) {
            return null;
        }
        return loadingListingResultFragment.m233429b();
    }
}
