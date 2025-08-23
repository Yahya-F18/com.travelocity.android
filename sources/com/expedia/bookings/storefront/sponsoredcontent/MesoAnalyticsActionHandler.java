package com.expedia.bookings.storefront.sponsoredcontent;

import com.expedia.bookings.androidcommon.action.MesoAnalyticsAction;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: MesoAnalyticsActionHandler.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/storefront/sponsoredcontent/MesoAnalyticsActionHandler;", "", "fireAnalytics", "", "action", "Lcom/expedia/bookings/androidcommon/action/MesoAnalyticsAction;", "fireAnalytic", "url", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface MesoAnalyticsActionHandler {
    void fireAnalytic(@NotNull String url);

    void fireAnalytics(@NotNull MesoAnalyticsAction action);
}
