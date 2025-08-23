package com.expedia.offline.models;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsForOfflineView.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003J/\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/offline/models/OfflineTripItem;", "", "tripItemId", "", "refreshInterval", "", "essentialInfoIds", "", "<init>", "(Ljava/lang/String;ILjava/util/List;)V", "getTripItemId", "()Ljava/lang/String;", "getRefreshInterval", "()I", "getEssentialInfoIds", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class OfflineTripItem {
    public static final int $stable = 8;
    private final List<String> essentialInfoIds;
    private final int refreshInterval;

    @NotNull
    private final String tripItemId;

    public OfflineTripItem(@NotNull String tripItemId, int i14, List<String> list) {
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        this.tripItemId = tripItemId;
        this.refreshInterval = i14;
        this.essentialInfoIds = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OfflineTripItem copy$default(OfflineTripItem offlineTripItem, String str, int i14, List list, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            str = offlineTripItem.tripItemId;
        }
        if ((i15 & 2) != 0) {
            i14 = offlineTripItem.refreshInterval;
        }
        if ((i15 & 4) != 0) {
            list = offlineTripItem.essentialInfoIds;
        }
        return offlineTripItem.copy(str, i14, list);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getTripItemId() {
        return this.tripItemId;
    }

    /* renamed from: component2, reason: from getter */
    public final int getRefreshInterval() {
        return this.refreshInterval;
    }

    public final List<String> component3() {
        return this.essentialInfoIds;
    }

    @NotNull
    public final OfflineTripItem copy(@NotNull String tripItemId, int refreshInterval, List<String> essentialInfoIds) {
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        return new OfflineTripItem(tripItemId, refreshInterval, essentialInfoIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OfflineTripItem)) {
            return false;
        }
        OfflineTripItem offlineTripItem = (OfflineTripItem) other;
        return Intrinsics.m123810e(this.tripItemId, offlineTripItem.tripItemId) && this.refreshInterval == offlineTripItem.refreshInterval && Intrinsics.m123810e(this.essentialInfoIds, offlineTripItem.essentialInfoIds);
    }

    public final List<String> getEssentialInfoIds() {
        return this.essentialInfoIds;
    }

    public final int getRefreshInterval() {
        return this.refreshInterval;
    }

    @NotNull
    public final String getTripItemId() {
        return this.tripItemId;
    }

    public int hashCode() {
        int iHashCode = ((this.tripItemId.hashCode() * 31) + Integer.hashCode(this.refreshInterval)) * 31;
        List<String> list = this.essentialInfoIds;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "OfflineTripItem(tripItemId=" + this.tripItemId + ", refreshInterval=" + this.refreshInterval + ", essentialInfoIds=" + this.essentialInfoIds + ")";
    }
}
