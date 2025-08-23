package com.expedia.offline.models;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsForOfflineView.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/offline/models/OfflineTrip;", "", "tripViewId", "", "offlineTripItems", "", "Lcom/expedia/offline/models/OfflineTripItem;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getTripViewId", "()Ljava/lang/String;", "getOfflineTripItems", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class OfflineTrip {
    public static final int $stable = 8;

    @NotNull
    private final List<OfflineTripItem> offlineTripItems;

    @NotNull
    private final String tripViewId;

    public OfflineTrip(@NotNull String tripViewId, @NotNull List<OfflineTripItem> offlineTripItems) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        Intrinsics.checkNotNullParameter(offlineTripItems, "offlineTripItems");
        this.tripViewId = tripViewId;
        this.offlineTripItems = offlineTripItems;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OfflineTrip copy$default(OfflineTrip offlineTrip, String str, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = offlineTrip.tripViewId;
        }
        if ((i14 & 2) != 0) {
            list = offlineTrip.offlineTripItems;
        }
        return offlineTrip.copy(str, list);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getTripViewId() {
        return this.tripViewId;
    }

    @NotNull
    public final List<OfflineTripItem> component2() {
        return this.offlineTripItems;
    }

    @NotNull
    public final OfflineTrip copy(@NotNull String tripViewId, @NotNull List<OfflineTripItem> offlineTripItems) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        Intrinsics.checkNotNullParameter(offlineTripItems, "offlineTripItems");
        return new OfflineTrip(tripViewId, offlineTripItems);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OfflineTrip)) {
            return false;
        }
        OfflineTrip offlineTrip = (OfflineTrip) other;
        return Intrinsics.m123810e(this.tripViewId, offlineTrip.tripViewId) && Intrinsics.m123810e(this.offlineTripItems, offlineTrip.offlineTripItems);
    }

    @NotNull
    public final List<OfflineTripItem> getOfflineTripItems() {
        return this.offlineTripItems;
    }

    @NotNull
    public final String getTripViewId() {
        return this.tripViewId;
    }

    public int hashCode() {
        return (this.tripViewId.hashCode() * 31) + this.offlineTripItems.hashCode();
    }

    @NotNull
    public String toString() {
        return "OfflineTrip(tripViewId=" + this.tripViewId + ", offlineTripItems=" + this.offlineTripItems + ")";
    }
}
