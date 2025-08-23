package com.expedia.bookings.deeplink;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightSearchResultNativeDeepLink.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/FlightSearchResultNativeDeepLink;", "Lcom/expedia/bookings/deeplink/DeepLink;", "flightDeepLink", "Lcom/expedia/bookings/deeplink/FlightDeepLink;", "<init>", "(Lcom/expedia/bookings/deeplink/FlightDeepLink;)V", "getFlightDeepLink", "()Lcom/expedia/bookings/deeplink/FlightDeepLink;", "setFlightDeepLink", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class FlightSearchResultNativeDeepLink implements DeepLink {

    @NotNull
    private FlightDeepLink flightDeepLink;

    public FlightSearchResultNativeDeepLink(@NotNull FlightDeepLink flightDeepLink) {
        Intrinsics.checkNotNullParameter(flightDeepLink, "flightDeepLink");
        this.flightDeepLink = flightDeepLink;
    }

    public static /* synthetic */ FlightSearchResultNativeDeepLink copy$default(FlightSearchResultNativeDeepLink flightSearchResultNativeDeepLink, FlightDeepLink flightDeepLink, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            flightDeepLink = flightSearchResultNativeDeepLink.flightDeepLink;
        }
        return flightSearchResultNativeDeepLink.copy(flightDeepLink);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final FlightDeepLink getFlightDeepLink() {
        return this.flightDeepLink;
    }

    @NotNull
    public final FlightSearchResultNativeDeepLink copy(@NotNull FlightDeepLink flightDeepLink) {
        Intrinsics.checkNotNullParameter(flightDeepLink, "flightDeepLink");
        return new FlightSearchResultNativeDeepLink(flightDeepLink);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FlightSearchResultNativeDeepLink) && Intrinsics.m123810e(this.flightDeepLink, ((FlightSearchResultNativeDeepLink) other).flightDeepLink);
    }

    @NotNull
    public final FlightDeepLink getFlightDeepLink() {
        return this.flightDeepLink;
    }

    public int hashCode() {
        return this.flightDeepLink.hashCode();
    }

    public final void setFlightDeepLink(@NotNull FlightDeepLink flightDeepLink) {
        Intrinsics.checkNotNullParameter(flightDeepLink, "<set-?>");
        this.flightDeepLink = flightDeepLink;
    }

    @NotNull
    public String toString() {
        return "FlightSearchResultNativeDeepLink(flightDeepLink=" + this.flightDeepLink + ")";
    }
}
