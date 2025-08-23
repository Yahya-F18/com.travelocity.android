package com.expedia.bookings.apollographql.type;

import com.salesforce.marketingcloud.storage.p158db.C20311h;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CoordinatesInput.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/CoordinatesInput;", "", C20311h.a.f69492b, "", C20311h.a.f69493c, "<init>", "(DD)V", "getLatitude", "()D", "getLongitude", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class CoordinatesInput {
    private final double latitude;
    private final double longitude;

    public CoordinatesInput(double d14, double d15) {
        this.latitude = d14;
        this.longitude = d15;
    }

    public static /* synthetic */ CoordinatesInput copy$default(CoordinatesInput coordinatesInput, double d14, double d15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            d14 = coordinatesInput.latitude;
        }
        if ((i14 & 2) != 0) {
            d15 = coordinatesInput.longitude;
        }
        return coordinatesInput.copy(d14, d15);
    }

    /* renamed from: component1, reason: from getter */
    public final double getLatitude() {
        return this.latitude;
    }

    /* renamed from: component2, reason: from getter */
    public final double getLongitude() {
        return this.longitude;
    }

    @NotNull
    public final CoordinatesInput copy(double latitude, double longitude) {
        return new CoordinatesInput(latitude, longitude);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CoordinatesInput)) {
            return false;
        }
        CoordinatesInput coordinatesInput = (CoordinatesInput) other;
        return Double.compare(this.latitude, coordinatesInput.latitude) == 0 && Double.compare(this.longitude, coordinatesInput.longitude) == 0;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    public int hashCode() {
        return (Double.hashCode(this.latitude) * 31) + Double.hashCode(this.longitude);
    }

    @NotNull
    public String toString() {
        return "CoordinatesInput(latitude=" + this.latitude + ", longitude=" + this.longitude + ")";
    }
}
