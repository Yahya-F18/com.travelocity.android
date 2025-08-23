package com.expedia.bookings.tripplanning.hotel;

import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.navigation.HotelLauncher;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.tripplanning.searchcard.TripPlanningSearchCardDataItem;
import com.expedia.bookings.utils.time.LocaleBasedDateFormatUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: TripPlanningHotelSearchCardFactory.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ \u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/hotel/TripPlanningHotelSearchCardFactory;", "", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "hotelSearchCardTracking", "Lcom/expedia/bookings/tripplanning/hotel/HotelSearchCardTracking;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/tripplanning/hotel/HotelSearchCardTracking;)V", "create", "Lcom/expedia/bookings/tripplanning/searchcard/TripPlanningSearchCardDataItem;", "searchParams", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "location", "", "launcher", "Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;", "getSubtitle", "startDate", "endDate", "guests", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TripPlanningHotelSearchCardFactory {
    public static final int $stable = 8;

    @NotNull
    private final HotelSearchCardTracking hotelSearchCardTracking;

    @NotNull
    private final StringSource stringSource;

    public TripPlanningHotelSearchCardFactory(@NotNull StringSource stringSource, @NotNull HotelSearchCardTracking hotelSearchCardTracking) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(hotelSearchCardTracking, "hotelSearchCardTracking");
        this.stringSource = stringSource;
        this.hotelSearchCardTracking = hotelSearchCardTracking;
    }

    private final String getSubtitle(String startDate, String endDate, String guests) {
        return this.stringSource.template(C9869R.string.recent_search_destination_card_TEMPLATE).put("startdate", startDate).put("enddate", endDate).put("guests", guests).format().toString();
    }

    @NotNull
    public final TripPlanningSearchCardDataItem create(@NotNull HotelSearchParams searchParams, @NotNull String location, @NotNull HotelLauncher launcher) {
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        LocalDate checkIn = searchParams.getCheckIn();
        Intrinsics.m123812g(checkIn);
        String strLocalDateToMMMd = LocaleBasedDateFormatUtils.localDateToMMMd(checkIn);
        LocalDate checkOut = searchParams.getCheckOut();
        Intrinsics.m123812g(checkOut);
        String strLocalDateToMMMd2 = LocaleBasedDateFormatUtils.localDateToMMMd(checkOut);
        int adults = searchParams.getAdults() + searchParams.getChildren().size();
        String strFetchQuantityString = this.stringSource.fetchQuantityString(C10001R.plurals.number_of_guests, adults, Integer.valueOf(adults));
        TripPlanningHotelSearchCardViewModel tripPlanningHotelSearchCardViewModel = new TripPlanningHotelSearchCardViewModel(this.stringSource.fetch(C9869R.string.trip_planning_folder_hotel_search_card_title_see_all_stays), getSubtitle(strLocalDateToMMMd, strLocalDateToMMMd2, strFetchQuantityString), this.stringSource.template(C9869R.string.recent_search_destination_card_cont_desc_TEMPLATE).put("city", location).put("startdate", strLocalDateToMMMd).put("enddate", strLocalDateToMMMd2).put("guests", strFetchQuantityString).format().toString(), launcher, this.hotelSearchCardTracking);
        tripPlanningHotelSearchCardViewModel.setHotelSearchParams(searchParams);
        return new TripPlanningSearchCardDataItem(2, tripPlanningHotelSearchCardViewModel);
    }
}
