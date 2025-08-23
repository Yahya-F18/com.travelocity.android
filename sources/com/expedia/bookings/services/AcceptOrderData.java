package com.expedia.bookings.services;

import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: AcceptOrderData.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J5\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/services/AcceptOrderData;", "", "pointOfSaleOrderReferenceNumber", "", "tripId", "orderId", CancelUrlParams.intent, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPointOfSaleOrderReferenceNumber", "()Ljava/lang/String;", "getTripId", "getOrderId", "getIntent", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class AcceptOrderData {

    @InterfaceC55851c(CancelUrlParams.intent)
    @NotNull
    private final String intent;

    @InterfaceC55851c("orderId")
    @NotNull
    private final String orderId;

    @InterfaceC55851c("pointOfSaleOrderReferenceNumber")
    private final String pointOfSaleOrderReferenceNumber;

    @InterfaceC55851c("tripId")
    private final String tripId;

    public AcceptOrderData(String str, String str2, @NotNull String orderId, @NotNull String intent) {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(intent, "intent");
        this.pointOfSaleOrderReferenceNumber = str;
        this.tripId = str2;
        this.orderId = orderId;
        this.intent = intent;
    }

    public static /* synthetic */ AcceptOrderData copy$default(AcceptOrderData acceptOrderData, String str, String str2, String str3, String str4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = acceptOrderData.pointOfSaleOrderReferenceNumber;
        }
        if ((i14 & 2) != 0) {
            str2 = acceptOrderData.tripId;
        }
        if ((i14 & 4) != 0) {
            str3 = acceptOrderData.orderId;
        }
        if ((i14 & 8) != 0) {
            str4 = acceptOrderData.intent;
        }
        return acceptOrderData.copy(str, str2, str3, str4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPointOfSaleOrderReferenceNumber() {
        return this.pointOfSaleOrderReferenceNumber;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getIntent() {
        return this.intent;
    }

    @NotNull
    public final AcceptOrderData copy(String pointOfSaleOrderReferenceNumber, String tripId, @NotNull String orderId, @NotNull String intent) {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(intent, "intent");
        return new AcceptOrderData(pointOfSaleOrderReferenceNumber, tripId, orderId, intent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcceptOrderData)) {
            return false;
        }
        AcceptOrderData acceptOrderData = (AcceptOrderData) other;
        return Intrinsics.m123810e(this.pointOfSaleOrderReferenceNumber, acceptOrderData.pointOfSaleOrderReferenceNumber) && Intrinsics.m123810e(this.tripId, acceptOrderData.tripId) && Intrinsics.m123810e(this.orderId, acceptOrderData.orderId) && Intrinsics.m123810e(this.intent, acceptOrderData.intent);
    }

    @NotNull
    public final String getIntent() {
        return this.intent;
    }

    @NotNull
    public final String getOrderId() {
        return this.orderId;
    }

    public final String getPointOfSaleOrderReferenceNumber() {
        return this.pointOfSaleOrderReferenceNumber;
    }

    public final String getTripId() {
        return this.tripId;
    }

    public int hashCode() {
        String str = this.pointOfSaleOrderReferenceNumber;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.tripId;
        return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.orderId.hashCode()) * 31) + this.intent.hashCode();
    }

    @NotNull
    public String toString() {
        return "AcceptOrderData(pointOfSaleOrderReferenceNumber=" + this.pointOfSaleOrderReferenceNumber + ", tripId=" + this.tripId + ", orderId=" + this.orderId + ", intent=" + this.intent + ")";
    }
}
