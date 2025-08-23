package com.expedia.bookings.analytics;

import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics;
import com.expedia.bookings.data.sdui.SDUIImpressionEventTracking;
import com.expedia.bookings.data.sdui.SDUIPageLoadTracking;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnalyticsLogger.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J-\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0002\u0010\rJ\u001c\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0005H&J\u001c\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00122\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/analytics/AnalyticsLogger;", "", "logEvent", "", "analytics", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "pageData", "Lcom/expedia/bookings/analytics/PageData;", "logPageLoad", "pageLoad", "Lcom/expedia/bookings/data/sdui/SDUIPageLoadTracking;", "pageUsableTime", "", "(Lcom/expedia/bookings/data/sdui/SDUIPageLoadTracking;Ljava/lang/Long;Lcom/expedia/bookings/analytics/PageData;)V", "logImpression", "impression", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "logImpressionEvent", "Lcom/expedia/bookings/data/sdui/SDUIImpressionEventTracking;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface AnalyticsLogger {

    /* compiled from: AnalyticsLogger.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void logEvent$default(AnalyticsLogger analyticsLogger, SDUIAnalytics sDUIAnalytics, PageData pageData, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logEvent");
            }
            if ((i14 & 2) != 0) {
                pageData = null;
            }
            analyticsLogger.logEvent(sDUIAnalytics, pageData);
        }

        public static /* synthetic */ void logImpression$default(AnalyticsLogger analyticsLogger, SDUIImpressionAnalytics sDUIImpressionAnalytics, PageData pageData, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logImpression");
            }
            if ((i14 & 2) != 0) {
                pageData = null;
            }
            analyticsLogger.logImpression(sDUIImpressionAnalytics, pageData);
        }

        public static /* synthetic */ void logImpressionEvent$default(AnalyticsLogger analyticsLogger, SDUIImpressionEventTracking sDUIImpressionEventTracking, PageData pageData, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logImpressionEvent");
            }
            if ((i14 & 2) != 0) {
                pageData = null;
            }
            analyticsLogger.logImpressionEvent(sDUIImpressionEventTracking, pageData);
        }

        public static /* synthetic */ void logPageLoad$default(AnalyticsLogger analyticsLogger, SDUIPageLoadTracking sDUIPageLoadTracking, Long l14, PageData pageData, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logPageLoad");
            }
            if ((i14 & 2) != 0) {
                l14 = null;
            }
            if ((i14 & 4) != 0) {
                pageData = null;
            }
            analyticsLogger.logPageLoad(sDUIPageLoadTracking, l14, pageData);
        }
    }

    void logEvent(@NotNull SDUIAnalytics analytics, PageData pageData);

    void logImpression(@NotNull SDUIAnalytics impression);

    void logImpression(@NotNull SDUIImpressionAnalytics impression, PageData pageData);

    void logImpressionEvent(@NotNull SDUIImpressionEventTracking impression, PageData pageData);

    void logPageLoad(@NotNull SDUIPageLoadTracking pageLoad, Long pageUsableTime, PageData pageData);
}
