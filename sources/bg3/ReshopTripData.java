package bg3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReshopTripData.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0014R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\u0014R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b\u001c\u0010\u0014R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001d\u001a\u0004\b%\u0010\u0014R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001d\u001a\u0004\b#\u0010\u0014R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u001d\u001a\u0004\b!\u0010\u0014R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001d\u001a\u0004\b\u001f\u0010\u0014R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\u001d\u001a\u0004\b$\u0010\u0014R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\u001d\u001a\u0004\b(\u0010\u0014R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u001e\u0010*\u001a\u0004\b)\u0010+R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b'\u0010\u0014R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b&\u0010\u0014¨\u0006,"}, m122960d2 = {"Lbg3/c;", "", "", "tripId", "tripViewId", "tripItemId", CancelUrlParams.airRecordLocatorParam, "origin", "destination", "departure", CancelUrlParams.cancelTypeParam, CancelUrlParams.obid, "product", "Lbg3/b;", "strategyInput", CancelUrlParams.orderNumber, CancelUrlParams.orderLineGuid, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbg3/b;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "k", "b", "m", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "l", "d", "e", "h", PhoneLaunchActivity.TAG, "g", "i", "j", "Lbg3/b;", "()Lbg3/b;", "common_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bg3.c, reason: from toString */
/* loaded from: classes6.dex */
public final /* data */ class ReshopTripData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String tripId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String tripViewId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String tripItemId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String airRecordLocator;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String origin;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String destination;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String departure;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String cancelType;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String obid;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final String product;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final ReshopStrategyData strategyInput;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final String orderNumber;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final String orderLineGuid;

    public ReshopTripData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, ReshopStrategyData reshopStrategyData, String str11, String str12) {
        this.tripId = str;
        this.tripViewId = str2;
        this.tripItemId = str3;
        this.airRecordLocator = str4;
        this.origin = str5;
        this.destination = str6;
        this.departure = str7;
        this.cancelType = str8;
        this.obid = str9;
        this.product = str10;
        this.strategyInput = reshopStrategyData;
        this.orderNumber = str11;
        this.orderLineGuid = str12;
    }

    /* renamed from: a, reason: from getter */
    public final String getAirRecordLocator() {
        return this.airRecordLocator;
    }

    /* renamed from: b, reason: from getter */
    public final String getCancelType() {
        return this.cancelType;
    }

    /* renamed from: c, reason: from getter */
    public final String getDeparture() {
        return this.departure;
    }

    /* renamed from: d, reason: from getter */
    public final String getDestination() {
        return this.destination;
    }

    /* renamed from: e, reason: from getter */
    public final String getObid() {
        return this.obid;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReshopTripData)) {
            return false;
        }
        ReshopTripData reshopTripData = (ReshopTripData) other;
        return Intrinsics.m123810e(this.tripId, reshopTripData.tripId) && Intrinsics.m123810e(this.tripViewId, reshopTripData.tripViewId) && Intrinsics.m123810e(this.tripItemId, reshopTripData.tripItemId) && Intrinsics.m123810e(this.airRecordLocator, reshopTripData.airRecordLocator) && Intrinsics.m123810e(this.origin, reshopTripData.origin) && Intrinsics.m123810e(this.destination, reshopTripData.destination) && Intrinsics.m123810e(this.departure, reshopTripData.departure) && Intrinsics.m123810e(this.cancelType, reshopTripData.cancelType) && Intrinsics.m123810e(this.obid, reshopTripData.obid) && Intrinsics.m123810e(this.product, reshopTripData.product) && Intrinsics.m123810e(this.strategyInput, reshopTripData.strategyInput) && Intrinsics.m123810e(this.orderNumber, reshopTripData.orderNumber) && Intrinsics.m123810e(this.orderLineGuid, reshopTripData.orderLineGuid);
    }

    /* renamed from: f, reason: from getter */
    public final String getOrderLineGuid() {
        return this.orderLineGuid;
    }

    /* renamed from: g, reason: from getter */
    public final String getOrderNumber() {
        return this.orderNumber;
    }

    /* renamed from: h, reason: from getter */
    public final String getOrigin() {
        return this.origin;
    }

    public int hashCode() {
        String str = this.tripId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.tripViewId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.tripItemId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.airRecordLocator;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.origin;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.destination;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.departure;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.cancelType;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.obid;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.product;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        ReshopStrategyData reshopStrategyData = this.strategyInput;
        int iHashCode11 = (iHashCode10 + (reshopStrategyData == null ? 0 : reshopStrategyData.hashCode())) * 31;
        String str11 = this.orderNumber;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.orderLineGuid;
        return iHashCode12 + (str12 != null ? str12.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final String getProduct() {
        return this.product;
    }

    /* renamed from: j, reason: from getter */
    public final ReshopStrategyData getStrategyInput() {
        return this.strategyInput;
    }

    /* renamed from: k, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    /* renamed from: l, reason: from getter */
    public final String getTripItemId() {
        return this.tripItemId;
    }

    /* renamed from: m, reason: from getter */
    public final String getTripViewId() {
        return this.tripViewId;
    }

    @NotNull
    public String toString() {
        return "ReshopTripData(tripId=" + this.tripId + ", tripViewId=" + this.tripViewId + ", tripItemId=" + this.tripItemId + ", airRecordLocator=" + this.airRecordLocator + ", origin=" + this.origin + ", destination=" + this.destination + ", departure=" + this.departure + ", cancelType=" + this.cancelType + ", obid=" + this.obid + ", product=" + this.product + ", strategyInput=" + this.strategyInput + ", orderNumber=" + this.orderNumber + ", orderLineGuid=" + this.orderLineGuid + ")";
    }
}
