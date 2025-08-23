package com.expedia.bookings.storefront.action;

import com.expedia.bookings.analytics.AnalyticsLogger;
import com.expedia.bookings.androidcommon.action.ImpressionAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StorefrontImpressionActionHandler.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/storefront/action/StorefrontImpressionActionHandlerImpl;", "Lcom/expedia/bookings/storefront/action/StorefrontImpressionActionHandler;", "logger", "Lcom/expedia/bookings/analytics/AnalyticsLogger;", "<init>", "(Lcom/expedia/bookings/analytics/AnalyticsLogger;)V", "handleImpressionAction", "", "action", "Lcom/expedia/bookings/androidcommon/action/ImpressionAction;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class StorefrontImpressionActionHandlerImpl implements StorefrontImpressionActionHandler {
    public static final int $stable = 8;

    @NotNull
    private final AnalyticsLogger logger;

    public StorefrontImpressionActionHandlerImpl(@NotNull AnalyticsLogger logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.logger = logger;
    }

    @Override // com.expedia.bookings.storefront.action.StorefrontImpressionActionHandler
    public void handleImpressionAction(@NotNull ImpressionAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        AnalyticsLogger.DefaultImpls.logImpressionEvent$default(this.logger, action.getImpressionAnalytics(), null, 2, null);
    }
}
