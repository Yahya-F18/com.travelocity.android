package com.expedia.hotels.searchresults;

import com.expedia.bookings.androidcommon.utils.HotelSettingsProvider;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.extensions.HotelSearchParamsGraphQLExtensionsKt;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.platformfeatures.Log;
import com.expedia.cars.utils.CarConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.PaginationInput;
import md0.PropertySearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import td2.LodgingPropertiesInputState;

/* compiled from: HotelResultsViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0007\u001a\u0004\u0018\u00010\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Ltd2/b;", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", CarConstants.KEY_LINE_OF_BUSINESS, "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "searchParams", "Lcom/expedia/bookings/androidcommon/utils/HotelSettingsProvider;", "hotelSettingsProvider", "convertForMaps", "(Ltd2/b;Lcom/expedia/bookings/platformfeatures/LineOfBusiness;Lcom/expedia/bookings/data/hotels/HotelSearchParams;Lcom/expedia/bookings/androidcommon/utils/HotelSettingsProvider;)Ltd2/b;", "hotels_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class HotelResultsViewModelKt {
    public static final LodgingPropertiesInputState convertForMaps(@NotNull LodgingPropertiesInputState lodgingPropertiesInputState, @NotNull LineOfBusiness lineOfBusiness, HotelSearchParams hotelSearchParams, @NotNull HotelSettingsProvider hotelSettingsProvider) {
        AbstractC46506w0<Integer> abstractC46506w0M150057b;
        Integer numM146515a;
        Intrinsics.checkNotNullParameter(lodgingPropertiesInputState, "<this>");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(hotelSettingsProvider, "hotelSettingsProvider");
        PaginationInput paginationInput = lodgingPropertiesInputState.getPaginationInput();
        if (paginationInput != null && (abstractC46506w0M150057b = paginationInput.m150057b()) != null && (numM146515a = abstractC46506w0M150057b.m146515a()) != null) {
            if (numM146515a.intValue() != 0) {
                numM146515a = null;
            }
            if (numM146515a != null) {
                int iIntValue = numM146515a.intValue();
                AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                PaginationInput paginationInput2 = new PaginationInput(companion.m146518b(Integer.valueOf(hotelSettingsProvider.getSearchPageSize(iIntValue, true))), companion.m146518b(Integer.valueOf(iIntValue)));
                Log.m41488d("New map query input state with page size " + paginationInput2.m150056a() + " and starting index " + paginationInput2.m150057b());
                if (hotelSearchParams != null) {
                    return LodgingPropertiesInputState.m225337b(lodgingPropertiesInputState, (PropertySearchCriteriaInput) HotelSearchParamsGraphQLExtensionsKt.toCriteria$default(hotelSearchParams, paginationInput2, false, 2, null).m146516b(), null, HotelSearchParamsGraphQLExtensionsKt.toProductShoppingCriteriaInput$default(hotelSearchParams, lineOfBusiness, paginationInput2, null, null, 12, null), null, null, paginationInput2, null, 90, null);
                }
            }
        }
        return null;
    }
}
