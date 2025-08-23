package com.expedia.bookings.apollographql.fragment;

import com.salesforce.marketingcloud.storage.p158db.C20311h;
import kotlin.Metadata;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: CoordinateObject.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\b¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/CoordinateObject;", "Lma/m0;", "", C20311h.a.f69492b, C20311h.a.f69493c, "<init>", "(DD)V", "component1", "()D", "component2", "copy", "(DD)Lcom/expedia/bookings/apollographql/fragment/CoordinateObject;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "D", "getLatitude", "getLongitude", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class CoordinateObject implements InterfaceC46486m0 {
    private final double latitude;
    private final double longitude;

    public CoordinateObject(double d14, double d15) {
        this.latitude = d14;
        this.longitude = d15;
    }

    public static /* synthetic */ CoordinateObject copy$default(CoordinateObject coordinateObject, double d14, double d15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            d14 = coordinateObject.latitude;
        }
        if ((i14 & 2) != 0) {
            d15 = coordinateObject.longitude;
        }
        return coordinateObject.copy(d14, d15);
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
    public final CoordinateObject copy(double latitude, double longitude) {
        return new CoordinateObject(latitude, longitude);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CoordinateObject)) {
            return false;
        }
        CoordinateObject coordinateObject = (CoordinateObject) other;
        return Double.compare(this.latitude, coordinateObject.latitude) == 0 && Double.compare(this.longitude, coordinateObject.longitude) == 0;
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
        return "CoordinateObject(latitude=" + this.latitude + ", longitude=" + this.longitude + ")";
    }
}
