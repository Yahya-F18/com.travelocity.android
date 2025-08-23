package com.expedia.bookings.itin.tripstore.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinCruise.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B±\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014\u0012\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0005HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010>\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014HÆ\u0003J\u0011\u0010?\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0018HÆ\u0003JÓ\u0001\u0010A\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÆ\u0001J\u0013\u0010B\u001a\u00020C2\b\u0010D\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010E\u001a\u00020FHÖ\u0001J\t\u0010G\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001cR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001cR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001cR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001cR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001cR\u0019\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0019\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b.\u0010-R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b/\u00100¨\u0006H"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/ItinCruise;", "Lcom/expedia/bookings/itin/tripstore/data/ItinProduct;", "uniqueID", "", "bookingStatus", "Lcom/expedia/bookings/itin/tripstore/data/BookingStatus;", "destination", "cruiseLineName", "cruiseLineCode", "shipName", "departureDateAbbreviated", "returnDateAbbreviated", "departurePort", "Lcom/expedia/bookings/itin/tripstore/data/Port;", "disembarkationPort", "startTime", "Lcom/expedia/bookings/itin/tripstore/data/ItinTime;", "endTime", "shipImageUrl", "adultPassengers", "", "", "childPassengers", "pricingSummary", "Lcom/expedia/bookings/itin/tripstore/data/PricingSummary;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/itin/tripstore/data/BookingStatus;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/itin/tripstore/data/Port;Lcom/expedia/bookings/itin/tripstore/data/Port;Lcom/expedia/bookings/itin/tripstore/data/ItinTime;Lcom/expedia/bookings/itin/tripstore/data/ItinTime;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/expedia/bookings/itin/tripstore/data/PricingSummary;)V", "getUniqueID", "()Ljava/lang/String;", "getBookingStatus", "()Lcom/expedia/bookings/itin/tripstore/data/BookingStatus;", "getDestination", "getCruiseLineName", "getCruiseLineCode", "getShipName", "getDepartureDateAbbreviated", "getReturnDateAbbreviated", "getDeparturePort", "()Lcom/expedia/bookings/itin/tripstore/data/Port;", "getDisembarkationPort", "getStartTime", "()Lcom/expedia/bookings/itin/tripstore/data/ItinTime;", "getEndTime", "getShipImageUrl", "getAdultPassengers", "()Ljava/util/List;", "getChildPassengers", "getPricingSummary", "()Lcom/expedia/bookings/itin/tripstore/data/PricingSummary;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ItinCruise implements ItinProduct {
    private final List<Object> adultPassengers;

    @NotNull
    private final BookingStatus bookingStatus;
    private final List<Object> childPassengers;
    private final String cruiseLineCode;
    private final String cruiseLineName;
    private final String departureDateAbbreviated;
    private final Port departurePort;
    private final String destination;
    private final Port disembarkationPort;
    private final ItinTime endTime;
    private final PricingSummary pricingSummary;
    private final String returnDateAbbreviated;
    private final String shipImageUrl;
    private final String shipName;
    private final ItinTime startTime;
    private final String uniqueID;

    public ItinCruise(String str, @NotNull BookingStatus bookingStatus, String str2, String str3, String str4, String str5, String str6, String str7, Port port, Port port2, ItinTime itinTime, ItinTime itinTime2, String str8, List<? extends Object> list, List<? extends Object> list2, PricingSummary pricingSummary) {
        Intrinsics.checkNotNullParameter(bookingStatus, "bookingStatus");
        this.uniqueID = str;
        this.bookingStatus = bookingStatus;
        this.destination = str2;
        this.cruiseLineName = str3;
        this.cruiseLineCode = str4;
        this.shipName = str5;
        this.departureDateAbbreviated = str6;
        this.returnDateAbbreviated = str7;
        this.departurePort = port;
        this.disembarkationPort = port2;
        this.startTime = itinTime;
        this.endTime = itinTime2;
        this.shipImageUrl = str8;
        this.adultPassengers = list;
        this.childPassengers = list2;
        this.pricingSummary = pricingSummary;
    }

    /* renamed from: component1, reason: from getter */
    public final String getUniqueID() {
        return this.uniqueID;
    }

    /* renamed from: component10, reason: from getter */
    public final Port getDisembarkationPort() {
        return this.disembarkationPort;
    }

    /* renamed from: component11, reason: from getter */
    public final ItinTime getStartTime() {
        return this.startTime;
    }

    /* renamed from: component12, reason: from getter */
    public final ItinTime getEndTime() {
        return this.endTime;
    }

    /* renamed from: component13, reason: from getter */
    public final String getShipImageUrl() {
        return this.shipImageUrl;
    }

    public final List<Object> component14() {
        return this.adultPassengers;
    }

    public final List<Object> component15() {
        return this.childPassengers;
    }

    /* renamed from: component16, reason: from getter */
    public final PricingSummary getPricingSummary() {
        return this.pricingSummary;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final BookingStatus getBookingStatus() {
        return this.bookingStatus;
    }

    /* renamed from: component3, reason: from getter */
    public final String getDestination() {
        return this.destination;
    }

    /* renamed from: component4, reason: from getter */
    public final String getCruiseLineName() {
        return this.cruiseLineName;
    }

    /* renamed from: component5, reason: from getter */
    public final String getCruiseLineCode() {
        return this.cruiseLineCode;
    }

    /* renamed from: component6, reason: from getter */
    public final String getShipName() {
        return this.shipName;
    }

    /* renamed from: component7, reason: from getter */
    public final String getDepartureDateAbbreviated() {
        return this.departureDateAbbreviated;
    }

    /* renamed from: component8, reason: from getter */
    public final String getReturnDateAbbreviated() {
        return this.returnDateAbbreviated;
    }

    /* renamed from: component9, reason: from getter */
    public final Port getDeparturePort() {
        return this.departurePort;
    }

    @NotNull
    public final ItinCruise copy(String uniqueID, @NotNull BookingStatus bookingStatus, String destination, String cruiseLineName, String cruiseLineCode, String shipName, String departureDateAbbreviated, String returnDateAbbreviated, Port departurePort, Port disembarkationPort, ItinTime startTime, ItinTime endTime, String shipImageUrl, List<? extends Object> adultPassengers, List<? extends Object> childPassengers, PricingSummary pricingSummary) {
        Intrinsics.checkNotNullParameter(bookingStatus, "bookingStatus");
        return new ItinCruise(uniqueID, bookingStatus, destination, cruiseLineName, cruiseLineCode, shipName, departureDateAbbreviated, returnDateAbbreviated, departurePort, disembarkationPort, startTime, endTime, shipImageUrl, adultPassengers, childPassengers, pricingSummary);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItinCruise)) {
            return false;
        }
        ItinCruise itinCruise = (ItinCruise) other;
        return Intrinsics.m123810e(this.uniqueID, itinCruise.uniqueID) && this.bookingStatus == itinCruise.bookingStatus && Intrinsics.m123810e(this.destination, itinCruise.destination) && Intrinsics.m123810e(this.cruiseLineName, itinCruise.cruiseLineName) && Intrinsics.m123810e(this.cruiseLineCode, itinCruise.cruiseLineCode) && Intrinsics.m123810e(this.shipName, itinCruise.shipName) && Intrinsics.m123810e(this.departureDateAbbreviated, itinCruise.departureDateAbbreviated) && Intrinsics.m123810e(this.returnDateAbbreviated, itinCruise.returnDateAbbreviated) && Intrinsics.m123810e(this.departurePort, itinCruise.departurePort) && Intrinsics.m123810e(this.disembarkationPort, itinCruise.disembarkationPort) && Intrinsics.m123810e(this.startTime, itinCruise.startTime) && Intrinsics.m123810e(this.endTime, itinCruise.endTime) && Intrinsics.m123810e(this.shipImageUrl, itinCruise.shipImageUrl) && Intrinsics.m123810e(this.adultPassengers, itinCruise.adultPassengers) && Intrinsics.m123810e(this.childPassengers, itinCruise.childPassengers) && Intrinsics.m123810e(this.pricingSummary, itinCruise.pricingSummary);
    }

    public final List<Object> getAdultPassengers() {
        return this.adultPassengers;
    }

    @NotNull
    public final BookingStatus getBookingStatus() {
        return this.bookingStatus;
    }

    public final List<Object> getChildPassengers() {
        return this.childPassengers;
    }

    public final String getCruiseLineCode() {
        return this.cruiseLineCode;
    }

    public final String getCruiseLineName() {
        return this.cruiseLineName;
    }

    public final String getDepartureDateAbbreviated() {
        return this.departureDateAbbreviated;
    }

    public final Port getDeparturePort() {
        return this.departurePort;
    }

    public final String getDestination() {
        return this.destination;
    }

    public final Port getDisembarkationPort() {
        return this.disembarkationPort;
    }

    @Override // com.expedia.bookings.itin.tripstore.data.ItinProduct
    public ItinTime getEndTime() {
        return this.endTime;
    }

    public final PricingSummary getPricingSummary() {
        return this.pricingSummary;
    }

    public final String getReturnDateAbbreviated() {
        return this.returnDateAbbreviated;
    }

    public final String getShipImageUrl() {
        return this.shipImageUrl;
    }

    public final String getShipName() {
        return this.shipName;
    }

    @Override // com.expedia.bookings.itin.tripstore.data.ItinProduct
    public ItinTime getStartTime() {
        return this.startTime;
    }

    @Override // com.expedia.bookings.itin.tripstore.data.ItinProduct
    public String getUniqueID() {
        return this.uniqueID;
    }

    public int hashCode() {
        String str = this.uniqueID;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.bookingStatus.hashCode()) * 31;
        String str2 = this.destination;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.cruiseLineName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.cruiseLineCode;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.shipName;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.departureDateAbbreviated;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.returnDateAbbreviated;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Port port = this.departurePort;
        int iHashCode8 = (iHashCode7 + (port == null ? 0 : port.hashCode())) * 31;
        Port port2 = this.disembarkationPort;
        int iHashCode9 = (iHashCode8 + (port2 == null ? 0 : port2.hashCode())) * 31;
        ItinTime itinTime = this.startTime;
        int iHashCode10 = (iHashCode9 + (itinTime == null ? 0 : itinTime.hashCode())) * 31;
        ItinTime itinTime2 = this.endTime;
        int iHashCode11 = (iHashCode10 + (itinTime2 == null ? 0 : itinTime2.hashCode())) * 31;
        String str8 = this.shipImageUrl;
        int iHashCode12 = (iHashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31;
        List<Object> list = this.adultPassengers;
        int iHashCode13 = (iHashCode12 + (list == null ? 0 : list.hashCode())) * 31;
        List<Object> list2 = this.childPassengers;
        int iHashCode14 = (iHashCode13 + (list2 == null ? 0 : list2.hashCode())) * 31;
        PricingSummary pricingSummary = this.pricingSummary;
        return iHashCode14 + (pricingSummary != null ? pricingSummary.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ItinCruise(uniqueID=" + this.uniqueID + ", bookingStatus=" + this.bookingStatus + ", destination=" + this.destination + ", cruiseLineName=" + this.cruiseLineName + ", cruiseLineCode=" + this.cruiseLineCode + ", shipName=" + this.shipName + ", departureDateAbbreviated=" + this.departureDateAbbreviated + ", returnDateAbbreviated=" + this.returnDateAbbreviated + ", departurePort=" + this.departurePort + ", disembarkationPort=" + this.disembarkationPort + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", shipImageUrl=" + this.shipImageUrl + ", adultPassengers=" + this.adultPassengers + ", childPassengers=" + this.childPassengers + ", pricingSummary=" + this.pricingSummary + ")";
    }
}
