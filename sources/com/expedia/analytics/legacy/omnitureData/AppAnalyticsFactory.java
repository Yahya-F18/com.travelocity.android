package com.expedia.analytics.legacy.omnitureData;

import com.expedia.analytics.legacy.AppAnalytics;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: AppAnalyticsFactory.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/analytics/legacy/omnitureData/AppAnalyticsFactory;", "", "build", "Lcom/expedia/analytics/legacy/AppAnalytics;", "setMatchValueToCescCookieAppOpenManually", "", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface AppAnalyticsFactory {
    @NotNull
    AppAnalytics build();

    void setMatchValueToCescCookieAppOpenManually();
}
