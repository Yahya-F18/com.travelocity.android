package com.expedia.analytics.legacy.analyticsDebug;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnalyticsDebuggerNoOp.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016J\b\u0010\u0007\u001a\u00020\bH\u0016J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016J2\u0010\n\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u001e\u0010\r\u001a\u001a\u0012\u0004\u0012\u00020\f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f0\u000eH\u0016¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/analytics/legacy/analyticsDebug/AnalyticsDebuggerNoOp;", "Lcom/expedia/analytics/legacy/analyticsDebug/AnalyticsDebugger;", "<init>", "()V", "getFilteredList", "", "Lcom/expedia/analytics/legacy/analyticsDebug/DebuggingAnalyticsObject;", "clearList", "", "getList", "trackState", "appState", "", "cData", "", "Lkotlin/Pair;", "", "", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AnalyticsDebuggerNoOp implements AnalyticsDebugger {
    @Override // com.expedia.analytics.legacy.analyticsDebug.AnalyticsDebugger
    @NotNull
    public List<DebuggingAnalyticsObject> getFilteredList() {
        return C41063f.m123527n();
    }

    @Override // com.expedia.analytics.legacy.analyticsDebug.AnalyticsDebugger
    @NotNull
    public List<DebuggingAnalyticsObject> getList() {
        return C41063f.m123527n();
    }

    @Override // com.expedia.analytics.legacy.analyticsDebug.AnalyticsDebugger
    public void trackState(String appState, @NotNull Map<String, ? extends Pair<Integer, ? extends Object>> cData) {
        Intrinsics.checkNotNullParameter(cData, "cData");
    }

    @Override // com.expedia.analytics.legacy.analyticsDebug.AnalyticsDebugger
    public void clearList() {
    }
}
