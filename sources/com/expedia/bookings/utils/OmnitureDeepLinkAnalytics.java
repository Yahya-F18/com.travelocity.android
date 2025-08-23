package com.expedia.bookings.utils;

import com.expedia.analytics.tracking.OmnitureTracking;
import com.expedia.cars.utils.Navigation;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OmnitureDeepLinkAnalytics.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0004\u001a\u00020\u00052\"\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b`\tH\u0016¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/utils/OmnitureDeepLinkAnalytics;", "Lcom/expedia/bookings/utils/DeepLinkAnalytics;", "<init>", "()V", "setDeepLinkTrackingParams", "", Navigation.CAR_SEARCH_PARAMS, "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class OmnitureDeepLinkAnalytics implements DeepLinkAnalytics {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.utils.DeepLinkAnalytics
    public void setDeepLinkTrackingParams(@NotNull HashMap<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        OmnitureTracking.storeDeepLinkParams(params);
    }
}
