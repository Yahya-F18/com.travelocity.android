package com.expedia.productsearchresults.data;

import com.expedia.bookings.extensions.LocalDateGraphQLExtensionKt;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.cars.utils.CarConstants;
import com.expedia.data.UniversalSearchParams;
import com.expedia.data.cars.CarUniversalSearchParams;
import com.expedia.data.lodging.LodgingSearchParams;
import kotlin.Metadata;
import kotlin.OneKeyLoyaltyBannerInput;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.CoordinatesInput;
import md0.DateRangeInput;
import md0.DestinationInput;
import md0.SearchContextInput;
import md0.xx1;
import md0.zl2;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: OneKeyBannerProvider.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0001H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u0015\u0010\n\u001a\u0004\u0018\u00010\t*\u00020\u0000H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u0015\u0010\r\u001a\u0004\u0018\u00010\f*\u00020\u0000H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u0000H\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/data/UniversalSearchParams;", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", CarConstants.KEY_LINE_OF_BUSINESS, "Ltp1/w0;", "provideOneKeyBannerInput", "(Lcom/expedia/data/UniversalSearchParams;Lcom/expedia/bookings/platformfeatures/LineOfBusiness;)Ltp1/w0;", "Lmd0/xx1;", "mapToLineOfBusinessDomain", "(Lcom/expedia/bookings/platformfeatures/LineOfBusiness;)Lmd0/xx1;", "Lmd0/g73;", "provideSearchContextInput", "(Lcom/expedia/data/UniversalSearchParams;)Lmd0/g73;", "Lmd0/af0;", "provideDestinationInput", "(Lcom/expedia/data/UniversalSearchParams;)Lmd0/af0;", "", "provideUseLoyaltyCurrency", "(Lcom/expedia/data/UniversalSearchParams;)Z", "product-search-results_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class OneKeyBannerProviderKt {

    /* compiled from: OneKeyBannerProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LineOfBusiness.values().length];
            try {
                iArr[LineOfBusiness.HOTELS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LineOfBusiness.CARS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final xx1 mapToLineOfBusinessDomain(LineOfBusiness lineOfBusiness) {
        int i14 = WhenMappings.$EnumSwitchMapping$0[lineOfBusiness.ordinal()];
        return i14 != 1 ? i14 != 2 ? xx1.f206412p : xx1.f206404h : xx1.f206408l;
    }

    private static final DestinationInput provideDestinationInput(UniversalSearchParams universalSearchParams) {
        CoordinatesInput coordinatesInput = null;
        if (!(universalSearchParams instanceof LodgingSearchParams)) {
            if (universalSearchParams instanceof CarUniversalSearchParams) {
                return new DestinationInput(null, null, null, null, null, null, AbstractC46506w0.INSTANCE.m146519c(CollectionsKt.firstOrNull(((CarUniversalSearchParams) universalSearchParams).getDestination())), 63, null);
            }
            return null;
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        LodgingSearchParams lodgingSearchParams = (LodgingSearchParams) universalSearchParams;
        LodgingSearchParams.LatLng coordinates = lodgingSearchParams.getCoordinates();
        if (coordinates != null) {
            coordinatesInput = new CoordinatesInput(coordinates.getLat(), coordinates.getLong());
        }
        return new DestinationInput(companion.m146519c(coordinatesInput), null, null, companion.m146519c(lodgingSearchParams.getSelectedHotelId()), null, companion.m146519c(lodgingSearchParams.getRegionId()), companion.m146519c(CollectionsKt.firstOrNull(lodgingSearchParams.getDestination())), 22, null);
    }

    @NotNull
    public static final OneKeyLoyaltyBannerInput provideOneKeyBannerInput(@NotNull UniversalSearchParams universalSearchParams, @NotNull LineOfBusiness lineOfBusiness) {
        Intrinsics.checkNotNullParameter(universalSearchParams, "<this>");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        return new OneKeyLoyaltyBannerInput(provideUseLoyaltyCurrency(universalSearchParams), zl2.f207722r, mapToLineOfBusinessDomain(lineOfBusiness), null, provideSearchContextInput(universalSearchParams));
    }

    private static final SearchContextInput provideSearchContextInput(UniversalSearchParams universalSearchParams) {
        LocalDate endDate = universalSearchParams.getEndDate();
        LocalDate startDate = universalSearchParams.getStartDate();
        if (endDate == null || startDate == null) {
            return null;
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new SearchContextInput(companion.m146519c(new DateRangeInput(LocalDateGraphQLExtensionKt.toDateInput(endDate), LocalDateGraphQLExtensionKt.toDateInput(startDate))), companion.m146519c(provideDestinationInput(universalSearchParams)));
    }

    private static final boolean provideUseLoyaltyCurrency(UniversalSearchParams universalSearchParams) {
        if (universalSearchParams instanceof LodgingSearchParams) {
            return ((LodgingSearchParams) universalSearchParams).getShopWithPoints();
        }
        if (universalSearchParams instanceof CarUniversalSearchParams) {
            return ((CarUniversalSearchParams) universalSearchParams).getShopWithPoints();
        }
        return false;
    }
}
