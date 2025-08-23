package com.expedia.offline.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsForOfflineView.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/offline/models/TripsForOfflineView;", "", "success", "Lcom/expedia/offline/models/TripsForOfflineViewData;", "failure", "Lcom/expedia/offline/models/TripsForOfflineViewError;", "<init>", "(Lcom/expedia/offline/models/TripsForOfflineViewData;Lcom/expedia/offline/models/TripsForOfflineViewError;)V", "getSuccess", "()Lcom/expedia/offline/models/TripsForOfflineViewData;", "getFailure", "()Lcom/expedia/offline/models/TripsForOfflineViewError;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class TripsForOfflineView {
    public static final int $stable = 8;
    private final TripsForOfflineViewError failure;
    private final TripsForOfflineViewData success;

    public TripsForOfflineView(TripsForOfflineViewData tripsForOfflineViewData, TripsForOfflineViewError tripsForOfflineViewError) {
        this.success = tripsForOfflineViewData;
        this.failure = tripsForOfflineViewError;
    }

    public static /* synthetic */ TripsForOfflineView copy$default(TripsForOfflineView tripsForOfflineView, TripsForOfflineViewData tripsForOfflineViewData, TripsForOfflineViewError tripsForOfflineViewError, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            tripsForOfflineViewData = tripsForOfflineView.success;
        }
        if ((i14 & 2) != 0) {
            tripsForOfflineViewError = tripsForOfflineView.failure;
        }
        return tripsForOfflineView.copy(tripsForOfflineViewData, tripsForOfflineViewError);
    }

    /* renamed from: component1, reason: from getter */
    public final TripsForOfflineViewData getSuccess() {
        return this.success;
    }

    /* renamed from: component2, reason: from getter */
    public final TripsForOfflineViewError getFailure() {
        return this.failure;
    }

    @NotNull
    public final TripsForOfflineView copy(TripsForOfflineViewData success, TripsForOfflineViewError failure) {
        return new TripsForOfflineView(success, failure);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsForOfflineView)) {
            return false;
        }
        TripsForOfflineView tripsForOfflineView = (TripsForOfflineView) other;
        return Intrinsics.m123810e(this.success, tripsForOfflineView.success) && Intrinsics.m123810e(this.failure, tripsForOfflineView.failure);
    }

    public final TripsForOfflineViewError getFailure() {
        return this.failure;
    }

    public final TripsForOfflineViewData getSuccess() {
        return this.success;
    }

    public int hashCode() {
        TripsForOfflineViewData tripsForOfflineViewData = this.success;
        int iHashCode = (tripsForOfflineViewData == null ? 0 : tripsForOfflineViewData.hashCode()) * 31;
        TripsForOfflineViewError tripsForOfflineViewError = this.failure;
        return iHashCode + (tripsForOfflineViewError != null ? tripsForOfflineViewError.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsForOfflineView(success=" + this.success + ", failure=" + this.failure + ")";
    }
}
