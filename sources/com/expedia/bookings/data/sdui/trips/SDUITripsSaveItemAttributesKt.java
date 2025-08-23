package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIDate;
import com.expedia.bookings.data.sdui.SDUIDateRange;
import com.expedia.bookings.data.sdui.trips.SDUITripsSaveItemAttributes;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s30.TripCreationMetadata;
import s30.TripsCreateTripFromItem;
import s30.TripsCreateTripFromItemAction;
import s30.TripsOpenSaveToTripDrawerAction;
import s30.TripsSaveItemToTripAction;

/* compiled from: SDUITripsSaveItemAttributes.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0005\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0006¢\u0006\u0004\b\u0002\u0010\u0007\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\b¢\u0006\u0004\b\u0002\u0010\t\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\n¢\u0006\u0004\b\u0002\u0010\u000b¨\u0006\f"}, m122960d2 = {"Ls30/h6$a;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes;", "toSDUITripsItemAttributes", "(Ls30/h6$a;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes;", "Ls30/v0$b;", "(Ls30/v0$b;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes;", "Ls30/g6$b;", "(Ls30/g6$b;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes;", "Ls30/uh$a;", "(Ls30/uh$a;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes;", "Ls30/pk$b;", "(Ls30/pk$b;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes;", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsSaveItemAttributesKt {
    public static final SDUITripsSaveItemAttributes toSDUITripsItemAttributes(@NotNull TripsCreateTripFromItemAction.Attributes attributes) {
        Intrinsics.checkNotNullParameter(attributes, "<this>");
        TripsCreateTripFromItemAction.OnTripsSaveStayAttributes onTripsSaveStayAttributes = attributes.getOnTripsSaveStayAttributes();
        TripsCreateTripFromItemAction.OnTripsSaveActivityAttributes onTripsSaveActivityAttributes = attributes.getOnTripsSaveActivityAttributes();
        ArrayList arrayList = null;
        if (onTripsSaveStayAttributes == null) {
            if (onTripsSaveActivityAttributes == null) {
                return null;
            }
            String regionId = onTripsSaveActivityAttributes.getRegionId();
            TripsCreateTripFromItemAction.DateRange dateRange = onTripsSaveActivityAttributes.getDateRange();
            return new SDUITripsSaveItemAttributes.TripsSaveActivityAttributes(regionId, dateRange != null ? new SDUIDateRange(new SDUIDate(dateRange.getStart().getDay(), dateRange.getStart().getMonth(), dateRange.getStart().getYear()), new SDUIDate(dateRange.getEnd().getDay(), dateRange.getEnd().getMonth(), dateRange.getEnd().getYear())) : null);
        }
        TripsCreateTripFromItemAction.CheckInDate checkInDate = onTripsSaveStayAttributes.getCheckInDate();
        SDUIDate sDUIDate = checkInDate != null ? new SDUIDate(checkInDate.getDay(), checkInDate.getMonth(), checkInDate.getYear()) : null;
        TripsCreateTripFromItemAction.CheckoutDate checkoutDate = onTripsSaveStayAttributes.getCheckoutDate();
        SDUIDate sDUIDate2 = checkoutDate != null ? new SDUIDate(checkoutDate.getDay(), checkoutDate.getMonth(), checkoutDate.getYear()) : null;
        String regionId2 = onTripsSaveStayAttributes.getRegionId();
        List<TripsCreateTripFromItemAction.RoomConfiguration> listM211355d = onTripsSaveStayAttributes.m211355d();
        if (listM211355d != null) {
            List<TripsCreateTripFromItemAction.RoomConfiguration> list = listM211355d;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            for (TripsCreateTripFromItemAction.RoomConfiguration roomConfiguration : list) {
                arrayList.add(new SDUIPropertyRoom(roomConfiguration.m211356a(), roomConfiguration.getNumberOfAdults()));
            }
        }
        return new SDUITripsSaveItemAttributes.TripsSaveStayAttributes(sDUIDate, sDUIDate2, regionId2, arrayList);
    }

    public static final SDUITripsSaveItemAttributes toSDUITripsItemAttributes(@NotNull TripCreationMetadata.Attributes attributes) {
        Intrinsics.checkNotNullParameter(attributes, "<this>");
        TripCreationMetadata.OnTripsSaveStayAttributes onTripsSaveStayAttributes = attributes.getOnTripsSaveStayAttributes();
        TripCreationMetadata.OnTripsSaveActivityAttributes onTripsSaveActivityAttributes = attributes.getOnTripsSaveActivityAttributes();
        ArrayList arrayList = null;
        if (onTripsSaveStayAttributes == null) {
            if (onTripsSaveActivityAttributes == null) {
                return null;
            }
            String regionId = onTripsSaveActivityAttributes.getRegionId();
            TripCreationMetadata.DateRange dateRange = onTripsSaveActivityAttributes.getDateRange();
            return new SDUITripsSaveItemAttributes.TripsSaveActivityAttributes(regionId, dateRange != null ? new SDUIDateRange(new SDUIDate(dateRange.getStart().getDay(), dateRange.getStart().getMonth(), dateRange.getStart().getYear()), new SDUIDate(dateRange.getEnd().getDay(), dateRange.getEnd().getMonth(), dateRange.getEnd().getYear())) : null);
        }
        TripCreationMetadata.CheckInDate checkInDate = onTripsSaveStayAttributes.getCheckInDate();
        SDUIDate sDUIDate = checkInDate != null ? new SDUIDate(checkInDate.getDay(), checkInDate.getMonth(), checkInDate.getYear()) : null;
        TripCreationMetadata.CheckoutDate checkoutDate = onTripsSaveStayAttributes.getCheckoutDate();
        SDUIDate sDUIDate2 = checkoutDate != null ? new SDUIDate(checkoutDate.getDay(), checkoutDate.getMonth(), checkoutDate.getYear()) : null;
        String regionId2 = onTripsSaveStayAttributes.getRegionId();
        List<TripCreationMetadata.RoomConfiguration> listM212681d = onTripsSaveStayAttributes.m212681d();
        if (listM212681d != null) {
            List<TripCreationMetadata.RoomConfiguration> list = listM212681d;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            for (TripCreationMetadata.RoomConfiguration roomConfiguration : list) {
                arrayList.add(new SDUIPropertyRoom(roomConfiguration.m212684a(), roomConfiguration.getNumberOfAdults()));
            }
        }
        return new SDUITripsSaveItemAttributes.TripsSaveStayAttributes(sDUIDate, sDUIDate2, regionId2, arrayList);
    }

    public static final SDUITripsSaveItemAttributes toSDUITripsItemAttributes(@NotNull TripsCreateTripFromItem.Attributes attributes) {
        Intrinsics.checkNotNullParameter(attributes, "<this>");
        TripsCreateTripFromItem.OnTripsSaveStayAttributes onTripsSaveStayAttributes = attributes.getOnTripsSaveStayAttributes();
        TripsCreateTripFromItem.OnTripsSaveActivityAttributes onTripsSaveActivityAttributes = attributes.getOnTripsSaveActivityAttributes();
        ArrayList arrayList = null;
        if (onTripsSaveStayAttributes == null) {
            if (onTripsSaveActivityAttributes == null) {
                return null;
            }
            String regionId = onTripsSaveActivityAttributes.getRegionId();
            TripsCreateTripFromItem.DateRange dateRange = onTripsSaveActivityAttributes.getDateRange();
            return new SDUITripsSaveItemAttributes.TripsSaveActivityAttributes(regionId, dateRange != null ? new SDUIDateRange(new SDUIDate(dateRange.getStart().getDay(), dateRange.getStart().getMonth(), dateRange.getStart().getYear()), new SDUIDate(dateRange.getEnd().getDay(), dateRange.getEnd().getMonth(), dateRange.getEnd().getYear())) : null);
        }
        TripsCreateTripFromItem.CheckInDate checkInDate = onTripsSaveStayAttributes.getCheckInDate();
        SDUIDate sDUIDate = checkInDate != null ? new SDUIDate(checkInDate.getDay(), checkInDate.getMonth(), checkInDate.getYear()) : null;
        TripsCreateTripFromItem.CheckoutDate checkoutDate = onTripsSaveStayAttributes.getCheckoutDate();
        SDUIDate sDUIDate2 = checkoutDate != null ? new SDUIDate(checkoutDate.getDay(), checkoutDate.getMonth(), checkoutDate.getYear()) : null;
        String regionId2 = onTripsSaveStayAttributes.getRegionId();
        List<TripsCreateTripFromItem.RoomConfiguration> listM211247d = onTripsSaveStayAttributes.m211247d();
        if (listM211247d != null) {
            List<TripsCreateTripFromItem.RoomConfiguration> list = listM211247d;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            for (TripsCreateTripFromItem.RoomConfiguration roomConfiguration : list) {
                arrayList.add(new SDUIPropertyRoom(roomConfiguration.m211250a(), roomConfiguration.getNumberOfAdults()));
            }
        }
        return new SDUITripsSaveItemAttributes.TripsSaveStayAttributes(sDUIDate, sDUIDate2, regionId2, arrayList);
    }

    public static final SDUITripsSaveItemAttributes toSDUITripsItemAttributes(@NotNull TripsOpenSaveToTripDrawerAction.Attributes attributes) {
        Intrinsics.checkNotNullParameter(attributes, "<this>");
        TripsOpenSaveToTripDrawerAction.OnTripsSaveStayAttributes onTripsSaveStayAttributes = attributes.getOnTripsSaveStayAttributes();
        TripsOpenSaveToTripDrawerAction.OnTripsSaveActivityAttributes onTripsSaveActivityAttributes = attributes.getOnTripsSaveActivityAttributes();
        TripsOpenSaveToTripDrawerAction.OnTripsSaveFlightSearchAttributes onTripsSaveFlightSearchAttributes = attributes.getOnTripsSaveFlightSearchAttributes();
        ArrayList arrayList = null;
        if (onTripsSaveStayAttributes == null) {
            if (onTripsSaveActivityAttributes != null) {
                String regionId = onTripsSaveActivityAttributes.getRegionId();
                TripsOpenSaveToTripDrawerAction.DateRange dateRange = onTripsSaveActivityAttributes.getDateRange();
                return new SDUITripsSaveItemAttributes.TripsSaveActivityAttributes(regionId, dateRange != null ? new SDUIDateRange(new SDUIDate(dateRange.getStart().getDay(), dateRange.getStart().getMonth(), dateRange.getStart().getYear()), new SDUIDate(dateRange.getEnd().getDay(), dateRange.getEnd().getMonth(), dateRange.getEnd().getYear())) : null);
            }
            if (onTripsSaveFlightSearchAttributes != null) {
                return SDUIFlightSearchCriteriaDataKt.map(onTripsSaveFlightSearchAttributes);
            }
            return null;
        }
        TripsOpenSaveToTripDrawerAction.CheckInDate checkInDate = onTripsSaveStayAttributes.getCheckInDate();
        SDUIDate sDUIDate = checkInDate != null ? new SDUIDate(checkInDate.getDay(), checkInDate.getMonth(), checkInDate.getYear()) : null;
        TripsOpenSaveToTripDrawerAction.CheckoutDate checkoutDate = onTripsSaveStayAttributes.getCheckoutDate();
        SDUIDate sDUIDate2 = checkoutDate != null ? new SDUIDate(checkoutDate.getDay(), checkoutDate.getMonth(), checkoutDate.getYear()) : null;
        String regionId2 = onTripsSaveStayAttributes.getRegionId();
        List<TripsOpenSaveToTripDrawerAction.RoomConfiguration> listM212589d = onTripsSaveStayAttributes.m212589d();
        if (listM212589d != null) {
            List<TripsOpenSaveToTripDrawerAction.RoomConfiguration> list = listM212589d;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            for (TripsOpenSaveToTripDrawerAction.RoomConfiguration roomConfiguration : list) {
                arrayList.add(new SDUIPropertyRoom(roomConfiguration.m212590a(), roomConfiguration.getNumberOfAdults()));
            }
        }
        return new SDUITripsSaveItemAttributes.TripsSaveStayAttributes(sDUIDate, sDUIDate2, regionId2, arrayList);
    }

    public static final SDUITripsSaveItemAttributes toSDUITripsItemAttributes(@NotNull TripsSaveItemToTripAction.Attributes attributes) {
        Intrinsics.checkNotNullParameter(attributes, "<this>");
        TripsSaveItemToTripAction.OnTripsSaveStayAttributes onTripsSaveStayAttributes = attributes.getOnTripsSaveStayAttributes();
        TripsSaveItemToTripAction.OnTripsSaveActivityAttributes onTripsSaveActivityAttributes = attributes.getOnTripsSaveActivityAttributes();
        TripsSaveItemToTripAction.OnTripsSaveFlightSearchAttributes onTripsSaveFlightSearchAttributes = attributes.getOnTripsSaveFlightSearchAttributes();
        ArrayList arrayList = null;
        if (onTripsSaveStayAttributes == null) {
            if (onTripsSaveActivityAttributes != null) {
                String regionId = onTripsSaveActivityAttributes.getRegionId();
                TripsSaveItemToTripAction.DateRange dateRange = onTripsSaveActivityAttributes.getDateRange();
                return new SDUITripsSaveItemAttributes.TripsSaveActivityAttributes(regionId, dateRange != null ? new SDUIDateRange(new SDUIDate(dateRange.getStart().getDay(), dateRange.getStart().getMonth(), dateRange.getStart().getYear()), new SDUIDate(dateRange.getEnd().getDay(), dateRange.getEnd().getMonth(), dateRange.getEnd().getYear())) : null);
            }
            if (onTripsSaveFlightSearchAttributes != null) {
                return SDUIFlightSearchCriteriaDataKt.map(onTripsSaveFlightSearchAttributes);
            }
            return null;
        }
        TripsSaveItemToTripAction.CheckInDate checkInDate = onTripsSaveStayAttributes.getCheckInDate();
        SDUIDate sDUIDate = checkInDate != null ? new SDUIDate(checkInDate.getDay(), checkInDate.getMonth(), checkInDate.getYear()) : null;
        TripsSaveItemToTripAction.CheckoutDate checkoutDate = onTripsSaveStayAttributes.getCheckoutDate();
        SDUIDate sDUIDate2 = checkoutDate != null ? new SDUIDate(checkoutDate.getDay(), checkoutDate.getMonth(), checkoutDate.getYear()) : null;
        String regionId2 = onTripsSaveStayAttributes.getRegionId();
        List<TripsSaveItemToTripAction.RoomConfiguration> listM212139d = onTripsSaveStayAttributes.m212139d();
        if (listM212139d != null) {
            List<TripsSaveItemToTripAction.RoomConfiguration> list = listM212139d;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            for (TripsSaveItemToTripAction.RoomConfiguration roomConfiguration : list) {
                arrayList.add(new SDUIPropertyRoom(roomConfiguration.m212140a(), roomConfiguration.getNumberOfAdults()));
            }
        }
        return new SDUITripsSaveItemAttributes.TripsSaveStayAttributes(sDUIDate, sDUIDate2, regionId2, arrayList);
    }
}
