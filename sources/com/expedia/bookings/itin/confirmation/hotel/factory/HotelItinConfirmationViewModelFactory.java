package com.expedia.bookings.itin.confirmation.hotel.factory;

import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinHotel;
import com.expedia.hotels.constants.HotelErrorTrackingConstantsKt;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelItinConfirmationViewModelFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003H&¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/hotel/factory/HotelItinConfirmationViewModelFactory;", "", "getHotelProductInfoViewModels", "", "itin", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", HotelErrorTrackingConstantsKt.HOTELV2_LOB, "Lcom/expedia/bookings/itin/tripstore/data/ItinHotel;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface HotelItinConfirmationViewModelFactory {
    @NotNull
    List<Object> getHotelProductInfoViewModels(@NotNull Itin itin, @NotNull List<ItinHotel> hotels);
}
