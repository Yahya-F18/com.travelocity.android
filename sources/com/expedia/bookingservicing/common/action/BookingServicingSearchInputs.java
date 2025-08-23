package com.expedia.bookingservicing.common.action;

import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.cars.utils.Navigation;
import com.expedia.flights.shared.FlightsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.ud1;
import org.jetbrains.annotations.NotNull;
import re.BookingServicingStrategyType;

/* compiled from: BookingServicingAction.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0013J^\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0013J\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0011J\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b'\u0010\u0013R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010&\u001a\u0004\b(\u0010\u0013R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010)\u001a\u0004\b*\u0010\u0016R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b,\u0010\u0018R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010-\u001a\u0004\b.\u0010\u001aR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010&\u001a\u0004\b/\u0010\u0013¨\u00060"}, m122960d2 = {"Lcom/expedia/bookingservicing/common/action/BookingServicingSearchInputs;", "", "", FlightsConstants.LEG_NUMBER, "", CancelUrlParams.obid, "jcid", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", Navigation.CAR_SEARCH_PARAMS, "Lre/yd;", "strategyType", "Lmd0/ud1;", "tripType", "tripId", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/flights/FlightSearchParams;Lre/yd;Lmd0/ud1;Ljava/lang/String;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "component4", "()Lcom/expedia/bookings/data/flights/FlightSearchParams;", "component5", "()Lre/yd;", "component6", "()Lmd0/ud1;", "component7", "copy", "(ILjava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/flights/FlightSearchParams;Lre/yd;Lmd0/ud1;Ljava/lang/String;)Lcom/expedia/bookingservicing/common/action/BookingServicingSearchInputs;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getLegNumber", "Ljava/lang/String;", "getObid", "getJcid", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", "getParams", "Lre/yd;", "getStrategyType", "Lmd0/ud1;", "getTripType", "getTripId", "BookingServicing_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class BookingServicingSearchInputs {
    public static final int $stable = 8;
    private final String jcid;
    private final int legNumber;

    @NotNull
    private final String obid;
    private final FlightSearchParams params;

    @NotNull
    private final BookingServicingStrategyType strategyType;
    private final String tripId;
    private final ud1 tripType;

    public BookingServicingSearchInputs(int i14, @NotNull String obid, String str, FlightSearchParams flightSearchParams, @NotNull BookingServicingStrategyType strategyType, ud1 ud1Var, String str2) {
        Intrinsics.checkNotNullParameter(obid, "obid");
        Intrinsics.checkNotNullParameter(strategyType, "strategyType");
        this.legNumber = i14;
        this.obid = obid;
        this.jcid = str;
        this.params = flightSearchParams;
        this.strategyType = strategyType;
        this.tripType = ud1Var;
        this.tripId = str2;
    }

    public static /* synthetic */ BookingServicingSearchInputs copy$default(BookingServicingSearchInputs bookingServicingSearchInputs, int i14, String str, String str2, FlightSearchParams flightSearchParams, BookingServicingStrategyType bookingServicingStrategyType, ud1 ud1Var, String str3, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = bookingServicingSearchInputs.legNumber;
        }
        if ((i15 & 2) != 0) {
            str = bookingServicingSearchInputs.obid;
        }
        if ((i15 & 4) != 0) {
            str2 = bookingServicingSearchInputs.jcid;
        }
        if ((i15 & 8) != 0) {
            flightSearchParams = bookingServicingSearchInputs.params;
        }
        if ((i15 & 16) != 0) {
            bookingServicingStrategyType = bookingServicingSearchInputs.strategyType;
        }
        if ((i15 & 32) != 0) {
            ud1Var = bookingServicingSearchInputs.tripType;
        }
        if ((i15 & 64) != 0) {
            str3 = bookingServicingSearchInputs.tripId;
        }
        ud1 ud1Var2 = ud1Var;
        String str4 = str3;
        BookingServicingStrategyType bookingServicingStrategyType2 = bookingServicingStrategyType;
        String str5 = str2;
        return bookingServicingSearchInputs.copy(i14, str, str5, flightSearchParams, bookingServicingStrategyType2, ud1Var2, str4);
    }

    /* renamed from: component1, reason: from getter */
    public final int getLegNumber() {
        return this.legNumber;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getObid() {
        return this.obid;
    }

    /* renamed from: component3, reason: from getter */
    public final String getJcid() {
        return this.jcid;
    }

    /* renamed from: component4, reason: from getter */
    public final FlightSearchParams getParams() {
        return this.params;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final BookingServicingStrategyType getStrategyType() {
        return this.strategyType;
    }

    /* renamed from: component6, reason: from getter */
    public final ud1 getTripType() {
        return this.tripType;
    }

    /* renamed from: component7, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    @NotNull
    public final BookingServicingSearchInputs copy(int legNumber, @NotNull String obid, String jcid, FlightSearchParams params, @NotNull BookingServicingStrategyType strategyType, ud1 tripType, String tripId) {
        Intrinsics.checkNotNullParameter(obid, "obid");
        Intrinsics.checkNotNullParameter(strategyType, "strategyType");
        return new BookingServicingSearchInputs(legNumber, obid, jcid, params, strategyType, tripType, tripId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingSearchInputs)) {
            return false;
        }
        BookingServicingSearchInputs bookingServicingSearchInputs = (BookingServicingSearchInputs) other;
        return this.legNumber == bookingServicingSearchInputs.legNumber && Intrinsics.m123810e(this.obid, bookingServicingSearchInputs.obid) && Intrinsics.m123810e(this.jcid, bookingServicingSearchInputs.jcid) && Intrinsics.m123810e(this.params, bookingServicingSearchInputs.params) && Intrinsics.m123810e(this.strategyType, bookingServicingSearchInputs.strategyType) && this.tripType == bookingServicingSearchInputs.tripType && Intrinsics.m123810e(this.tripId, bookingServicingSearchInputs.tripId);
    }

    public final String getJcid() {
        return this.jcid;
    }

    public final int getLegNumber() {
        return this.legNumber;
    }

    @NotNull
    public final String getObid() {
        return this.obid;
    }

    public final FlightSearchParams getParams() {
        return this.params;
    }

    @NotNull
    public final BookingServicingStrategyType getStrategyType() {
        return this.strategyType;
    }

    public final String getTripId() {
        return this.tripId;
    }

    public final ud1 getTripType() {
        return this.tripType;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.legNumber) * 31) + this.obid.hashCode()) * 31;
        String str = this.jcid;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        FlightSearchParams flightSearchParams = this.params;
        int iHashCode3 = (((iHashCode2 + (flightSearchParams == null ? 0 : flightSearchParams.hashCode())) * 31) + this.strategyType.hashCode()) * 31;
        ud1 ud1Var = this.tripType;
        int iHashCode4 = (iHashCode3 + (ud1Var == null ? 0 : ud1Var.hashCode())) * 31;
        String str2 = this.tripId;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BookingServicingSearchInputs(legNumber=" + this.legNumber + ", obid=" + this.obid + ", jcid=" + this.jcid + ", params=" + this.params + ", strategyType=" + this.strategyType + ", tripType=" + this.tripType + ", tripId=" + this.tripId + ")";
    }

    public /* synthetic */ BookingServicingSearchInputs(int i14, String str, String str2, FlightSearchParams flightSearchParams, BookingServicingStrategyType bookingServicingStrategyType, ud1 ud1Var, String str3, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, str, str2, flightSearchParams, bookingServicingStrategyType, (i15 & 32) != 0 ? null : ud1Var, (i15 & 64) != 0 ? null : str3);
    }
}
