package com.expedia.analytics.appsflyer;

import java.util.HashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: AppsFlyerEventTracking.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u00020\u00032\"\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001`\u0007H&J,\u0010\b\u001a\u00020\u00032\"\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001`\u0007H&¨\u0006\t"}, m122960d2 = {"Lcom/expedia/analytics/appsflyer/AppsFlyerEventTracking;", "", "trackSuccessfulPurchaseEvent", "", "eventValues", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "trackHotelInfositeEntryEvent", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface AppsFlyerEventTracking {
    void trackHotelInfositeEntryEvent(@NotNull HashMap<String, Object> eventValues);

    void trackSuccessfulPurchaseEvent(@NotNull HashMap<String, Object> eventValues);
}
