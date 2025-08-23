package com.expedia.bookings.tabletmap;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripData.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/tabletmap/TripData;", "", "tripId", "", "tripItemId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTripId", "()Ljava/lang/String;", "getTripItemId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class TripData {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final TripData EMPTY = new TripData("", null);

    @NotNull
    private final String tripId;
    private final String tripItemId;

    /* compiled from: TripData.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/tabletmap/TripData$Companion;", "", "<init>", "()V", "EMPTY", "Lcom/expedia/bookings/tabletmap/TripData;", "getEMPTY", "()Lcom/expedia/bookings/tabletmap/TripData;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final TripData getEMPTY() {
            return TripData.EMPTY;
        }

        private Companion() {
        }
    }

    public TripData(@NotNull String tripId, String str) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        this.tripId = tripId;
        this.tripItemId = str;
    }

    public static /* synthetic */ TripData copy$default(TripData tripData, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = tripData.tripId;
        }
        if ((i14 & 2) != 0) {
            str2 = tripData.tripItemId;
        }
        return tripData.copy(str, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTripItemId() {
        return this.tripItemId;
    }

    @NotNull
    public final TripData copy(@NotNull String tripId, String tripItemId) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        return new TripData(tripId, tripItemId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripData)) {
            return false;
        }
        TripData tripData = (TripData) other;
        return Intrinsics.m123810e(this.tripId, tripData.tripId) && Intrinsics.m123810e(this.tripItemId, tripData.tripItemId);
    }

    @NotNull
    public final String getTripId() {
        return this.tripId;
    }

    public final String getTripItemId() {
        return this.tripItemId;
    }

    public int hashCode() {
        int iHashCode = this.tripId.hashCode() * 31;
        String str = this.tripItemId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "TripData(tripId=" + this.tripId + ", tripItemId=" + this.tripItemId + ")";
    }

    public /* synthetic */ TripData(String str, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : str2);
    }
}
