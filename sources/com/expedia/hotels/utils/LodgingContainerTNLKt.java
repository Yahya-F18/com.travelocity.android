package com.expedia.hotels.utils;

import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingContainerTNL.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0001\u001a\u000e\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\b"}, m122960d2 = {"shouldLaunchPDPContainer", "", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "isAnAffiliate", "shouldLaunchSRPContainer", "shouldLaunchLegacyLodgingPriceAlerts", "isPriceAlertsTnLEnabled", "hotels_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LodgingContainerTNLKt {
    public static final boolean isPriceAlertsTnLEnabled(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        return tnLEvaluator.isVariant(TnLMVTValue.HCOM_LODGING_PRICING_ALERTS, true) || tnLEvaluator.isVariant(TnLMVTValue.BEX_LODGING_PRICE_ALERTS_FG, true);
    }

    public static final boolean shouldLaunchLegacyLodgingPriceAlerts(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        return isPriceAlertsTnLEnabled(tnLEvaluator) && !shouldLaunchPDPContainer$default(tnLEvaluator, false, 2, null);
    }

    public static final boolean shouldLaunchPDPContainer(@NotNull TnLEvaluator tnLEvaluator, boolean z14) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        return !z14 && tnLEvaluator.isVariant(TnLMVTValue.LODGING_PDP_CONTAINER_FEATURE_GATE, true) && tnLEvaluator.isVariant(TnLMVTValue.LODGING_PDP_CONTAINER_TNL, true);
    }

    public static /* synthetic */ boolean shouldLaunchPDPContainer$default(TnLEvaluator tnLEvaluator, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        return shouldLaunchPDPContainer(tnLEvaluator, z14);
    }

    public static final boolean shouldLaunchSRPContainer(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        return tnLEvaluator.isVariant(TnLMVTValue.LODGING_SRP_CONTAINER_FEATURE_GATE, true) && tnLEvaluator.isVariant(TnLMVTValue.LODGING_SRP_CONTAINER_TNL, true);
    }
}
