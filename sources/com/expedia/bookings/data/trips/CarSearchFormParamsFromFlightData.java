package com.expedia.bookings.data.trips;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarSearchFormParamsFromFlightData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/data/trips/CarSearchFormParamsFromFlightData;", "", "outboundFlight", "Lcom/expedia/bookings/data/trips/CarLocationDateTime;", "inboundFlight", "<init>", "(Lcom/expedia/bookings/data/trips/CarLocationDateTime;Lcom/expedia/bookings/data/trips/CarLocationDateTime;)V", "getOutboundFlight", "()Lcom/expedia/bookings/data/trips/CarLocationDateTime;", "getInboundFlight", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class CarSearchFormParamsFromFlightData {

    @NotNull
    private final CarLocationDateTime inboundFlight;

    @NotNull
    private final CarLocationDateTime outboundFlight;

    public CarSearchFormParamsFromFlightData(@NotNull CarLocationDateTime outboundFlight, @NotNull CarLocationDateTime inboundFlight) {
        Intrinsics.checkNotNullParameter(outboundFlight, "outboundFlight");
        Intrinsics.checkNotNullParameter(inboundFlight, "inboundFlight");
        this.outboundFlight = outboundFlight;
        this.inboundFlight = inboundFlight;
    }

    public static /* synthetic */ CarSearchFormParamsFromFlightData copy$default(CarSearchFormParamsFromFlightData carSearchFormParamsFromFlightData, CarLocationDateTime carLocationDateTime, CarLocationDateTime carLocationDateTime2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            carLocationDateTime = carSearchFormParamsFromFlightData.outboundFlight;
        }
        if ((i14 & 2) != 0) {
            carLocationDateTime2 = carSearchFormParamsFromFlightData.inboundFlight;
        }
        return carSearchFormParamsFromFlightData.copy(carLocationDateTime, carLocationDateTime2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final CarLocationDateTime getOutboundFlight() {
        return this.outboundFlight;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final CarLocationDateTime getInboundFlight() {
        return this.inboundFlight;
    }

    @NotNull
    public final CarSearchFormParamsFromFlightData copy(@NotNull CarLocationDateTime outboundFlight, @NotNull CarLocationDateTime inboundFlight) {
        Intrinsics.checkNotNullParameter(outboundFlight, "outboundFlight");
        Intrinsics.checkNotNullParameter(inboundFlight, "inboundFlight");
        return new CarSearchFormParamsFromFlightData(outboundFlight, inboundFlight);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarSearchFormParamsFromFlightData)) {
            return false;
        }
        CarSearchFormParamsFromFlightData carSearchFormParamsFromFlightData = (CarSearchFormParamsFromFlightData) other;
        return Intrinsics.m123810e(this.outboundFlight, carSearchFormParamsFromFlightData.outboundFlight) && Intrinsics.m123810e(this.inboundFlight, carSearchFormParamsFromFlightData.inboundFlight);
    }

    @NotNull
    public final CarLocationDateTime getInboundFlight() {
        return this.inboundFlight;
    }

    @NotNull
    public final CarLocationDateTime getOutboundFlight() {
        return this.outboundFlight;
    }

    public int hashCode() {
        return (this.outboundFlight.hashCode() * 31) + this.inboundFlight.hashCode();
    }

    @NotNull
    public String toString() {
        return "CarSearchFormParamsFromFlightData(outboundFlight=" + this.outboundFlight + ", inboundFlight=" + this.inboundFlight + ")";
    }
}
