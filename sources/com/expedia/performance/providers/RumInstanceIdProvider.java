package com.expedia.performance.providers;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: RumInstanceIdProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/performance/providers/RumInstanceIdProvider;", "", "getRumInstanceId", "", "viewId", "refreshRumInstanceId", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface RumInstanceIdProvider {
    @NotNull
    String getRumInstanceId(@NotNull String viewId);

    @NotNull
    String refreshRumInstanceId(@NotNull String viewId);
}
