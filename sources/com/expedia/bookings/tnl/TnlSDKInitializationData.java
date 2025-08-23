package com.expedia.bookings.tnl;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TnlSDKInitializationStateHolder.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\n\u001a\u00020\u000bJ\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/tnl/TnlSDKInitializationData;", "", "cacheStatus", "Lcom/expedia/bookings/tnl/InitializedState;", "networkStatus", "<init>", "(Lcom/expedia/bookings/tnl/InitializedState;Lcom/expedia/bookings/tnl/InitializedState;)V", "getCacheStatus", "()Lcom/expedia/bookings/tnl/InitializedState;", "getNetworkStatus", "isReady", "", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class TnlSDKInitializationData {
    public static final int $stable = 0;

    @NotNull
    private final InitializedState cacheStatus;

    @NotNull
    private final InitializedState networkStatus;

    public TnlSDKInitializationData(@NotNull InitializedState cacheStatus, @NotNull InitializedState networkStatus) {
        Intrinsics.checkNotNullParameter(cacheStatus, "cacheStatus");
        Intrinsics.checkNotNullParameter(networkStatus, "networkStatus");
        this.cacheStatus = cacheStatus;
        this.networkStatus = networkStatus;
    }

    public static /* synthetic */ TnlSDKInitializationData copy$default(TnlSDKInitializationData tnlSDKInitializationData, InitializedState initializedState, InitializedState initializedState2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            initializedState = tnlSDKInitializationData.cacheStatus;
        }
        if ((i14 & 2) != 0) {
            initializedState2 = tnlSDKInitializationData.networkStatus;
        }
        return tnlSDKInitializationData.copy(initializedState, initializedState2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final InitializedState getCacheStatus() {
        return this.cacheStatus;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final InitializedState getNetworkStatus() {
        return this.networkStatus;
    }

    @NotNull
    public final TnlSDKInitializationData copy(@NotNull InitializedState cacheStatus, @NotNull InitializedState networkStatus) {
        Intrinsics.checkNotNullParameter(cacheStatus, "cacheStatus");
        Intrinsics.checkNotNullParameter(networkStatus, "networkStatus");
        return new TnlSDKInitializationData(cacheStatus, networkStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TnlSDKInitializationData)) {
            return false;
        }
        TnlSDKInitializationData tnlSDKInitializationData = (TnlSDKInitializationData) other;
        return this.cacheStatus == tnlSDKInitializationData.cacheStatus && this.networkStatus == tnlSDKInitializationData.networkStatus;
    }

    @NotNull
    public final InitializedState getCacheStatus() {
        return this.cacheStatus;
    }

    @NotNull
    public final InitializedState getNetworkStatus() {
        return this.networkStatus;
    }

    public int hashCode() {
        return (this.cacheStatus.hashCode() * 31) + this.networkStatus.hashCode();
    }

    public final boolean isReady() {
        InitializedState initializedState = this.networkStatus;
        return initializedState == InitializedState.NETWORK_DATA_RECEIVED || initializedState == InitializedState.NETWORK_DATA_FETCH_FAILED;
    }

    @NotNull
    public String toString() {
        return "TnlSDKInitializationData(cacheStatus=" + this.cacheStatus + ", networkStatus=" + this.networkStatus + ")";
    }
}
