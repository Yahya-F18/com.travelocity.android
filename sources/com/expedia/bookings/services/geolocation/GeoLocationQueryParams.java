package com.expedia.bookings.services.geolocation;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.CoordinatesInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: GeoLocationQueryParams.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/services/geolocation/GeoLocationQueryParams;", "", "Lmd0/m50;", "coordinatesInput", "", "expUserId", "<init>", "(Lmd0/m50;Ljava/lang/String;)V", "component1", "()Lmd0/m50;", "component2", "()Ljava/lang/String;", "copy", "(Lmd0/m50;Ljava/lang/String;)Lcom/expedia/bookings/services/geolocation/GeoLocationQueryParams;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmd0/m50;", "getCoordinatesInput", "Ljava/lang/String;", "getExpUserId", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class GeoLocationQueryParams {
    private final CoordinatesInput coordinatesInput;

    @NotNull
    private final String expUserId;

    public GeoLocationQueryParams(CoordinatesInput coordinatesInput, @NotNull String expUserId) {
        Intrinsics.checkNotNullParameter(expUserId, "expUserId");
        this.coordinatesInput = coordinatesInput;
        this.expUserId = expUserId;
    }

    public static /* synthetic */ GeoLocationQueryParams copy$default(GeoLocationQueryParams geoLocationQueryParams, CoordinatesInput coordinatesInput, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            coordinatesInput = geoLocationQueryParams.coordinatesInput;
        }
        if ((i14 & 2) != 0) {
            str = geoLocationQueryParams.expUserId;
        }
        return geoLocationQueryParams.copy(coordinatesInput, str);
    }

    /* renamed from: component1, reason: from getter */
    public final CoordinatesInput getCoordinatesInput() {
        return this.coordinatesInput;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getExpUserId() {
        return this.expUserId;
    }

    @NotNull
    public final GeoLocationQueryParams copy(CoordinatesInput coordinatesInput, @NotNull String expUserId) {
        Intrinsics.checkNotNullParameter(expUserId, "expUserId");
        return new GeoLocationQueryParams(coordinatesInput, expUserId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeoLocationQueryParams)) {
            return false;
        }
        GeoLocationQueryParams geoLocationQueryParams = (GeoLocationQueryParams) other;
        return Intrinsics.m123810e(this.coordinatesInput, geoLocationQueryParams.coordinatesInput) && Intrinsics.m123810e(this.expUserId, geoLocationQueryParams.expUserId);
    }

    public final CoordinatesInput getCoordinatesInput() {
        return this.coordinatesInput;
    }

    @NotNull
    public final String getExpUserId() {
        return this.expUserId;
    }

    public int hashCode() {
        CoordinatesInput coordinatesInput = this.coordinatesInput;
        return ((coordinatesInput == null ? 0 : coordinatesInput.hashCode()) * 31) + this.expUserId.hashCode();
    }

    @NotNull
    public String toString() {
        return "GeoLocationQueryParams(coordinatesInput=" + this.coordinatesInput + ", expUserId=" + this.expUserId + ")";
    }
}
