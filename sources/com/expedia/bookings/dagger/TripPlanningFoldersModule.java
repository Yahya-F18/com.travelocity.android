package com.expedia.bookings.dagger;

import com.expedia.bookings.car.utils.CarDateTimeFormatter;
import com.expedia.bookings.car.utils.CarDateTimeFormatterImpl;
import com.expedia.bookings.tripplanning.TripPlanningFoldersTracking;
import com.expedia.bookings.tripplanning.crosssell.TripPlanningHotelXSellTracking;
import com.expedia.bookings.tripplanning.hotel.HotelSearchCardTracking;
import com.expedia.bookings.utils.navigation.CarRouter;
import com.expedia.bookings.utils.navigation.CarRouterImpl;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripPlanningFoldersModule.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\bH'J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u000bH'J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\bH'¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/dagger/TripPlanningFoldersModule;", "", "bindsCarRouter", "Lcom/expedia/bookings/utils/navigation/CarRouter;", "impl", "Lcom/expedia/bookings/utils/navigation/CarRouterImpl;", "bindsTripPlanningHotelXSellTracking", "Lcom/expedia/bookings/tripplanning/crosssell/TripPlanningHotelXSellTracking;", "Lcom/expedia/bookings/tripplanning/TripPlanningFoldersTracking;", "bindsDateTimeFormatter", "Lcom/expedia/bookings/car/utils/CarDateTimeFormatter;", "Lcom/expedia/bookings/car/utils/CarDateTimeFormatterImpl;", "bindsHotelSearchCardTracking", "Lcom/expedia/bookings/tripplanning/hotel/HotelSearchCardTracking;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface TripPlanningFoldersModule {
    @NotNull
    CarRouter bindsCarRouter(@NotNull CarRouterImpl impl);

    @NotNull
    CarDateTimeFormatter bindsDateTimeFormatter(@NotNull CarDateTimeFormatterImpl impl);

    @NotNull
    HotelSearchCardTracking bindsHotelSearchCardTracking(@NotNull TripPlanningFoldersTracking impl);

    @NotNull
    TripPlanningHotelXSellTracking bindsTripPlanningHotelXSellTracking(@NotNull TripPlanningFoldersTracking impl);
}
