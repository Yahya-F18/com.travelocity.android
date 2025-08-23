package com.expedia.bookingservicing.changeBooking.flight.data;

import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingUrlParams.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B}\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J\u0017\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J\u0017\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J\u0017\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u008d\u0001\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u001f\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u001f\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookingservicing/changeBooking/flight/data/BookingServicingUrlParams;", "", "jcid", "", CancelUrlParams.obid, UrlParamsAndKeys.passengersParam, "", UrlParamsAndKeys.optionsParam, "legOne", "legTwo", UrlParamsAndKeys.tripParam, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;)V", "getJcid", "()Ljava/lang/String;", "getObid", "getPassengers", "()Ljava/util/Map;", "getOptions", "getLegOne", "getLegTwo", "getTrip", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "BookingServicing_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class BookingServicingUrlParams {
    public static final int $stable = 8;
    private final String jcid;
    private final Map<String, String> legOne;
    private final Map<String, String> legTwo;
    private final String obid;
    private final Map<String, String> options;
    private final Map<String, String> passengers;
    private final String trip;

    public BookingServicingUrlParams(String str, String str2, Map<String, String> map, Map<String, String> map2, Map<String, String> map3, Map<String, String> map4, String str3) {
        this.jcid = str;
        this.obid = str2;
        this.passengers = map;
        this.options = map2;
        this.legOne = map3;
        this.legTwo = map4;
        this.trip = str3;
    }

    public static /* synthetic */ BookingServicingUrlParams copy$default(BookingServicingUrlParams bookingServicingUrlParams, String str, String str2, Map map, Map map2, Map map3, Map map4, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = bookingServicingUrlParams.jcid;
        }
        if ((i14 & 2) != 0) {
            str2 = bookingServicingUrlParams.obid;
        }
        if ((i14 & 4) != 0) {
            map = bookingServicingUrlParams.passengers;
        }
        if ((i14 & 8) != 0) {
            map2 = bookingServicingUrlParams.options;
        }
        if ((i14 & 16) != 0) {
            map3 = bookingServicingUrlParams.legOne;
        }
        if ((i14 & 32) != 0) {
            map4 = bookingServicingUrlParams.legTwo;
        }
        if ((i14 & 64) != 0) {
            str3 = bookingServicingUrlParams.trip;
        }
        Map map5 = map4;
        String str4 = str3;
        Map map6 = map3;
        Map map7 = map;
        return bookingServicingUrlParams.copy(str, str2, map7, map2, map6, map5, str4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getJcid() {
        return this.jcid;
    }

    /* renamed from: component2, reason: from getter */
    public final String getObid() {
        return this.obid;
    }

    public final Map<String, String> component3() {
        return this.passengers;
    }

    public final Map<String, String> component4() {
        return this.options;
    }

    public final Map<String, String> component5() {
        return this.legOne;
    }

    public final Map<String, String> component6() {
        return this.legTwo;
    }

    /* renamed from: component7, reason: from getter */
    public final String getTrip() {
        return this.trip;
    }

    @NotNull
    public final BookingServicingUrlParams copy(String jcid, String obid, Map<String, String> passengers, Map<String, String> options, Map<String, String> legOne, Map<String, String> legTwo, String trip) {
        return new BookingServicingUrlParams(jcid, obid, passengers, options, legOne, legTwo, trip);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingUrlParams)) {
            return false;
        }
        BookingServicingUrlParams bookingServicingUrlParams = (BookingServicingUrlParams) other;
        return Intrinsics.m123810e(this.jcid, bookingServicingUrlParams.jcid) && Intrinsics.m123810e(this.obid, bookingServicingUrlParams.obid) && Intrinsics.m123810e(this.passengers, bookingServicingUrlParams.passengers) && Intrinsics.m123810e(this.options, bookingServicingUrlParams.options) && Intrinsics.m123810e(this.legOne, bookingServicingUrlParams.legOne) && Intrinsics.m123810e(this.legTwo, bookingServicingUrlParams.legTwo) && Intrinsics.m123810e(this.trip, bookingServicingUrlParams.trip);
    }

    public final String getJcid() {
        return this.jcid;
    }

    public final Map<String, String> getLegOne() {
        return this.legOne;
    }

    public final Map<String, String> getLegTwo() {
        return this.legTwo;
    }

    public final String getObid() {
        return this.obid;
    }

    public final Map<String, String> getOptions() {
        return this.options;
    }

    public final Map<String, String> getPassengers() {
        return this.passengers;
    }

    public final String getTrip() {
        return this.trip;
    }

    public int hashCode() {
        String str = this.jcid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.obid;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, String> map = this.passengers;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.options;
        int iHashCode4 = (iHashCode3 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, String> map3 = this.legOne;
        int iHashCode5 = (iHashCode4 + (map3 == null ? 0 : map3.hashCode())) * 31;
        Map<String, String> map4 = this.legTwo;
        int iHashCode6 = (iHashCode5 + (map4 == null ? 0 : map4.hashCode())) * 31;
        String str3 = this.trip;
        return iHashCode6 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BookingServicingUrlParams(jcid=" + this.jcid + ", obid=" + this.obid + ", passengers=" + this.passengers + ", options=" + this.options + ", legOne=" + this.legOne + ", legTwo=" + this.legTwo + ", trip=" + this.trip + ")";
    }
}
