package com.expedia.bookings.utils;

import com.expedia.cars.utils.Navigation;
import java.util.HashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeepLinkAnalytics.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u00020\u00032\"\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`\u0007H&¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/utils/DeepLinkAnalytics;", "", "setDeepLinkTrackingParams", "", Navigation.CAR_SEARCH_PARAMS, "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface DeepLinkAnalytics {
    void setDeepLinkTrackingParams(@NotNull HashMap<String, String> params);
}
