package com.expedia.performance.rum.listener;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: RumPerformanceEventListener.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\n"}, m122960d2 = {"Lcom/expedia/performance/rum/listener/RumPerformanceEventListener;", "", "metricName", "", "getMetricName", "()Ljava/lang/String;", "onEvent", "", "context", "Lcom/expedia/performance/rum/listener/RumPerformanceEventContext;", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface RumPerformanceEventListener {

    /* compiled from: RumPerformanceEventListener.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        @NotNull
        public static String getMetricName(@NotNull RumPerformanceEventListener rumPerformanceEventListener) {
            return "";
        }
    }

    @NotNull
    String getMetricName();

    void onEvent(@NotNull RumPerformanceEventContext context);
}
