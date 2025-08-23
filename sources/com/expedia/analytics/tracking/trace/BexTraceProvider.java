package com.expedia.analytics.tracking.trace;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: BexTraceProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&¨\u0006\b"}, m122960d2 = {"Lcom/expedia/analytics/tracking/trace/BexTraceProvider;", "", "newTrace", "Lcom/expedia/analytics/tracking/trace/BexTrace;", "metricName", "", "traceName", "newTraceIfNotExists", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface BexTraceProvider {
    @NotNull
    BexTrace newTrace(@NotNull String metricName, @NotNull String traceName);

    BexTrace newTraceIfNotExists(@NotNull String metricName, @NotNull String traceName);
}
