package com.expedia.bookings.extensions;

import com.expedia.bookings.data.hotels.GraphQLHotelCreateTripResponse;
import com.expedia.bookings.data.hotels.IHotelCreateTripResponse;
import com.expedia.bookings.utils.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.Date;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import ma.C46469e;
import md0.DateInput;
import md0.PropertyNaturalKeyInput;
import md0.PropertyRoomInput;
import md0.ax1;
import org.jetbrains.annotations.NotNull;
import p348jg.AndroidPropertyCheckoutPrepareCheckoutMutation;
import p755xw.PropertyNaturalKey;
import sy.Offer;

/* compiled from: HotelGraphQLCreateTripExtensions.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0007*\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\r\u001a\u00020\t*\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0013\u0010\u0015\u001a\u00020\u0014*\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lma/e;", "Ljg/a$b;", "", Constants.HOTEL_FILTER_HOTEL_NAME, "Lcom/expedia/bookings/data/hotels/IHotelCreateTripResponse;", "toHotelCreateTripResponse", "(Lma/e;Ljava/lang/String;)Lcom/expedia/bookings/data/hotels/IHotelCreateTripResponse;", "", "Lsy/ca$u;", "Lmd0/t13;", "toPropertyNaturalKeyInputList", "(Ljava/util/List;)Ljava/util/List;", "Lxw/y2;", "toPropertyNaturalKeyInput", "(Lxw/y2;)Lmd0/t13;", "Lke/z;", "Lmd0/fc0;", "toDateInput", "(Lke/z;)Lmd0/fc0;", "Lxw/y2$c;", "Lmd0/u23;", "toPropertyRoomInput", "(Lxw/y2$c;)Lmd0/u23;", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class HotelGraphQLCreateTripExtensionsKt {
    private static final DateInput toDateInput(Date date) {
        return new DateInput(date.getDay(), date.getMonth(), date.getYear());
    }

    @NotNull
    public static final IHotelCreateTripResponse toHotelCreateTripResponse(@NotNull C46469e<AndroidPropertyCheckoutPrepareCheckoutMutation.Data> c46469e, @NotNull String hotelName) {
        Intrinsics.checkNotNullParameter(c46469e, "<this>");
        Intrinsics.checkNotNullParameter(hotelName, "hotelName");
        return new GraphQLHotelCreateTripResponse(c46469e, hotelName);
    }

    private static final PropertyNaturalKeyInput toPropertyNaturalKeyInput(PropertyNaturalKey propertyNaturalKey) {
        DateInput dateInput = toDateInput(propertyNaturalKey.getCheckIn().getDate());
        DateInput dateInput2 = toDateInput(propertyNaturalKey.getCheckOut().getDate());
        String id4 = propertyNaturalKey.getId();
        ax1 inventoryType = propertyNaturalKey.getInventoryType();
        AbstractC46506w0 abstractC46506w0M146519c = AbstractC46506w0.INSTANCE.m146519c(propertyNaturalKey.getNoCreditCard());
        String ratePlanId = propertyNaturalKey.getRatePlanId();
        String roomTypeId = propertyNaturalKey.getRoomTypeId();
        List<PropertyNaturalKey.Room> listM265126j = propertyNaturalKey.m265126j();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM265126j, 10));
        Iterator<T> it = listM265126j.iterator();
        while (it.hasNext()) {
            arrayList.add(toPropertyRoomInput((PropertyNaturalKey.Room) it.next()));
        }
        return new PropertyNaturalKeyInput(null, dateInput, dateInput2, null, id4, inventoryType, null, null, null, abstractC46506w0M146519c, null, ratePlanId, null, arrayList, roomTypeId, AbstractC46506w0.INSTANCE.m146519c(propertyNaturalKey.getShoppingPath()), 5577, null);
    }

    @NotNull
    public static final List<PropertyNaturalKeyInput> toPropertyNaturalKeyInputList(@NotNull List<Offer.PropertyNaturalKey> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<Offer.PropertyNaturalKey> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(toPropertyNaturalKeyInput(((Offer.PropertyNaturalKey) it.next()).getHotelOfferNaturalKey().getPropertyNaturalKey()));
        }
        return arrayList;
    }

    private static final PropertyRoomInput toPropertyRoomInput(PropertyNaturalKey.Room room) {
        return new PropertyRoomInput(room.m265132a(), room.getNumberOfAdults(), null, 4, null);
    }
}
