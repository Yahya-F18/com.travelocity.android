package com.expedia.bookings.p090vo;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightSearchDetails.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003J\t\u0010(\u001a\u00020\rHÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\r0\u000fHÆ\u0003Ju\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000fHÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.HÖ\u0003J\t\u0010/\u001a\u00020\rHÖ\u0001J\t\u00100\u001a\u00020\u0007HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u00061"}, m122960d2 = {"Lcom/expedia/bookings/vo/FlightSearchDetails;", "Lcom/expedia/bookings/vo/SearchHistoryItem;", "startDate", "", "endDate", "lastViewed", "gaiaId", "", "searchId", "originAirportCode", "destinationAirportCode", "routeTypeEnum", "adults", "", "agesOfChildren", "", "<init>", "(JJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;)V", "getStartDate", "()J", "getEndDate", "getLastViewed", "getGaiaId", "()Ljava/lang/String;", "getSearchId", "getOriginAirportCode", "getDestinationAirportCode", "getRouteTypeEnum", "getAdults", "()I", "getAgesOfChildren", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "", "hashCode", "toString", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FlightSearchDetails implements SearchHistoryItem {
    public static final int $stable = 8;
    private final int adults;

    @NotNull
    private final List<Integer> agesOfChildren;

    @NotNull
    private final String destinationAirportCode;
    private final long endDate;

    @NotNull
    private final String gaiaId;
    private final long lastViewed;

    @NotNull
    private final String originAirportCode;

    @NotNull
    private final String routeTypeEnum;
    private final String searchId;
    private final long startDate;

    public FlightSearchDetails(long j14, long j15, long j16, @NotNull String gaiaId, String str, @NotNull String originAirportCode, @NotNull String destinationAirportCode, @NotNull String routeTypeEnum, int i14, @NotNull List<Integer> agesOfChildren) {
        Intrinsics.checkNotNullParameter(gaiaId, "gaiaId");
        Intrinsics.checkNotNullParameter(originAirportCode, "originAirportCode");
        Intrinsics.checkNotNullParameter(destinationAirportCode, "destinationAirportCode");
        Intrinsics.checkNotNullParameter(routeTypeEnum, "routeTypeEnum");
        Intrinsics.checkNotNullParameter(agesOfChildren, "agesOfChildren");
        this.startDate = j14;
        this.endDate = j15;
        this.lastViewed = j16;
        this.gaiaId = gaiaId;
        this.searchId = str;
        this.originAirportCode = originAirportCode;
        this.destinationAirportCode = destinationAirportCode;
        this.routeTypeEnum = routeTypeEnum;
        this.adults = i14;
        this.agesOfChildren = agesOfChildren;
    }

    /* renamed from: component1, reason: from getter */
    public final long getStartDate() {
        return this.startDate;
    }

    @NotNull
    public final List<Integer> component10() {
        return this.agesOfChildren;
    }

    /* renamed from: component2, reason: from getter */
    public final long getEndDate() {
        return this.endDate;
    }

    /* renamed from: component3, reason: from getter */
    public final long getLastViewed() {
        return this.lastViewed;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getGaiaId() {
        return this.gaiaId;
    }

    /* renamed from: component5, reason: from getter */
    public final String getSearchId() {
        return this.searchId;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getOriginAirportCode() {
        return this.originAirportCode;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getDestinationAirportCode() {
        return this.destinationAirportCode;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final String getRouteTypeEnum() {
        return this.routeTypeEnum;
    }

    /* renamed from: component9, reason: from getter */
    public final int getAdults() {
        return this.adults;
    }

    @NotNull
    public final FlightSearchDetails copy(long startDate, long endDate, long lastViewed, @NotNull String gaiaId, String searchId, @NotNull String originAirportCode, @NotNull String destinationAirportCode, @NotNull String routeTypeEnum, int adults, @NotNull List<Integer> agesOfChildren) {
        Intrinsics.checkNotNullParameter(gaiaId, "gaiaId");
        Intrinsics.checkNotNullParameter(originAirportCode, "originAirportCode");
        Intrinsics.checkNotNullParameter(destinationAirportCode, "destinationAirportCode");
        Intrinsics.checkNotNullParameter(routeTypeEnum, "routeTypeEnum");
        Intrinsics.checkNotNullParameter(agesOfChildren, "agesOfChildren");
        return new FlightSearchDetails(startDate, endDate, lastViewed, gaiaId, searchId, originAirportCode, destinationAirportCode, routeTypeEnum, adults, agesOfChildren);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightSearchDetails)) {
            return false;
        }
        FlightSearchDetails flightSearchDetails = (FlightSearchDetails) other;
        return this.startDate == flightSearchDetails.startDate && this.endDate == flightSearchDetails.endDate && this.lastViewed == flightSearchDetails.lastViewed && Intrinsics.m123810e(this.gaiaId, flightSearchDetails.gaiaId) && Intrinsics.m123810e(this.searchId, flightSearchDetails.searchId) && Intrinsics.m123810e(this.originAirportCode, flightSearchDetails.originAirportCode) && Intrinsics.m123810e(this.destinationAirportCode, flightSearchDetails.destinationAirportCode) && Intrinsics.m123810e(this.routeTypeEnum, flightSearchDetails.routeTypeEnum) && this.adults == flightSearchDetails.adults && Intrinsics.m123810e(this.agesOfChildren, flightSearchDetails.agesOfChildren);
    }

    public final int getAdults() {
        return this.adults;
    }

    @NotNull
    public final List<Integer> getAgesOfChildren() {
        return this.agesOfChildren;
    }

    @NotNull
    public final String getDestinationAirportCode() {
        return this.destinationAirportCode;
    }

    @Override // com.expedia.bookings.p090vo.SearchHistoryItem
    public long getEndDate() {
        return this.endDate;
    }

    @Override // com.expedia.bookings.p090vo.SearchHistoryItem
    @NotNull
    public String getGaiaId() {
        return this.gaiaId;
    }

    @Override // com.expedia.bookings.p090vo.SearchHistoryItem
    public long getLastViewed() {
        return this.lastViewed;
    }

    @NotNull
    public final String getOriginAirportCode() {
        return this.originAirportCode;
    }

    @NotNull
    public final String getRouteTypeEnum() {
        return this.routeTypeEnum;
    }

    @Override // com.expedia.bookings.p090vo.SearchHistoryItem
    public String getSearchId() {
        return this.searchId;
    }

    @Override // com.expedia.bookings.p090vo.SearchHistoryItem
    public long getStartDate() {
        return this.startDate;
    }

    public int hashCode() {
        int iHashCode = ((((((Long.hashCode(this.startDate) * 31) + Long.hashCode(this.endDate)) * 31) + Long.hashCode(this.lastViewed)) * 31) + this.gaiaId.hashCode()) * 31;
        String str = this.searchId;
        return ((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.originAirportCode.hashCode()) * 31) + this.destinationAirportCode.hashCode()) * 31) + this.routeTypeEnum.hashCode()) * 31) + Integer.hashCode(this.adults)) * 31) + this.agesOfChildren.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightSearchDetails(startDate=" + this.startDate + ", endDate=" + this.endDate + ", lastViewed=" + this.lastViewed + ", gaiaId=" + this.gaiaId + ", searchId=" + this.searchId + ", originAirportCode=" + this.originAirportCode + ", destinationAirportCode=" + this.destinationAirportCode + ", routeTypeEnum=" + this.routeTypeEnum + ", adults=" + this.adults + ", agesOfChildren=" + this.agesOfChildren + ")";
    }
}
