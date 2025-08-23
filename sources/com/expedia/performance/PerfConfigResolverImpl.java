package com.expedia.performance;

import com.expedia.bookings.androidcommon.process.ProcessImportance;
import com.expedia.bookings.androidcommon.process.ProcessImportanceProvider;
import com.expedia.bookings.platformfeatures.startup.AppStartupConstants;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41081x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;

/* compiled from: PerfConfigResolver.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\fH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/performance/PerfConfigResolverImpl;", "Lcom/expedia/performance/PerfConfigResolver;", "rand", "Lkotlin/random/Random;", "processImportanceProvider", "Lcom/expedia/bookings/androidcommon/process/ProcessImportanceProvider;", "<init>", "(Lkotlin/random/Random;Lcom/expedia/bookings/androidcommon/process/ProcessImportanceProvider;)V", "belowTraceThreshold", "", "processCreationTraces", "", "", "shouldDispatchTrace", "traceName", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PerfConfigResolverImpl implements PerfConfigResolver {
    private final boolean belowTraceThreshold;

    @NotNull
    private final Set<String> processCreationTraces;

    @NotNull
    private final ProcessImportanceProvider processImportanceProvider;

    public PerfConfigResolverImpl(@NotNull Random rand, @NotNull ProcessImportanceProvider processImportanceProvider) {
        Intrinsics.checkNotNullParameter(rand, "rand");
        Intrinsics.checkNotNullParameter(processImportanceProvider, "processImportanceProvider");
        this.processImportanceProvider = processImportanceProvider;
        this.belowTraceThreshold = rand.mo123906c() < 0.05f;
        this.processCreationTraces = C41081x.m123634j(AppStartupConstants.TRACE_TNL_CACHE_INIT, AppStartupConstants.TRACE_TNL_NETWORK_INIT, AppStartupConstants.TRACE_SATELLITE_FEATURE_FETCH);
    }

    @Override // com.expedia.performance.PerfConfigResolver
    public boolean shouldDispatchTrace(@NotNull String traceName) {
        Intrinsics.checkNotNullParameter(traceName, "traceName");
        return !this.processCreationTraces.contains(traceName) || this.processImportanceProvider.getImportance() == ProcessImportance.FOREGROUND || this.belowTraceThreshold;
    }
}
