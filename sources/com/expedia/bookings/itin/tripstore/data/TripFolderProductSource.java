package com.expedia.bookings.itin.tripstore.data;

import com.expedia.flights.shared.FlightsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripFolder.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/TripFolderProductSource;", "", "tripId", "", "uniqueID", FlightsConstants.LEG_NUMBER, "type", "Lcom/expedia/bookings/itin/tripstore/data/TripFolderProductSourceType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/itin/tripstore/data/TripFolderProductSourceType;)V", "getTripId", "()Ljava/lang/String;", "getUniqueID", "getLegNumber", "getType", "()Lcom/expedia/bookings/itin/tripstore/data/TripFolderProductSourceType;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class TripFolderProductSource {
    private final String legNumber;

    @NotNull
    private final String tripId;
    private final TripFolderProductSourceType type;
    private final String uniqueID;

    public TripFolderProductSource(@NotNull String tripId, String str, String str2, TripFolderProductSourceType tripFolderProductSourceType) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        this.tripId = tripId;
        this.uniqueID = str;
        this.legNumber = str2;
        this.type = tripFolderProductSourceType;
    }

    public static /* synthetic */ TripFolderProductSource copy$default(TripFolderProductSource tripFolderProductSource, String str, String str2, String str3, TripFolderProductSourceType tripFolderProductSourceType, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = tripFolderProductSource.tripId;
        }
        if ((i14 & 2) != 0) {
            str2 = tripFolderProductSource.uniqueID;
        }
        if ((i14 & 4) != 0) {
            str3 = tripFolderProductSource.legNumber;
        }
        if ((i14 & 8) != 0) {
            tripFolderProductSourceType = tripFolderProductSource.type;
        }
        return tripFolderProductSource.copy(str, str2, str3, tripFolderProductSourceType);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getUniqueID() {
        return this.uniqueID;
    }

    /* renamed from: component3, reason: from getter */
    public final String getLegNumber() {
        return this.legNumber;
    }

    /* renamed from: component4, reason: from getter */
    public final TripFolderProductSourceType getType() {
        return this.type;
    }

    @NotNull
    public final TripFolderProductSource copy(@NotNull String tripId, String uniqueID, String legNumber, TripFolderProductSourceType type) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        return new TripFolderProductSource(tripId, uniqueID, legNumber, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripFolderProductSource)) {
            return false;
        }
        TripFolderProductSource tripFolderProductSource = (TripFolderProductSource) other;
        return Intrinsics.m123810e(this.tripId, tripFolderProductSource.tripId) && Intrinsics.m123810e(this.uniqueID, tripFolderProductSource.uniqueID) && Intrinsics.m123810e(this.legNumber, tripFolderProductSource.legNumber) && this.type == tripFolderProductSource.type;
    }

    public final String getLegNumber() {
        return this.legNumber;
    }

    @NotNull
    public final String getTripId() {
        return this.tripId;
    }

    public final TripFolderProductSourceType getType() {
        return this.type;
    }

    public final String getUniqueID() {
        return this.uniqueID;
    }

    public int hashCode() {
        int iHashCode = this.tripId.hashCode() * 31;
        String str = this.uniqueID;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.legNumber;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        TripFolderProductSourceType tripFolderProductSourceType = this.type;
        return iHashCode3 + (tripFolderProductSourceType != null ? tripFolderProductSourceType.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripFolderProductSource(tripId=" + this.tripId + ", uniqueID=" + this.uniqueID + ", legNumber=" + this.legNumber + ", type=" + this.type + ")";
    }
}
