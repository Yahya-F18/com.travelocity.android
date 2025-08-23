package com.expedia.bookings.data.sdui;

import ke.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.mu3;
import md0.xr3;
import org.jetbrains.annotations.NotNull;
import s30.TripsCustomerNotificationOptionalContextJourneyCriteria;
import s30.TripsCustomerNotificationOptionalContextJourneyCriteriaLocation;
import s30.TripsData;

/* compiled from: SDUIJourneyCriteriaFactory.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0007J\u0017\u0010\t\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000fJ\u0019\u0010\u0011\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIJourneyCriteriaFactoryImpl;", "Lcom/expedia/bookings/data/sdui/SDUIJourneyCriteriaFactory;", "<init>", "()V", "Ls30/h8;", "location", "Lcom/expedia/bookings/data/sdui/SDUIJourneyCriteriaLocation;", "(Ls30/h8;)Lcom/expedia/bookings/data/sdui/SDUIJourneyCriteriaLocation;", "Ls30/z7$a;", "dateRange", "Lcom/expedia/bookings/data/sdui/SDUIDateRange;", "(Ls30/z7$a;)Lcom/expedia/bookings/data/sdui/SDUIDateRange;", "Lke/z;", "date", "Lcom/expedia/bookings/data/sdui/SDUIDate;", "(Lke/z;)Lcom/expedia/bookings/data/sdui/SDUIDate;", "Ls30/m8;", "tripsData", "Lcom/expedia/bookings/data/sdui/SDUIJourneyCriteriaTripsData;", "(Ls30/m8;)Lcom/expedia/bookings/data/sdui/SDUIJourneyCriteriaTripsData;", "Ls30/m8$a;", "flightProduct", "Lcom/expedia/bookings/data/sdui/SDUIFlightProduct;", "(Ls30/m8$a;)Lcom/expedia/bookings/data/sdui/SDUIFlightProduct;", "Ls30/z7;", "journeyCriteria", "Lcom/expedia/bookings/data/sdui/SDUIJourneyCriteria;", "create", "(Ls30/z7;)Lcom/expedia/bookings/data/sdui/SDUIJourneyCriteria;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUIJourneyCriteriaFactoryImpl implements SDUIJourneyCriteriaFactory {
    private final SDUIDate date(Date date) {
        return new SDUIDate(date.getDay(), date.getMonth(), date.getYear());
    }

    private final SDUIDateRange dateRange(TripsCustomerNotificationOptionalContextJourneyCriteria.DateRange dateRange) {
        return new SDUIDateRange(date(dateRange.getStart().getDate()), date(dateRange.getEnd().getDate()));
    }

    private final SDUIFlightProduct flightProduct(TripsData.FlightProduct flightProduct) {
        return new SDUIFlightProduct(flightProduct != null ? flightProduct.m211812a() : null);
    }

    private final SDUIJourneyCriteriaLocation location(TripsCustomerNotificationOptionalContextJourneyCriteriaLocation location) {
        return new SDUIJourneyCriteriaLocation(location.getAirportTLA(), location.getPropertyId(), location.getRegionId());
    }

    private final SDUIJourneyCriteriaTripsData tripsData(TripsData tripsData) {
        TripsData.FlightProduct flightProduct;
        return new SDUIJourneyCriteriaTripsData((tripsData == null || (flightProduct = tripsData.getFlightProduct()) == null) ? null : flightProduct(flightProduct));
    }

    @Override // com.expedia.bookings.data.sdui.SDUIJourneyCriteriaFactory
    @NotNull
    public SDUIJourneyCriteria create(@NotNull TripsCustomerNotificationOptionalContextJourneyCriteria journeyCriteria) {
        TripsData tripsData;
        String rawValue;
        TripsCustomerNotificationOptionalContextJourneyCriteriaLocation tripsCustomerNotificationOptionalContextJourneyCriteriaLocation;
        TripsCustomerNotificationOptionalContextJourneyCriteriaLocation tripsCustomerNotificationOptionalContextJourneyCriteriaLocation2;
        Intrinsics.checkNotNullParameter(journeyCriteria, "journeyCriteria");
        TripsCustomerNotificationOptionalContextJourneyCriteria.DateRange dateRange = journeyCriteria.getDateRange();
        SDUIJourneyCriteriaTripsData sDUIJourneyCriteriaTripsDataTripsData = null;
        SDUIDateRange sDUIDateRangeDateRange = dateRange != null ? dateRange(dateRange) : null;
        TripsCustomerNotificationOptionalContextJourneyCriteria.Origin origin = journeyCriteria.getOrigin();
        SDUIJourneyCriteriaLocation sDUIJourneyCriteriaLocationLocation = (origin == null || (tripsCustomerNotificationOptionalContextJourneyCriteriaLocation2 = origin.getTripsCustomerNotificationOptionalContextJourneyCriteriaLocation()) == null) ? null : location(tripsCustomerNotificationOptionalContextJourneyCriteriaLocation2);
        TripsCustomerNotificationOptionalContextJourneyCriteria.Destination destination = journeyCriteria.getDestination();
        SDUIJourneyCriteriaLocation sDUIJourneyCriteriaLocationLocation2 = (destination == null || (tripsCustomerNotificationOptionalContextJourneyCriteriaLocation = destination.getTripsCustomerNotificationOptionalContextJourneyCriteriaLocation()) == null) ? null : location(tripsCustomerNotificationOptionalContextJourneyCriteriaLocation);
        mu3 tripScheduleChangeStatus = journeyCriteria.getTripScheduleChangeStatus();
        xr3 xr3VarM162455a = (tripScheduleChangeStatus == null || (rawValue = tripScheduleChangeStatus.getRawValue()) == null) ? null : xr3.INSTANCE.m162455a(rawValue);
        TripsCustomerNotificationOptionalContextJourneyCriteria.TripsData tripsData2 = journeyCriteria.getTripsData();
        if (tripsData2 != null && (tripsData = tripsData2.getTripsData()) != null) {
            sDUIJourneyCriteriaTripsDataTripsData = tripsData(tripsData);
        }
        return new SDUIJourneyCriteria(sDUIDateRangeDateRange, sDUIJourneyCriteriaLocationLocation, sDUIJourneyCriteriaLocationLocation2, xr3VarM162455a, sDUIJourneyCriteriaTripsDataTripsData);
    }
}
