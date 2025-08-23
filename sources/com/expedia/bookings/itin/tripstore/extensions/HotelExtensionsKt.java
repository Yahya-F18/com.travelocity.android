package com.expedia.bookings.itin.tripstore.extensions;

import com.expedia.bookings.itin.tripstore.data.Address;
import com.expedia.bookings.itin.tripstore.data.HotelPropertyInfo;
import com.expedia.bookings.itin.tripstore.data.ItinHotel;
import com.expedia.bookings.itin.tripstore.data.TotalPriceDetails;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0002¨\u0006\u0005"}, m122960d2 = {"isPointOfSaleDifferentFromPointOfSupply", "", "Lcom/expedia/bookings/itin/tripstore/data/ItinHotel;", "buildFullAddress", "", "trips_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class HotelExtensionsKt {
    @NotNull
    public static final String buildFullAddress(@NotNull ItinHotel itinHotel) {
        Address address;
        Address address2;
        Address address3;
        Address address4;
        Address address5;
        Intrinsics.checkNotNullParameter(itinHotel, "<this>");
        HotelPropertyInfo hotelPropertyInfo = itinHotel.getHotelPropertyInfo();
        String postalCode = null;
        String addressLine1 = (hotelPropertyInfo == null || (address5 = hotelPropertyInfo.getAddress()) == null) ? null : address5.getAddressLine1();
        HotelPropertyInfo hotelPropertyInfo2 = itinHotel.getHotelPropertyInfo();
        String city = (hotelPropertyInfo2 == null || (address4 = hotelPropertyInfo2.getAddress()) == null) ? null : address4.getCity();
        HotelPropertyInfo hotelPropertyInfo3 = itinHotel.getHotelPropertyInfo();
        String countrySubdivisionCode = (hotelPropertyInfo3 == null || (address3 = hotelPropertyInfo3.getAddress()) == null) ? null : address3.getCountrySubdivisionCode();
        HotelPropertyInfo hotelPropertyInfo4 = itinHotel.getHotelPropertyInfo();
        String countryCode = (hotelPropertyInfo4 == null || (address2 = hotelPropertyInfo4.getAddress()) == null) ? null : address2.getCountryCode();
        HotelPropertyInfo hotelPropertyInfo5 = itinHotel.getHotelPropertyInfo();
        if (hotelPropertyInfo5 != null && (address = hotelPropertyInfo5.getAddress()) != null) {
            postalCode = address.getPostalCode();
        }
        String[] strArr = {addressLine1, city, countrySubdivisionCode, countryCode, postalCode};
        ArrayList arrayList = new ArrayList();
        for (int i14 = 0; i14 < 5; i14++) {
            String str = strArr[i14];
            if (str != null && !StringsKt.m130339n0(str)) {
                arrayList.add(str);
            }
        }
        return CollectionsKt.m123302E0(arrayList, null, null, null, 0, null, null, 63, null);
    }

    public static final boolean isPointOfSaleDifferentFromPointOfSupply(@NotNull ItinHotel itinHotel) {
        Intrinsics.checkNotNullParameter(itinHotel, "<this>");
        TotalPriceDetails totalPriceDetails = itinHotel.getTotalPriceDetails();
        String totalPOSCurrencyCode = totalPriceDetails != null ? totalPriceDetails.getTotalPOSCurrencyCode() : null;
        TotalPriceDetails totalPriceDetails2 = itinHotel.getTotalPriceDetails();
        String primaryCurrencyCode = totalPriceDetails2 != null ? totalPriceDetails2.getPrimaryCurrencyCode() : null;
        if (totalPOSCurrencyCode == null || primaryCurrencyCode == null) {
            return false;
        }
        return !Intrinsics.m123810e(totalPOSCurrencyCode, primaryCurrencyCode);
    }
}
