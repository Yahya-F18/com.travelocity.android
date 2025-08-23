package com.expedia.search.event;

import com.expedia.bookings.analytics.AnalyticsLogger;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUISearchFormAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchFormActionHandler.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/search/event/SearchFormActionHandlerImpl;", "Lcom/expedia/search/event/SearchFormActionHandler;", "analyticsLogger", "Lcom/expedia/bookings/analytics/AnalyticsLogger;", "actionObserver", "Lcom/expedia/search/event/SearchFormActionObserver;", "<init>", "(Lcom/expedia/bookings/analytics/AnalyticsLogger;Lcom/expedia/search/event/SearchFormActionObserver;)V", "handleAction", "", "action", "Lcom/expedia/bookings/data/sdui/SDUISearchFormAction;", "elementId", "", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class SearchFormActionHandlerImpl implements SearchFormActionHandler {
    public static final int $stable = 8;

    @NotNull
    private final SearchFormActionObserver actionObserver;

    @NotNull
    private final AnalyticsLogger analyticsLogger;

    public SearchFormActionHandlerImpl(@NotNull AnalyticsLogger analyticsLogger, @NotNull SearchFormActionObserver actionObserver) {
        Intrinsics.checkNotNullParameter(analyticsLogger, "analyticsLogger");
        Intrinsics.checkNotNullParameter(actionObserver, "actionObserver");
        this.analyticsLogger = analyticsLogger;
        this.actionObserver = actionObserver;
    }

    @Override // com.expedia.search.event.SearchFormActionHandler
    public void handleAction(@NotNull SDUISearchFormAction action, @NotNull String elementId) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(elementId, "elementId");
        SDUIAnalytics analytics = action.getAnalytics();
        if (analytics != null) {
            AnalyticsLogger.DefaultImpls.logEvent$default(this.analyticsLogger, analytics, null, 2, null);
        }
        this.actionObserver.onAction(action, elementId);
    }
}
