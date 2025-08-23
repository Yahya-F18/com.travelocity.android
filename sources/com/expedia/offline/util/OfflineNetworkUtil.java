package com.expedia.offline.util;

import com.expedia.bookings.androidcommon.utils.network.NetworkUtil;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OfflineNetworkUtil.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\tJ\u0006\u0010\r\u001a\u00020\tJ%\u0010\u000e\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t¢\u0006\u0002\u0010\u0012J\u0006\u0010\u0013\u001a\u00020\tJ\u0006\u0010\u0014\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/offline/util/OfflineNetworkUtil;", "", "networkUtil", "Lcom/expedia/bookings/androidcommon/utils/network/NetworkUtil;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/network/NetworkUtil;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "isOffline", "", "tnLMVTValue", "Lcom/expedia/bookings/data/tnl/TnLMVTValue;", "report", "isOverviewAndItemDetailsRefreshEnabled", "isOfflineDialogEnabled", "enabledForOfflineView", "isTLFragment", "isTIDFragment", "(Ljava/lang/Boolean;ZZ)Z", "isTripsListOfflineUIEnabled", "isTripDetailsOfflineUIEnabled", "backgroundRefreshTnLs", "", "getBackgroundRefreshTnLs", "()Ljava/util/List;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class OfflineNetworkUtil {
    public static final int $stable = 8;

    @NotNull
    private final List<TnLMVTValue> backgroundRefreshTnLs;

    @NotNull
    private final NetworkUtil networkUtil;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public OfflineNetworkUtil(@NotNull NetworkUtil networkUtil, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(networkUtil, "networkUtil");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.networkUtil = networkUtil;
        this.tnLEvaluator = tnLEvaluator;
        this.backgroundRefreshTnLs = C41063f.m123530q(TnLMVTValue.TRIPS_OFFLINE_APP_M2_TRIP_LIST, TnLMVTValue.TRIPS_OFFLINE_APP_TO_AND_TID, TnLMVTValue.TRIPS_OFFLINE_BACKGROUND_REFRESH, TnLMVTValue.TRIPS_OFFLINE_APP_VRBO);
    }

    public static /* synthetic */ boolean isOffline$default(OfflineNetworkUtil offlineNetworkUtil, TnLMVTValue tnLMVTValue, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = true;
        }
        return offlineNetworkUtil.isOffline(tnLMVTValue, z14);
    }

    @NotNull
    public final List<TnLMVTValue> getBackgroundRefreshTnLs() {
        return this.backgroundRefreshTnLs;
    }

    public final boolean isOffline(@NotNull TnLMVTValue tnLMVTValue, boolean report) {
        Intrinsics.checkNotNullParameter(tnLMVTValue, "tnLMVTValue");
        return !this.networkUtil.isOnline() && this.tnLEvaluator.isVariant(tnLMVTValue, report);
    }

    public final boolean isOfflineDialogEnabled(Boolean enabledForOfflineView, boolean isTLFragment, boolean isTIDFragment) {
        if (Intrinsics.m123810e(enabledForOfflineView, Boolean.TRUE)) {
            return false;
        }
        if (isTLFragment && isOffline$default(this, TnLMVTValue.TRIPS_OFFLINE_APP_M2_TRIP_LIST, false, 2, null)) {
            return true;
        }
        if (isTIDFragment && isOffline$default(this, TnLMVTValue.TRIPS_OFFLINE_APP_TO_AND_TID, false, 2, null)) {
            return true;
        }
        return (isTIDFragment || isTLFragment) && isOffline$default(this, TnLMVTValue.TRIPS_OFFLINE_APP_VRBO, false, 2, null);
    }

    public final boolean isOverviewAndItemDetailsRefreshEnabled() {
        return this.tnLEvaluator.isVariantOne(TnLMVTValue.TRIPS_OFFLINE_APP_TO_AND_TID, true) || this.tnLEvaluator.isVariantOne(TnLMVTValue.TRIPS_OFFLINE_BACKGROUND_REFRESH, true) || this.tnLEvaluator.isVariantOne(TnLMVTValue.TRIPS_OFFLINE_APP_VRBO, true);
    }

    public final boolean isTripDetailsOfflineUIEnabled() {
        return isOffline(TnLMVTValue.TRIPS_OFFLINE_APP_TO_AND_TID, true) || isOffline(TnLMVTValue.TRIPS_OFFLINE_APP_VRBO, true);
    }

    public final boolean isTripsListOfflineUIEnabled() {
        return isOffline(TnLMVTValue.TRIPS_OFFLINE_APP_M2_TRIP_LIST, true) || isOffline(TnLMVTValue.TRIPS_OFFLINE_APP_VRBO, true);
    }
}
