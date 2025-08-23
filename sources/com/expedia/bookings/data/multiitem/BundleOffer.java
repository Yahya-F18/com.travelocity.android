package com.expedia.bookings.data.multiitem;

import com.expedia.bookings.data.flights.FlightLeg;
import com.expedia.bookings.data.hotels.Hotel;
import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BundleOffer.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J-\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/bookings/data/multiitem/BundleOffer;", "", Constants.PRODUCT_HOTEL, "Lcom/expedia/bookings/data/hotels/Hotel;", "outboundFlight", "Lcom/expedia/bookings/data/flights/FlightLeg;", "inboundFlight", "<init>", "(Lcom/expedia/bookings/data/hotels/Hotel;Lcom/expedia/bookings/data/flights/FlightLeg;Lcom/expedia/bookings/data/flights/FlightLeg;)V", "getHotel", "()Lcom/expedia/bookings/data/hotels/Hotel;", "setHotel", "(Lcom/expedia/bookings/data/hotels/Hotel;)V", "getOutboundFlight", "()Lcom/expedia/bookings/data/flights/FlightLeg;", "setOutboundFlight", "(Lcom/expedia/bookings/data/flights/FlightLeg;)V", "getInboundFlight", "setInboundFlight", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class BundleOffer {
    private Hotel hotel;
    private FlightLeg inboundFlight;
    private FlightLeg outboundFlight;

    public BundleOffer(Hotel hotel, FlightLeg flightLeg, FlightLeg flightLeg2) {
        this.hotel = hotel;
        this.outboundFlight = flightLeg;
        this.inboundFlight = flightLeg2;
    }

    public static /* synthetic */ BundleOffer copy$default(BundleOffer bundleOffer, Hotel hotel, FlightLeg flightLeg, FlightLeg flightLeg2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            hotel = bundleOffer.hotel;
        }
        if ((i14 & 2) != 0) {
            flightLeg = bundleOffer.outboundFlight;
        }
        if ((i14 & 4) != 0) {
            flightLeg2 = bundleOffer.inboundFlight;
        }
        return bundleOffer.copy(hotel, flightLeg, flightLeg2);
    }

    /* renamed from: component1, reason: from getter */
    public final Hotel getHotel() {
        return this.hotel;
    }

    /* renamed from: component2, reason: from getter */
    public final FlightLeg getOutboundFlight() {
        return this.outboundFlight;
    }

    /* renamed from: component3, reason: from getter */
    public final FlightLeg getInboundFlight() {
        return this.inboundFlight;
    }

    @NotNull
    public final BundleOffer copy(Hotel hotel, FlightLeg outboundFlight, FlightLeg inboundFlight) {
        return new BundleOffer(hotel, outboundFlight, inboundFlight);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BundleOffer)) {
            return false;
        }
        BundleOffer bundleOffer = (BundleOffer) other;
        return Intrinsics.m123810e(this.hotel, bundleOffer.hotel) && Intrinsics.m123810e(this.outboundFlight, bundleOffer.outboundFlight) && Intrinsics.m123810e(this.inboundFlight, bundleOffer.inboundFlight);
    }

    public final Hotel getHotel() {
        return this.hotel;
    }

    public final FlightLeg getInboundFlight() {
        return this.inboundFlight;
    }

    public final FlightLeg getOutboundFlight() {
        return this.outboundFlight;
    }

    public int hashCode() {
        Hotel hotel = this.hotel;
        int iHashCode = (hotel == null ? 0 : hotel.hashCode()) * 31;
        FlightLeg flightLeg = this.outboundFlight;
        int iHashCode2 = (iHashCode + (flightLeg == null ? 0 : flightLeg.hashCode())) * 31;
        FlightLeg flightLeg2 = this.inboundFlight;
        return iHashCode2 + (flightLeg2 != null ? flightLeg2.hashCode() : 0);
    }

    public final void setHotel(Hotel hotel) {
        this.hotel = hotel;
    }

    public final void setInboundFlight(FlightLeg flightLeg) {
        this.inboundFlight = flightLeg;
    }

    public final void setOutboundFlight(FlightLeg flightLeg) {
        this.outboundFlight = flightLeg;
    }

    @NotNull
    public String toString() {
        return "BundleOffer(hotel=" + this.hotel + ", outboundFlight=" + this.outboundFlight + ", inboundFlight=" + this.inboundFlight + ")";
    }
}
