package com.expedia.bookings.services;

import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.data.hotels.IHotelCreateTripParams;
import com.expedia.bookings.data.hotels.IHotelCreateTripResponse;
import com.expedia.cars.utils.Navigation;
import kotlin.Metadata;
import md0.PropertySearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: IHotelServices.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J%\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/services/IHotelServices;", "", "Lcom/expedia/bookings/data/hotels/IHotelCreateTripParams;", "createTripParams", "Lws3/x;", "Lcom/expedia/bookings/data/hotels/IHotelCreateTripResponse;", "observer", "Lxs3/c;", "createTrip", "(Lcom/expedia/bookings/data/hotels/IHotelCreateTripParams;Lws3/x;)Lxs3/c;", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", Navigation.CAR_SEARCH_PARAMS, "Lmd0/w23;", "createPropertySearchCriteriaInput", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;)Lmd0/w23;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface IHotelServices {
    @NotNull
    PropertySearchCriteriaInput createPropertySearchCriteriaInput(@NotNull HotelSearchParams params);

    @NotNull
    InterfaceC83962c createTrip(@NotNull IHotelCreateTripParams createTripParams, @NotNull InterfaceC80856x<IHotelCreateTripResponse> observer);
}
