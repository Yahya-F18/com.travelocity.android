package com.expedia.offline;

import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsOfflineFetchAction.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/offline/TripsOfflineFetchAction;", "", "action", "Lcom/expedia/offline/TripsOfflineActionType;", "data", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "<init>", "(Lcom/expedia/offline/TripsOfflineActionType;Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;)V", "getAction", "()Lcom/expedia/offline/TripsOfflineActionType;", "getData", "()Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class TripsOfflineFetchAction {
    public static final int $stable = TripsViewArgs.$stable;

    @NotNull
    private final TripsOfflineActionType action;

    @NotNull
    private final TripsViewArgs data;

    public TripsOfflineFetchAction(@NotNull TripsOfflineActionType action, @NotNull TripsViewArgs data) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(data, "data");
        this.action = action;
        this.data = data;
    }

    public static /* synthetic */ TripsOfflineFetchAction copy$default(TripsOfflineFetchAction tripsOfflineFetchAction, TripsOfflineActionType tripsOfflineActionType, TripsViewArgs tripsViewArgs, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            tripsOfflineActionType = tripsOfflineFetchAction.action;
        }
        if ((i14 & 2) != 0) {
            tripsViewArgs = tripsOfflineFetchAction.data;
        }
        return tripsOfflineFetchAction.copy(tripsOfflineActionType, tripsViewArgs);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final TripsOfflineActionType getAction() {
        return this.action;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final TripsViewArgs getData() {
        return this.data;
    }

    @NotNull
    public final TripsOfflineFetchAction copy(@NotNull TripsOfflineActionType action, @NotNull TripsViewArgs data) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(data, "data");
        return new TripsOfflineFetchAction(action, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsOfflineFetchAction)) {
            return false;
        }
        TripsOfflineFetchAction tripsOfflineFetchAction = (TripsOfflineFetchAction) other;
        return this.action == tripsOfflineFetchAction.action && Intrinsics.m123810e(this.data, tripsOfflineFetchAction.data);
    }

    @NotNull
    public final TripsOfflineActionType getAction() {
        return this.action;
    }

    @NotNull
    public final TripsViewArgs getData() {
        return this.data;
    }

    public int hashCode() {
        return (this.action.hashCode() * 31) + this.data.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsOfflineFetchAction(action=" + this.action + ", data=" + this.data + ")";
    }
}
