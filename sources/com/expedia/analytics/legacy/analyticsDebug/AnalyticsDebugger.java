package com.expedia.analytics.legacy.analyticsDebug;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnalyticsDebugger.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J2\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u001e\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\b0\u0007H&J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH&J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH&J\b\u0010\u000e\u001a\u00020\u0003H&¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/analytics/legacy/analyticsDebug/AnalyticsDebugger;", "", "trackState", "", "appState", "", "cData", "", "Lkotlin/Pair;", "", "getList", "", "Lcom/expedia/analytics/legacy/analyticsDebug/DebuggingAnalyticsObject;", "getFilteredList", "clearList", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface AnalyticsDebugger {
    void clearList();

    @NotNull
    List<DebuggingAnalyticsObject> getFilteredList();

    @NotNull
    List<DebuggingAnalyticsObject> getList();

    void trackState(String appState, @NotNull Map<String, ? extends Pair<Integer, ? extends Object>> cData);
}
