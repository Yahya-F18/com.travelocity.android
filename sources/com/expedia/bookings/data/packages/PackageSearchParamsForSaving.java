package com.expedia.bookings.data.packages;

import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.packages.PackageSearchParams;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: PackageSearchParamsForSaving.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b7\b\u0086\b\u0018\u00002\u00020\u0001BÅ\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u000b\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u0016\u0012\u001a\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u000f\u0018\u00010\u0016\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u001a\u0010\u001bJ\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0006HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010=\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010$J\t\u0010>\u001a\u00020\rHÆ\u0003J\u000f\u0010?\u001a\b\u0012\u0004\u0012\u00020\r0\u000fHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\t\u0010A\u001a\u00020\u000bHÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u0017\u0010C\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u0016HÆ\u0003J\u001d\u0010D\u001a\u0016\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u000f\u0018\u00010\u0016HÆ\u0003J\u0010\u0010E\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010$J\u0010\u0010F\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u00105Jê\u0001\u0010G\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u000b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u00162\u001c\b\u0002\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u000f\u0018\u00010\u00162\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010HJ\u0013\u0010I\u001a\u00020\u000b2\b\u0010J\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010K\u001a\u00020\rHÖ\u0001J\t\u0010L\u001a\u00020\u0014HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010 R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b#\u0010 R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010%\u001a\u0004\b\n\u0010$R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u0012\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u001f\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R%\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u000f\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b2\u00101R\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010%\u001a\u0004\b3\u0010$R\u0015\u0010\u0019\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u00106\u001a\u0004\b4\u00105¨\u0006M"}, m122960d2 = {"Lcom/expedia/bookings/data/packages/PackageSearchParamsForSaving;", "", "origin", "Lcom/expedia/bookings/data/SuggestionV4;", "destination", "startDate", "Lorg/joda/time/LocalDate;", "endDate", "hotelCheckInDate", "hotelCheckOutDate", "isHotelPartialDatesEnabled", "", "adults", "", "children", "", "packageType", "Lcom/expedia/bookings/data/packages/PackageSearchParams$PackageType;", "infantSeatingInLap", "flightCabinClass", "", "multiRoomAdults", "", "multiRoomChildren", "driverCheckboxEnabled", "driverAge", "<init>", "(Lcom/expedia/bookings/data/SuggestionV4;Lcom/expedia/bookings/data/SuggestionV4;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;Ljava/lang/Boolean;ILjava/util/List;Lcom/expedia/bookings/data/packages/PackageSearchParams$PackageType;ZLjava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/Integer;)V", "getOrigin", "()Lcom/expedia/bookings/data/SuggestionV4;", "getDestination", "getStartDate", "()Lorg/joda/time/LocalDate;", "getEndDate", "getHotelCheckInDate", "getHotelCheckOutDate", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getAdults", "()I", "getChildren", "()Ljava/util/List;", "getPackageType", "()Lcom/expedia/bookings/data/packages/PackageSearchParams$PackageType;", "getInfantSeatingInLap", "()Z", "getFlightCabinClass", "()Ljava/lang/String;", "getMultiRoomAdults", "()Ljava/util/Map;", "getMultiRoomChildren", "getDriverCheckboxEnabled", "getDriverAge", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "(Lcom/expedia/bookings/data/SuggestionV4;Lcom/expedia/bookings/data/SuggestionV4;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;Ljava/lang/Boolean;ILjava/util/List;Lcom/expedia/bookings/data/packages/PackageSearchParams$PackageType;ZLjava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/Integer;)Lcom/expedia/bookings/data/packages/PackageSearchParamsForSaving;", "equals", "other", "hashCode", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PackageSearchParamsForSaving {
    private final int adults;

    @NotNull
    private final List<Integer> children;
    private final SuggestionV4 destination;
    private final Integer driverAge;
    private final Boolean driverCheckboxEnabled;
    private final LocalDate endDate;
    private final String flightCabinClass;
    private final LocalDate hotelCheckInDate;
    private final LocalDate hotelCheckOutDate;
    private final boolean infantSeatingInLap;
    private final Boolean isHotelPartialDatesEnabled;
    private final Map<Integer, Integer> multiRoomAdults;
    private final Map<Integer, List<Integer>> multiRoomChildren;
    private final SuggestionV4 origin;
    private final PackageSearchParams.PackageType packageType;

    @NotNull
    private final LocalDate startDate;

    /* JADX WARN: Multi-variable type inference failed */
    public PackageSearchParamsForSaving(SuggestionV4 suggestionV4, SuggestionV4 suggestionV42, @NotNull LocalDate startDate, LocalDate localDate, LocalDate localDate2, LocalDate localDate3, Boolean bool, int i14, @NotNull List<Integer> children, PackageSearchParams.PackageType packageType, boolean z14, String str, Map<Integer, Integer> map, Map<Integer, ? extends List<Integer>> map2, Boolean bool2, Integer num) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(children, "children");
        this.origin = suggestionV4;
        this.destination = suggestionV42;
        this.startDate = startDate;
        this.endDate = localDate;
        this.hotelCheckInDate = localDate2;
        this.hotelCheckOutDate = localDate3;
        this.isHotelPartialDatesEnabled = bool;
        this.adults = i14;
        this.children = children;
        this.packageType = packageType;
        this.infantSeatingInLap = z14;
        this.flightCabinClass = str;
        this.multiRoomAdults = map;
        this.multiRoomChildren = map2;
        this.driverCheckboxEnabled = bool2;
        this.driverAge = num;
    }

    /* renamed from: component1, reason: from getter */
    public final SuggestionV4 getOrigin() {
        return this.origin;
    }

    /* renamed from: component10, reason: from getter */
    public final PackageSearchParams.PackageType getPackageType() {
        return this.packageType;
    }

    /* renamed from: component11, reason: from getter */
    public final boolean getInfantSeatingInLap() {
        return this.infantSeatingInLap;
    }

    /* renamed from: component12, reason: from getter */
    public final String getFlightCabinClass() {
        return this.flightCabinClass;
    }

    public final Map<Integer, Integer> component13() {
        return this.multiRoomAdults;
    }

    public final Map<Integer, List<Integer>> component14() {
        return this.multiRoomChildren;
    }

    /* renamed from: component15, reason: from getter */
    public final Boolean getDriverCheckboxEnabled() {
        return this.driverCheckboxEnabled;
    }

    /* renamed from: component16, reason: from getter */
    public final Integer getDriverAge() {
        return this.driverAge;
    }

    /* renamed from: component2, reason: from getter */
    public final SuggestionV4 getDestination() {
        return this.destination;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final LocalDate getStartDate() {
        return this.startDate;
    }

    /* renamed from: component4, reason: from getter */
    public final LocalDate getEndDate() {
        return this.endDate;
    }

    /* renamed from: component5, reason: from getter */
    public final LocalDate getHotelCheckInDate() {
        return this.hotelCheckInDate;
    }

    /* renamed from: component6, reason: from getter */
    public final LocalDate getHotelCheckOutDate() {
        return this.hotelCheckOutDate;
    }

    /* renamed from: component7, reason: from getter */
    public final Boolean getIsHotelPartialDatesEnabled() {
        return this.isHotelPartialDatesEnabled;
    }

    /* renamed from: component8, reason: from getter */
    public final int getAdults() {
        return this.adults;
    }

    @NotNull
    public final List<Integer> component9() {
        return this.children;
    }

    @NotNull
    public final PackageSearchParamsForSaving copy(SuggestionV4 origin, SuggestionV4 destination, @NotNull LocalDate startDate, LocalDate endDate, LocalDate hotelCheckInDate, LocalDate hotelCheckOutDate, Boolean isHotelPartialDatesEnabled, int adults, @NotNull List<Integer> children, PackageSearchParams.PackageType packageType, boolean infantSeatingInLap, String flightCabinClass, Map<Integer, Integer> multiRoomAdults, Map<Integer, ? extends List<Integer>> multiRoomChildren, Boolean driverCheckboxEnabled, Integer driverAge) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(children, "children");
        return new PackageSearchParamsForSaving(origin, destination, startDate, endDate, hotelCheckInDate, hotelCheckOutDate, isHotelPartialDatesEnabled, adults, children, packageType, infantSeatingInLap, flightCabinClass, multiRoomAdults, multiRoomChildren, driverCheckboxEnabled, driverAge);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackageSearchParamsForSaving)) {
            return false;
        }
        PackageSearchParamsForSaving packageSearchParamsForSaving = (PackageSearchParamsForSaving) other;
        return Intrinsics.m123810e(this.origin, packageSearchParamsForSaving.origin) && Intrinsics.m123810e(this.destination, packageSearchParamsForSaving.destination) && Intrinsics.m123810e(this.startDate, packageSearchParamsForSaving.startDate) && Intrinsics.m123810e(this.endDate, packageSearchParamsForSaving.endDate) && Intrinsics.m123810e(this.hotelCheckInDate, packageSearchParamsForSaving.hotelCheckInDate) && Intrinsics.m123810e(this.hotelCheckOutDate, packageSearchParamsForSaving.hotelCheckOutDate) && Intrinsics.m123810e(this.isHotelPartialDatesEnabled, packageSearchParamsForSaving.isHotelPartialDatesEnabled) && this.adults == packageSearchParamsForSaving.adults && Intrinsics.m123810e(this.children, packageSearchParamsForSaving.children) && this.packageType == packageSearchParamsForSaving.packageType && this.infantSeatingInLap == packageSearchParamsForSaving.infantSeatingInLap && Intrinsics.m123810e(this.flightCabinClass, packageSearchParamsForSaving.flightCabinClass) && Intrinsics.m123810e(this.multiRoomAdults, packageSearchParamsForSaving.multiRoomAdults) && Intrinsics.m123810e(this.multiRoomChildren, packageSearchParamsForSaving.multiRoomChildren) && Intrinsics.m123810e(this.driverCheckboxEnabled, packageSearchParamsForSaving.driverCheckboxEnabled) && Intrinsics.m123810e(this.driverAge, packageSearchParamsForSaving.driverAge);
    }

    public final int getAdults() {
        return this.adults;
    }

    @NotNull
    public final List<Integer> getChildren() {
        return this.children;
    }

    public final SuggestionV4 getDestination() {
        return this.destination;
    }

    public final Integer getDriverAge() {
        return this.driverAge;
    }

    public final Boolean getDriverCheckboxEnabled() {
        return this.driverCheckboxEnabled;
    }

    public final LocalDate getEndDate() {
        return this.endDate;
    }

    public final String getFlightCabinClass() {
        return this.flightCabinClass;
    }

    public final LocalDate getHotelCheckInDate() {
        return this.hotelCheckInDate;
    }

    public final LocalDate getHotelCheckOutDate() {
        return this.hotelCheckOutDate;
    }

    public final boolean getInfantSeatingInLap() {
        return this.infantSeatingInLap;
    }

    public final Map<Integer, Integer> getMultiRoomAdults() {
        return this.multiRoomAdults;
    }

    public final Map<Integer, List<Integer>> getMultiRoomChildren() {
        return this.multiRoomChildren;
    }

    public final SuggestionV4 getOrigin() {
        return this.origin;
    }

    public final PackageSearchParams.PackageType getPackageType() {
        return this.packageType;
    }

    @NotNull
    public final LocalDate getStartDate() {
        return this.startDate;
    }

    public int hashCode() {
        SuggestionV4 suggestionV4 = this.origin;
        int iHashCode = (suggestionV4 == null ? 0 : suggestionV4.hashCode()) * 31;
        SuggestionV4 suggestionV42 = this.destination;
        int iHashCode2 = (((iHashCode + (suggestionV42 == null ? 0 : suggestionV42.hashCode())) * 31) + this.startDate.hashCode()) * 31;
        LocalDate localDate = this.endDate;
        int iHashCode3 = (iHashCode2 + (localDate == null ? 0 : localDate.hashCode())) * 31;
        LocalDate localDate2 = this.hotelCheckInDate;
        int iHashCode4 = (iHashCode3 + (localDate2 == null ? 0 : localDate2.hashCode())) * 31;
        LocalDate localDate3 = this.hotelCheckOutDate;
        int iHashCode5 = (iHashCode4 + (localDate3 == null ? 0 : localDate3.hashCode())) * 31;
        Boolean bool = this.isHotelPartialDatesEnabled;
        int iHashCode6 = (((((iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31) + Integer.hashCode(this.adults)) * 31) + this.children.hashCode()) * 31;
        PackageSearchParams.PackageType packageType = this.packageType;
        int iHashCode7 = (((iHashCode6 + (packageType == null ? 0 : packageType.hashCode())) * 31) + Boolean.hashCode(this.infantSeatingInLap)) * 31;
        String str = this.flightCabinClass;
        int iHashCode8 = (iHashCode7 + (str == null ? 0 : str.hashCode())) * 31;
        Map<Integer, Integer> map = this.multiRoomAdults;
        int iHashCode9 = (iHashCode8 + (map == null ? 0 : map.hashCode())) * 31;
        Map<Integer, List<Integer>> map2 = this.multiRoomChildren;
        int iHashCode10 = (iHashCode9 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Boolean bool2 = this.driverCheckboxEnabled;
        int iHashCode11 = (iHashCode10 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num = this.driverAge;
        return iHashCode11 + (num != null ? num.hashCode() : 0);
    }

    public final Boolean isHotelPartialDatesEnabled() {
        return this.isHotelPartialDatesEnabled;
    }

    @NotNull
    public String toString() {
        return "PackageSearchParamsForSaving(origin=" + this.origin + ", destination=" + this.destination + ", startDate=" + this.startDate + ", endDate=" + this.endDate + ", hotelCheckInDate=" + this.hotelCheckInDate + ", hotelCheckOutDate=" + this.hotelCheckOutDate + ", isHotelPartialDatesEnabled=" + this.isHotelPartialDatesEnabled + ", adults=" + this.adults + ", children=" + this.children + ", packageType=" + this.packageType + ", infantSeatingInLap=" + this.infantSeatingInLap + ", flightCabinClass=" + this.flightCabinClass + ", multiRoomAdults=" + this.multiRoomAdults + ", multiRoomChildren=" + this.multiRoomChildren + ", driverCheckboxEnabled=" + this.driverCheckboxEnabled + ", driverAge=" + this.driverAge + ")";
    }

    public /* synthetic */ PackageSearchParamsForSaving(SuggestionV4 suggestionV4, SuggestionV4 suggestionV42, LocalDate localDate, LocalDate localDate2, LocalDate localDate3, LocalDate localDate4, Boolean bool, int i14, List list, PackageSearchParams.PackageType packageType, boolean z14, String str, Map map, Map map2, Boolean bool2, Integer num, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(suggestionV4, suggestionV42, localDate, localDate2, localDate3, localDate4, bool, i14, list, packageType, (i15 & 1024) != 0 ? false : z14, str, map, map2, bool2, num);
    }
}
