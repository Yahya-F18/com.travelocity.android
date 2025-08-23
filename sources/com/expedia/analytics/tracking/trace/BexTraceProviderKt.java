package com.expedia.analytics.tracking.trace;

import com.expedia.cars.utils.Extensions;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BexTraceProvider.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aD\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u0002H\u00010\u0007¢\u0006\u0002\b\tH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\n\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000b"}, m122960d2 = {Extensions.KEY_TRACE, "T", "Lcom/expedia/analytics/tracking/trace/BexTraceProvider;", "metricName", "", "traceName", "block", "Lkotlin/Function1;", "Lcom/expedia/analytics/tracking/trace/BexTrace;", "Lkotlin/ExtensionFunctionType;", "(Lcom/expedia/analytics/tracking/trace/BexTraceProvider;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "analytics_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class BexTraceProviderKt {
    public static final <T> T trace(@NotNull BexTraceProvider bexTraceProvider, @NotNull String metricName, @NotNull String traceName, @NotNull Function1<? super BexTrace, ? extends T> block) {
        Intrinsics.checkNotNullParameter(bexTraceProvider, "<this>");
        Intrinsics.checkNotNullParameter(metricName, "metricName");
        Intrinsics.checkNotNullParameter(traceName, "traceName");
        Intrinsics.checkNotNullParameter(block, "block");
        BexTrace bexTraceNewTrace = bexTraceProvider.newTrace(metricName, traceName);
        bexTraceNewTrace.start();
        try {
            return block.invoke(bexTraceNewTrace);
        } finally {
            InlineMarker.m123804b(1);
            bexTraceNewTrace.stop();
            InlineMarker.m123803a(1);
        }
    }
}
