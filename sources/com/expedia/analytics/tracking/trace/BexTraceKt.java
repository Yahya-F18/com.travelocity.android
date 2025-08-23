package com.expedia.analytics.tracking.trace;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BexTrace.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u0012\u0010\u0005\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0006"}, m122960d2 = {"stopWithError", "", "Lcom/expedia/analytics/tracking/trace/BexTrace;", GrowthMobileProviderImpl.MESSAGE, "", "addError", "analytics_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class BexTraceKt {
    public static final void addError(@NotNull BexTrace bexTrace, @NotNull String message) {
        Intrinsics.checkNotNullParameter(bexTrace, "<this>");
        Intrinsics.checkNotNullParameter(message, "message");
        bexTrace.addAttribute("error", message);
    }

    public static final void stopWithError(@NotNull BexTrace bexTrace, @NotNull String message) {
        Intrinsics.checkNotNullParameter(bexTrace, "<this>");
        Intrinsics.checkNotNullParameter(message, "message");
        bexTrace.addAttribute("error", message);
        bexTrace.stop();
    }
}
