package com.expedia.bookings.data.p075lx;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXDistanceInfo.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/data/lx/LXDistanceInfo;", "", "source", "Lcom/expedia/bookings/data/lx/LocationType;", "distance", "", "distanceUnit", "Lcom/expedia/bookings/data/lx/DistanceUnit;", "<init>", "(Lcom/expedia/bookings/data/lx/LocationType;FLcom/expedia/bookings/data/lx/DistanceUnit;)V", "getSource", "()Lcom/expedia/bookings/data/lx/LocationType;", "getDistance", "()F", "getDistanceUnit", "()Lcom/expedia/bookings/data/lx/DistanceUnit;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class LXDistanceInfo {
    private final float distance;

    @NotNull
    private final DistanceUnit distanceUnit;

    @NotNull
    private final LocationType source;

    public LXDistanceInfo(@NotNull LocationType source, float f14, @NotNull DistanceUnit distanceUnit) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(distanceUnit, "distanceUnit");
        this.source = source;
        this.distance = f14;
        this.distanceUnit = distanceUnit;
    }

    public static /* synthetic */ LXDistanceInfo copy$default(LXDistanceInfo lXDistanceInfo, LocationType locationType, float f14, DistanceUnit distanceUnit, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            locationType = lXDistanceInfo.source;
        }
        if ((i14 & 2) != 0) {
            f14 = lXDistanceInfo.distance;
        }
        if ((i14 & 4) != 0) {
            distanceUnit = lXDistanceInfo.distanceUnit;
        }
        return lXDistanceInfo.copy(locationType, f14, distanceUnit);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final LocationType getSource() {
        return this.source;
    }

    /* renamed from: component2, reason: from getter */
    public final float getDistance() {
        return this.distance;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final DistanceUnit getDistanceUnit() {
        return this.distanceUnit;
    }

    @NotNull
    public final LXDistanceInfo copy(@NotNull LocationType source, float distance, @NotNull DistanceUnit distanceUnit) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(distanceUnit, "distanceUnit");
        return new LXDistanceInfo(source, distance, distanceUnit);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LXDistanceInfo)) {
            return false;
        }
        LXDistanceInfo lXDistanceInfo = (LXDistanceInfo) other;
        return this.source == lXDistanceInfo.source && Float.compare(this.distance, lXDistanceInfo.distance) == 0 && this.distanceUnit == lXDistanceInfo.distanceUnit;
    }

    public final float getDistance() {
        return this.distance;
    }

    @NotNull
    public final DistanceUnit getDistanceUnit() {
        return this.distanceUnit;
    }

    @NotNull
    public final LocationType getSource() {
        return this.source;
    }

    public int hashCode() {
        return (((this.source.hashCode() * 31) + Float.hashCode(this.distance)) * 31) + this.distanceUnit.hashCode();
    }

    @NotNull
    public String toString() {
        return "LXDistanceInfo(source=" + this.source + ", distance=" + this.distance + ", distanceUnit=" + this.distanceUnit + ")";
    }
}
