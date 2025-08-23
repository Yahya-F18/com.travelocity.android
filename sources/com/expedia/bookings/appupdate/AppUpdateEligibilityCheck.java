package com.expedia.bookings.appupdate;

import com.expedia.bookings.androidcommon.connectivity.NetworkConnectivity;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.tnl.TnLEvaluator;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AppUpdateEligibilityCheck.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\n\u001a\u00020\u000bJ\b\u0010\f\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/appupdate/AppUpdateEligibilityCheck;", "", "networkConnectivity", "Lcom/expedia/bookings/androidcommon/connectivity/NetworkConnectivity;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "logger", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "<init>", "(Lcom/expedia/bookings/androidcommon/connectivity/NetworkConnectivity;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;)V", "shouldCheckForAppUpdate", "", "isFeatureEnabled", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class AppUpdateEligibilityCheck {
    public static final int $stable = 8;

    @NotNull
    private final SystemEventLogger logger;

    @NotNull
    private final NetworkConnectivity networkConnectivity;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public AppUpdateEligibilityCheck(@NotNull NetworkConnectivity networkConnectivity, @NotNull TnLEvaluator tnLEvaluator, @NotNull SystemEventLogger logger) {
        Intrinsics.checkNotNullParameter(networkConnectivity, "networkConnectivity");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.networkConnectivity = networkConnectivity;
        this.tnLEvaluator = tnLEvaluator;
        this.logger = logger;
    }

    private final boolean isFeatureEnabled() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.FORCE_UPDATE_APP, false, 2, null);
    }

    public final boolean shouldCheckForAppUpdate() {
        boolean z14 = this.networkConnectivity.hasInternetCapability() && isFeatureEnabled();
        SystemEventLogger.DefaultImpls.log$default(this.logger, new AppUpdateEvent(), C41076s.m123584f(TuplesKt.m122991a("isEligibleForUpdate", String.valueOf(z14))), null, 4, null);
        return z14;
    }
}
