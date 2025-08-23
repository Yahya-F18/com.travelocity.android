package com.expedia.profile.analytics;

import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIImpressionEventTracking;
import kotlin.Metadata;

/* compiled from: ProfileAnalyticsLogger.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0007H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\t"}, m122960d2 = {"Lcom/expedia/profile/analytics/ProfileAnalyticsLogger;", "", "logEvent", "", "analytics", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "logImpression", "Lcom/expedia/bookings/data/sdui/SDUIImpressionEventTracking;", "logClientError", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface ProfileAnalyticsLogger {
    void logClientError();

    void logEvent(SDUIAnalytics analytics);

    void logImpression(SDUIImpressionEventTracking analytics);
}
