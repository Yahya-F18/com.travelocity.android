package com.expedia.performance.trace.dagger;

import com.expedia.analytics.tracking.trace.BexTraceProvider;
import com.expedia.performance.PerfConfigResolver;
import com.expedia.performance.PerfConfigResolverImpl;
import com.expedia.performance.trace.BexTraceMetadata;
import com.expedia.performance.trace.BexTraceMetadataImpl;
import com.expedia.performance.trace.BexTraceProviderImpl;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: BexTraceProviderModule.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\bH'J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u000bH'¨\u0006\f"}, m122960d2 = {"Lcom/expedia/performance/trace/dagger/BexTraceProviderModule;", "", "bindsBexTraceProvider", "Lcom/expedia/analytics/tracking/trace/BexTraceProvider;", "impl", "Lcom/expedia/performance/trace/BexTraceProviderImpl;", "bindBexTraceMetadata", "Lcom/expedia/performance/trace/BexTraceMetadata;", "Lcom/expedia/performance/trace/BexTraceMetadataImpl;", "bindPerfConfigResolver", "Lcom/expedia/performance/PerfConfigResolver;", "Lcom/expedia/performance/PerfConfigResolverImpl;", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface BexTraceProviderModule {
    @NotNull
    BexTraceMetadata bindBexTraceMetadata(@NotNull BexTraceMetadataImpl impl);

    @NotNull
    PerfConfigResolver bindPerfConfigResolver(@NotNull PerfConfigResolverImpl impl);

    @NotNull
    BexTraceProvider bindsBexTraceProvider(@NotNull BexTraceProviderImpl impl);
}
