package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Amenities.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/Amenity;", "", "name", "", "type", "Lcom/expedia/bookings/itin/tripstore/data/AmenityType;", "udsToken", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/itin/tripstore/data/AmenityType;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getType", "()Lcom/expedia/bookings/itin/tripstore/data/AmenityType;", "getUdsToken", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class Amenity {

    @NotNull
    private final String name;
    private final AmenityType type;

    @NotNull
    private final String udsToken;

    public Amenity(@NotNull String name, AmenityType amenityType, @NotNull String udsToken) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(udsToken, "udsToken");
        this.name = name;
        this.type = amenityType;
        this.udsToken = udsToken;
    }

    public static /* synthetic */ Amenity copy$default(Amenity amenity, String str, AmenityType amenityType, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = amenity.name;
        }
        if ((i14 & 2) != 0) {
            amenityType = amenity.type;
        }
        if ((i14 & 4) != 0) {
            str2 = amenity.udsToken;
        }
        return amenity.copy(str, amenityType, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component2, reason: from getter */
    public final AmenityType getType() {
        return this.type;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getUdsToken() {
        return this.udsToken;
    }

    @NotNull
    public final Amenity copy(@NotNull String name, AmenityType type, @NotNull String udsToken) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(udsToken, "udsToken");
        return new Amenity(name, type, udsToken);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Amenity)) {
            return false;
        }
        Amenity amenity = (Amenity) other;
        return Intrinsics.m123810e(this.name, amenity.name) && this.type == amenity.type && Intrinsics.m123810e(this.udsToken, amenity.udsToken);
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final AmenityType getType() {
        return this.type;
    }

    @NotNull
    public final String getUdsToken() {
        return this.udsToken;
    }

    public int hashCode() {
        int iHashCode = this.name.hashCode() * 31;
        AmenityType amenityType = this.type;
        return ((iHashCode + (amenityType == null ? 0 : amenityType.hashCode())) * 31) + this.udsToken.hashCode();
    }

    @NotNull
    public String toString() {
        return "Amenity(name=" + this.name + ", type=" + this.type + ", udsToken=" + this.udsToken + ")";
    }
}
