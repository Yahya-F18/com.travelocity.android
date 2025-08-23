package com.expedia.bookings.data;

import com.expedia.destination.navigation.ScreenKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: GooglePlacesResponse.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/data/PlaceResult;", "", PlaceTypes.ADDRESS, "", ScreenKt.TRAVEL_GUIDE_ARGUMENT_NAME, "rating", "", "geometry", "Lcom/expedia/bookings/data/PlaceGeometry;", "<init>", "(Ljava/lang/String;Ljava/lang/String;FLcom/expedia/bookings/data/PlaceGeometry;)V", "getAddress", "()Ljava/lang/String;", "getPlaceId", "getRating", "()F", "getGeometry", "()Lcom/expedia/bookings/data/PlaceGeometry;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PlaceResult {

    @InterfaceC55851c("formatted_address")
    @NotNull
    private final String address;

    @NotNull
    private final PlaceGeometry geometry;

    @InterfaceC55851c("place_id")
    @NotNull
    private final String placeId;
    private final float rating;

    public PlaceResult(@NotNull String address, @NotNull String placeId, float f14, @NotNull PlaceGeometry geometry) {
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(placeId, "placeId");
        Intrinsics.checkNotNullParameter(geometry, "geometry");
        this.address = address;
        this.placeId = placeId;
        this.rating = f14;
        this.geometry = geometry;
    }

    public static /* synthetic */ PlaceResult copy$default(PlaceResult placeResult, String str, String str2, float f14, PlaceGeometry placeGeometry, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = placeResult.address;
        }
        if ((i14 & 2) != 0) {
            str2 = placeResult.placeId;
        }
        if ((i14 & 4) != 0) {
            f14 = placeResult.rating;
        }
        if ((i14 & 8) != 0) {
            placeGeometry = placeResult.geometry;
        }
        return placeResult.copy(str, str2, f14, placeGeometry);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getAddress() {
        return this.address;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getPlaceId() {
        return this.placeId;
    }

    /* renamed from: component3, reason: from getter */
    public final float getRating() {
        return this.rating;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final PlaceGeometry getGeometry() {
        return this.geometry;
    }

    @NotNull
    public final PlaceResult copy(@NotNull String address, @NotNull String placeId, float rating, @NotNull PlaceGeometry geometry) {
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(placeId, "placeId");
        Intrinsics.checkNotNullParameter(geometry, "geometry");
        return new PlaceResult(address, placeId, rating, geometry);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlaceResult)) {
            return false;
        }
        PlaceResult placeResult = (PlaceResult) other;
        return Intrinsics.m123810e(this.address, placeResult.address) && Intrinsics.m123810e(this.placeId, placeResult.placeId) && Float.compare(this.rating, placeResult.rating) == 0 && Intrinsics.m123810e(this.geometry, placeResult.geometry);
    }

    @NotNull
    public final String getAddress() {
        return this.address;
    }

    @NotNull
    public final PlaceGeometry getGeometry() {
        return this.geometry;
    }

    @NotNull
    public final String getPlaceId() {
        return this.placeId;
    }

    public final float getRating() {
        return this.rating;
    }

    public int hashCode() {
        return (((((this.address.hashCode() * 31) + this.placeId.hashCode()) * 31) + Float.hashCode(this.rating)) * 31) + this.geometry.hashCode();
    }

    @NotNull
    public String toString() {
        return "PlaceResult(address=" + this.address + ", placeId=" + this.placeId + ", rating=" + this.rating + ", geometry=" + this.geometry + ")";
    }
}
