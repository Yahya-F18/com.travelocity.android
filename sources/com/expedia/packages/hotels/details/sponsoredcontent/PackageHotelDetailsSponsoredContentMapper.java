package com.expedia.packages.hotels.details.sponsoredcontent;

import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.hotels.deeplink.HotelExtras;
import kotlin.Metadata;
import md0.SponsoredContentContextInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageHotelDetailsSponsoredContentMapper.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/packages/hotels/details/sponsoredcontent/PackageHotelDetailsSponsoredContentMapper;", "", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", HotelExtras.EXTRA_HOTEL_SEARCH_PARAMS, "Lmd0/sl3;", "toSponsoredContentContext", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;)Lmd0/sl3;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface PackageHotelDetailsSponsoredContentMapper {
    @NotNull
    SponsoredContentContextInput toSponsoredContentContext(@NotNull HotelSearchParams hotelSearchParams);
}
