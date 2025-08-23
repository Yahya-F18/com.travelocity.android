package com.expedia.performance.providers;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PerformanceProviderModule.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/performance/providers/PerformanceProviderModule;", "", "provideRumInstanceIdProvider", "Lcom/expedia/performance/providers/RumInstanceIdProvider;", "impl", "Lcom/expedia/performance/providers/DefaultRumInstanceIdProvider;", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface PerformanceProviderModule {
    @NotNull
    RumInstanceIdProvider provideRumInstanceIdProvider(@NotNull DefaultRumInstanceIdProvider impl);
}
