package com.expedia.bookings.itin.tripstore.data.extensions;

import com.expedia.bookings.itin.tripstore.data.ItinCar;
import com.expedia.bookings.itin.tripstore.data.ItinCruise;
import com.expedia.bookings.itin.tripstore.data.ItinFlight;
import com.expedia.bookings.itin.tripstore.data.ItinHotel;
import com.expedia.bookings.itin.tripstore.data.ItinLx;
import com.expedia.bookings.itin.tripstore.data.ItinRail;
import com.expedia.bookings.itin.tripstore.data.TripProducts;
import com.expedia.cars.search.suggestion.CarSuggestionAdapterViewModel;
import com.expedia.hotels.constants.HotelErrorTrackingConstantsKt;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripExtensions.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0003H\u0016R\u001a\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0006R\u001a\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0006R\u001a\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0006R\u001a\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0006¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/extensions/HasProducts;", "", HotelErrorTrackingConstantsKt.HOTELV2_LOB, "", "Lcom/expedia/bookings/itin/tripstore/data/ItinHotel;", "getHotels", "()Ljava/util/List;", "flights", "Lcom/expedia/bookings/itin/tripstore/data/ItinFlight;", "getFlights", "activities", "Lcom/expedia/bookings/itin/tripstore/data/ItinLx;", "getActivities", CarSuggestionAdapterViewModel.LINE_OF_BUSINESS, "Lcom/expedia/bookings/itin/tripstore/data/ItinCar;", "getCars", "cruises", "Lcom/expedia/bookings/itin/tripstore/data/ItinCruise;", "getCruises", "rails", "Lcom/expedia/bookings/itin/tripstore/data/ItinRail;", "getRails", "listOfTripProducts", "Lcom/expedia/bookings/itin/tripstore/data/TripProducts;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface HasProducts {

    /* compiled from: TripExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        @NotNull
        public static List<TripProducts> listOfTripProducts(@NotNull HasProducts hasProducts) {
            return TripExtensionsKt.makeListOfTripProducts(hasProducts);
        }
    }

    List<ItinLx> getActivities();

    List<ItinCar> getCars();

    List<ItinCruise> getCruises();

    List<ItinFlight> getFlights();

    List<ItinHotel> getHotels();

    List<ItinRail> getRails();

    @NotNull
    List<TripProducts> listOfTripProducts();
}
