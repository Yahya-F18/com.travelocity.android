package com.expedia.hotels.extensions;

import com.expedia.bookings.data.hotels.HotelOffersResponse;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelNoCreditCardExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00040\u0003¨\u0006\u0005"}, m122960d2 = {"hasNoCreditCardBooking", "", "Lcom/expedia/bookings/data/hotels/HotelOffersResponse;", "", "Lcom/expedia/bookings/data/hotels/HotelOffersResponse$HotelRoomResponse;", "hotels_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class HotelNoCreditCardExtensionsKt {
    public static final boolean hasNoCreditCardBooking(@NotNull HotelOffersResponse hotelOffersResponse) {
        Intrinsics.checkNotNullParameter(hotelOffersResponse, "<this>");
        List<HotelOffersResponse.HotelRoomResponse> list = hotelOffersResponse.hotelRoomResponse;
        if (list != null) {
            return hasNoCreditCardBooking(list);
        }
        return false;
    }

    public static final boolean hasNoCreditCardBooking(@NotNull List<? extends HotelOffersResponse.HotelRoomResponse> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<? extends HotelOffersResponse.HotelRoomResponse> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            HotelOffersResponse.HotelRoomResponse hotelRoomResponse = ((HotelOffersResponse.HotelRoomResponse) it.next()).payLaterOffer;
            if (hotelRoomResponse == null ? false : hotelRoomResponse.isNoCreditCardBooking) {
                return true;
            }
        }
        return false;
    }
}
