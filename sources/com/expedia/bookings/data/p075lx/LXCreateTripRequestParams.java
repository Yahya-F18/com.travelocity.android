package com.expedia.bookings.data.p075lx;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXCreateTripRequestParams.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b3\b\u0086\b\u0018\u00002\u00020\u0001B\u008d\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u000f\u0012\u0006\u0010\u0014\u001a\u00020\u000f\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\rHÆ\u0003J\t\u0010?\u001a\u00020\u000fHÆ\u0003J\t\u0010@\u001a\u00020\u0011HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u000fHÆ\u0003J\t\u0010C\u001a\u00020\u000fHÆ\u0003J\u000f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016HÆ\u0003J¯\u0001\u0010E\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u000f2\b\b\u0002\u0010\u0014\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016HÆ\u0001J\u0013\u0010F\u001a\u00020\u00112\b\u0010G\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010H\u001a\u00020\u000fHÖ\u0001J\t\u0010I\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001bR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001bR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001bR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001bR\u0011\u0010\u0013\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b+\u0010'R\u0011\u0010\u0014\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b,\u0010'R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0014\u0010/\u001a\u00020\u0011X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b0\u0010)R\u0014\u00101\u001a\u00020\u0011X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b2\u0010)R\u0011\u00103\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u001b¨\u0006J"}, m122960d2 = {"Lcom/expedia/bookings/data/lx/LXCreateTripRequestParams;", "", "activityId", "", "offerId", "date", "startDate", "endDate", "regionId", "location", "destination", "redemptionType", "amount", "", "availableCount", "", "hotelPickup", "", "uisDeal", "promotionId", "swpCheckboxState", "tickets", "", "Lcom/expedia/bookings/data/lx/TicketInfo;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DIZLjava/lang/String;IILjava/util/List;)V", "getActivityId", "()Ljava/lang/String;", "getOfferId", "getDate", "getStartDate", "getEndDate", "getRegionId", "getLocation", "getDestination", "getRedemptionType", "getAmount", "()D", "getAvailableCount", "()I", "getHotelPickup", "()Z", "getUisDeal", "getPromotionId", "getSwpCheckboxState", "getTickets", "()Ljava/util/List;", "uisRecommendedEntity", "getUisRecommendedEntity", "nonStdImageAllowed", "getNonStdImageAllowed", "promoType", "getPromoType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "equals", "other", "hashCode", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class LXCreateTripRequestParams {

    @InterfaceC55851c("dxId")
    @NotNull
    private final String activityId;
    private final double amount;
    private final int availableCount;

    @NotNull
    private final String date;

    @NotNull
    private final String destination;

    @NotNull
    private final String endDate;
    private final boolean hotelPickup;

    @NotNull
    private final String location;
    private final boolean nonStdImageAllowed;

    @InterfaceC55851c("dxItemId")
    @NotNull
    private final String offerId;

    @NotNull
    private final String promoType;
    private final int promotionId;

    @NotNull
    private final String redemptionType;

    @NotNull
    private final String regionId;

    @NotNull
    private final String startDate;
    private final int swpCheckboxState;

    @NotNull
    private final List<TicketInfo> tickets;

    @NotNull
    private final String uisDeal;
    private final boolean uisRecommendedEntity;

    public LXCreateTripRequestParams(@NotNull String activityId, @NotNull String offerId, @NotNull String date, @NotNull String startDate, @NotNull String endDate, @NotNull String regionId, @NotNull String location, @NotNull String destination, @NotNull String redemptionType, double d14, int i14, boolean z14, @NotNull String uisDeal, int i15, int i16, @NotNull List<TicketInfo> tickets) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(offerId, "offerId");
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(redemptionType, "redemptionType");
        Intrinsics.checkNotNullParameter(uisDeal, "uisDeal");
        Intrinsics.checkNotNullParameter(tickets, "tickets");
        this.activityId = activityId;
        this.offerId = offerId;
        this.date = date;
        this.startDate = startDate;
        this.endDate = endDate;
        this.regionId = regionId;
        this.location = location;
        this.destination = destination;
        this.redemptionType = redemptionType;
        this.amount = d14;
        this.availableCount = i14;
        this.hotelPickup = z14;
        this.uisDeal = uisDeal;
        this.promotionId = i15;
        this.swpCheckboxState = i16;
        this.tickets = tickets;
        this.promoType = uisDeal;
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getActivityId() {
        return this.activityId;
    }

    /* renamed from: component10, reason: from getter */
    public final double getAmount() {
        return this.amount;
    }

    /* renamed from: component11, reason: from getter */
    public final int getAvailableCount() {
        return this.availableCount;
    }

    /* renamed from: component12, reason: from getter */
    public final boolean getHotelPickup() {
        return this.hotelPickup;
    }

    @NotNull
    /* renamed from: component13, reason: from getter */
    public final String getUisDeal() {
        return this.uisDeal;
    }

    /* renamed from: component14, reason: from getter */
    public final int getPromotionId() {
        return this.promotionId;
    }

    /* renamed from: component15, reason: from getter */
    public final int getSwpCheckboxState() {
        return this.swpCheckboxState;
    }

    @NotNull
    public final List<TicketInfo> component16() {
        return this.tickets;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getOfferId() {
        return this.offerId;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getStartDate() {
        return this.startDate;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getEndDate() {
        return this.endDate;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getRegionId() {
        return this.regionId;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getLocation() {
        return this.location;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final String getDestination() {
        return this.destination;
    }

    @NotNull
    /* renamed from: component9, reason: from getter */
    public final String getRedemptionType() {
        return this.redemptionType;
    }

    @NotNull
    public final LXCreateTripRequestParams copy(@NotNull String activityId, @NotNull String offerId, @NotNull String date, @NotNull String startDate, @NotNull String endDate, @NotNull String regionId, @NotNull String location, @NotNull String destination, @NotNull String redemptionType, double amount, int availableCount, boolean hotelPickup, @NotNull String uisDeal, int promotionId, int swpCheckboxState, @NotNull List<TicketInfo> tickets) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(offerId, "offerId");
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(redemptionType, "redemptionType");
        Intrinsics.checkNotNullParameter(uisDeal, "uisDeal");
        Intrinsics.checkNotNullParameter(tickets, "tickets");
        return new LXCreateTripRequestParams(activityId, offerId, date, startDate, endDate, regionId, location, destination, redemptionType, amount, availableCount, hotelPickup, uisDeal, promotionId, swpCheckboxState, tickets);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LXCreateTripRequestParams)) {
            return false;
        }
        LXCreateTripRequestParams lXCreateTripRequestParams = (LXCreateTripRequestParams) other;
        return Intrinsics.m123810e(this.activityId, lXCreateTripRequestParams.activityId) && Intrinsics.m123810e(this.offerId, lXCreateTripRequestParams.offerId) && Intrinsics.m123810e(this.date, lXCreateTripRequestParams.date) && Intrinsics.m123810e(this.startDate, lXCreateTripRequestParams.startDate) && Intrinsics.m123810e(this.endDate, lXCreateTripRequestParams.endDate) && Intrinsics.m123810e(this.regionId, lXCreateTripRequestParams.regionId) && Intrinsics.m123810e(this.location, lXCreateTripRequestParams.location) && Intrinsics.m123810e(this.destination, lXCreateTripRequestParams.destination) && Intrinsics.m123810e(this.redemptionType, lXCreateTripRequestParams.redemptionType) && Double.compare(this.amount, lXCreateTripRequestParams.amount) == 0 && this.availableCount == lXCreateTripRequestParams.availableCount && this.hotelPickup == lXCreateTripRequestParams.hotelPickup && Intrinsics.m123810e(this.uisDeal, lXCreateTripRequestParams.uisDeal) && this.promotionId == lXCreateTripRequestParams.promotionId && this.swpCheckboxState == lXCreateTripRequestParams.swpCheckboxState && Intrinsics.m123810e(this.tickets, lXCreateTripRequestParams.tickets);
    }

    @NotNull
    public final String getActivityId() {
        return this.activityId;
    }

    public final double getAmount() {
        return this.amount;
    }

    public final int getAvailableCount() {
        return this.availableCount;
    }

    @NotNull
    public final String getDate() {
        return this.date;
    }

    @NotNull
    public final String getDestination() {
        return this.destination;
    }

    @NotNull
    public final String getEndDate() {
        return this.endDate;
    }

    public final boolean getHotelPickup() {
        return this.hotelPickup;
    }

    @NotNull
    public final String getLocation() {
        return this.location;
    }

    public final boolean getNonStdImageAllowed() {
        return this.nonStdImageAllowed;
    }

    @NotNull
    public final String getOfferId() {
        return this.offerId;
    }

    @NotNull
    public final String getPromoType() {
        return this.promoType;
    }

    public final int getPromotionId() {
        return this.promotionId;
    }

    @NotNull
    public final String getRedemptionType() {
        return this.redemptionType;
    }

    @NotNull
    public final String getRegionId() {
        return this.regionId;
    }

    @NotNull
    public final String getStartDate() {
        return this.startDate;
    }

    public final int getSwpCheckboxState() {
        return this.swpCheckboxState;
    }

    @NotNull
    public final List<TicketInfo> getTickets() {
        return this.tickets;
    }

    @NotNull
    public final String getUisDeal() {
        return this.uisDeal;
    }

    public final boolean getUisRecommendedEntity() {
        return this.uisRecommendedEntity;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((this.activityId.hashCode() * 31) + this.offerId.hashCode()) * 31) + this.date.hashCode()) * 31) + this.startDate.hashCode()) * 31) + this.endDate.hashCode()) * 31) + this.regionId.hashCode()) * 31) + this.location.hashCode()) * 31) + this.destination.hashCode()) * 31) + this.redemptionType.hashCode()) * 31) + Double.hashCode(this.amount)) * 31) + Integer.hashCode(this.availableCount)) * 31) + Boolean.hashCode(this.hotelPickup)) * 31) + this.uisDeal.hashCode()) * 31) + Integer.hashCode(this.promotionId)) * 31) + Integer.hashCode(this.swpCheckboxState)) * 31) + this.tickets.hashCode();
    }

    @NotNull
    public String toString() {
        return "LXCreateTripRequestParams(activityId=" + this.activityId + ", offerId=" + this.offerId + ", date=" + this.date + ", startDate=" + this.startDate + ", endDate=" + this.endDate + ", regionId=" + this.regionId + ", location=" + this.location + ", destination=" + this.destination + ", redemptionType=" + this.redemptionType + ", amount=" + this.amount + ", availableCount=" + this.availableCount + ", hotelPickup=" + this.hotelPickup + ", uisDeal=" + this.uisDeal + ", promotionId=" + this.promotionId + ", swpCheckboxState=" + this.swpCheckboxState + ", tickets=" + this.tickets + ")";
    }
}
