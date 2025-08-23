package com.expedia.bookings.deeplink;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelInfositeSEONativeDeeplink.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/HotelInfositeSEONativeDeeplink;", "Lcom/expedia/bookings/deeplink/DeepLink;", "hotelDeepLink", "Lcom/expedia/bookings/deeplink/HotelDeepLink;", "<init>", "(Lcom/expedia/bookings/deeplink/HotelDeepLink;)V", "getHotelDeepLink", "()Lcom/expedia/bookings/deeplink/HotelDeepLink;", "setHotelDeepLink", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class HotelInfositeSEONativeDeeplink implements DeepLink {

    @NotNull
    private HotelDeepLink hotelDeepLink;

    public HotelInfositeSEONativeDeeplink(@NotNull HotelDeepLink hotelDeepLink) {
        Intrinsics.checkNotNullParameter(hotelDeepLink, "hotelDeepLink");
        this.hotelDeepLink = hotelDeepLink;
    }

    public static /* synthetic */ HotelInfositeSEONativeDeeplink copy$default(HotelInfositeSEONativeDeeplink hotelInfositeSEONativeDeeplink, HotelDeepLink hotelDeepLink, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            hotelDeepLink = hotelInfositeSEONativeDeeplink.hotelDeepLink;
        }
        return hotelInfositeSEONativeDeeplink.copy(hotelDeepLink);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final HotelDeepLink getHotelDeepLink() {
        return this.hotelDeepLink;
    }

    @NotNull
    public final HotelInfositeSEONativeDeeplink copy(@NotNull HotelDeepLink hotelDeepLink) {
        Intrinsics.checkNotNullParameter(hotelDeepLink, "hotelDeepLink");
        return new HotelInfositeSEONativeDeeplink(hotelDeepLink);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof HotelInfositeSEONativeDeeplink) && Intrinsics.m123810e(this.hotelDeepLink, ((HotelInfositeSEONativeDeeplink) other).hotelDeepLink);
    }

    @NotNull
    public final HotelDeepLink getHotelDeepLink() {
        return this.hotelDeepLink;
    }

    public int hashCode() {
        return this.hotelDeepLink.hashCode();
    }

    public final void setHotelDeepLink(@NotNull HotelDeepLink hotelDeepLink) {
        Intrinsics.checkNotNullParameter(hotelDeepLink, "<set-?>");
        this.hotelDeepLink = hotelDeepLink;
    }

    @NotNull
    public String toString() {
        return "HotelInfositeSEONativeDeeplink(hotelDeepLink=" + this.hotelDeepLink + ")";
    }
}
