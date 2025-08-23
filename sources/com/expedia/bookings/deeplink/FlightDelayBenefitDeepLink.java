package com.expedia.bookings.deeplink;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.cy0;
import md0.hy0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightDelayBenefitDeepLink.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\rJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013JL\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\rJ\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b!\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b#\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b$\u0010\rR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b&\u0010\u0013¨\u0006'"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/FlightDelayBenefitDeepLink;", "Lcom/expedia/bookings/deeplink/DeepLink;", "", "flightRegistrationId", "orderId", "Lmd0/hy0;", "pageOrigin", "redirectUrl", "Lmd0/cy0;", "source", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/hy0;Ljava/lang/String;Lmd0/cy0;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lmd0/hy0;", "component4", "component5", "()Lmd0/cy0;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lmd0/hy0;Ljava/lang/String;Lmd0/cy0;)Lcom/expedia/bookings/deeplink/FlightDelayBenefitDeepLink;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getFlightRegistrationId", "getOrderId", "Lmd0/hy0;", "getPageOrigin", "getRedirectUrl", "Lmd0/cy0;", "getSource", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class FlightDelayBenefitDeepLink implements DeepLink {
    private final String flightRegistrationId;
    private final String orderId;
    private final hy0 pageOrigin;
    private final String redirectUrl;
    private final cy0 source;

    public FlightDelayBenefitDeepLink(String str, String str2, hy0 hy0Var, String str3, cy0 cy0Var) {
        this.flightRegistrationId = str;
        this.orderId = str2;
        this.pageOrigin = hy0Var;
        this.redirectUrl = str3;
        this.source = cy0Var;
    }

    public static /* synthetic */ FlightDelayBenefitDeepLink copy$default(FlightDelayBenefitDeepLink flightDelayBenefitDeepLink, String str, String str2, hy0 hy0Var, String str3, cy0 cy0Var, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = flightDelayBenefitDeepLink.flightRegistrationId;
        }
        if ((i14 & 2) != 0) {
            str2 = flightDelayBenefitDeepLink.orderId;
        }
        if ((i14 & 4) != 0) {
            hy0Var = flightDelayBenefitDeepLink.pageOrigin;
        }
        if ((i14 & 8) != 0) {
            str3 = flightDelayBenefitDeepLink.redirectUrl;
        }
        if ((i14 & 16) != 0) {
            cy0Var = flightDelayBenefitDeepLink.source;
        }
        cy0 cy0Var2 = cy0Var;
        hy0 hy0Var2 = hy0Var;
        return flightDelayBenefitDeepLink.copy(str, str2, hy0Var2, str3, cy0Var2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getFlightRegistrationId() {
        return this.flightRegistrationId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    /* renamed from: component3, reason: from getter */
    public final hy0 getPageOrigin() {
        return this.pageOrigin;
    }

    /* renamed from: component4, reason: from getter */
    public final String getRedirectUrl() {
        return this.redirectUrl;
    }

    /* renamed from: component5, reason: from getter */
    public final cy0 getSource() {
        return this.source;
    }

    @NotNull
    public final FlightDelayBenefitDeepLink copy(String flightRegistrationId, String orderId, hy0 pageOrigin, String redirectUrl, cy0 source) {
        return new FlightDelayBenefitDeepLink(flightRegistrationId, orderId, pageOrigin, redirectUrl, source);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightDelayBenefitDeepLink)) {
            return false;
        }
        FlightDelayBenefitDeepLink flightDelayBenefitDeepLink = (FlightDelayBenefitDeepLink) other;
        return Intrinsics.m123810e(this.flightRegistrationId, flightDelayBenefitDeepLink.flightRegistrationId) && Intrinsics.m123810e(this.orderId, flightDelayBenefitDeepLink.orderId) && this.pageOrigin == flightDelayBenefitDeepLink.pageOrigin && Intrinsics.m123810e(this.redirectUrl, flightDelayBenefitDeepLink.redirectUrl) && this.source == flightDelayBenefitDeepLink.source;
    }

    public final String getFlightRegistrationId() {
        return this.flightRegistrationId;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final hy0 getPageOrigin() {
        return this.pageOrigin;
    }

    public final String getRedirectUrl() {
        return this.redirectUrl;
    }

    public final cy0 getSource() {
        return this.source;
    }

    public int hashCode() {
        String str = this.flightRegistrationId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.orderId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        hy0 hy0Var = this.pageOrigin;
        int iHashCode3 = (iHashCode2 + (hy0Var == null ? 0 : hy0Var.hashCode())) * 31;
        String str3 = this.redirectUrl;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        cy0 cy0Var = this.source;
        return iHashCode4 + (cy0Var != null ? cy0Var.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightDelayBenefitDeepLink(flightRegistrationId=" + this.flightRegistrationId + ", orderId=" + this.orderId + ", pageOrigin=" + this.pageOrigin + ", redirectUrl=" + this.redirectUrl + ", source=" + this.source + ")";
    }
}
