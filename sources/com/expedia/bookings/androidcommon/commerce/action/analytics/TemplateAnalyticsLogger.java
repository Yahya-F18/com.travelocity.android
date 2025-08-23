package com.expedia.bookings.androidcommon.commerce.action.analytics;

import com.expedia.bookings.androidcommon.commerce.action.analytics.Analytics;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TemplateAnalyticsLogger.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0003H&J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0004H&J\u0010\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0015H&J\u0010\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0018H&J\u0010\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0015H&J\b\u0010\u001a\u001a\u00020\u0010H\u0016J\b\u0010\u001b\u001a\u00020\u0010H\u0016R \u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0018\u0010\t\u001a\u00020\nX¦\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/commerce/action/analytics/TemplateAnalyticsLogger;", "", "maxItemScrollAnalytics", "", "Lcom/expedia/bookings/androidcommon/commerce/action/analytics/Analytics$Impression;", "getMaxItemScrollAnalytics", "()Ljava/util/Set;", "setMaxItemScrollAnalytics", "(Ljava/util/Set;)V", "maxItemScrollPosition", "", "getMaxItemScrollPosition", "()I", "setMaxItemScrollPosition", "(I)V", "logClick", "", "analytics", "Lcom/expedia/bookings/androidcommon/commerce/action/analytics/Analytics$Click;", "logImpression", "logPageLoad", "Lcom/expedia/bookings/androidcommon/commerce/action/analytics/Analytics$PageLoad;", "logAdTrackingWithUrl", "url", "", "logErrorPageLoad", "logScrollDepth", "resetScrollPosition", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface TemplateAnalyticsLogger {

    /* compiled from: TemplateAnalyticsLogger.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class DefaultImpls {
        public static void logScrollDepth(@NotNull TemplateAnalyticsLogger templateAnalyticsLogger) {
            Set<Analytics.Impression> maxItemScrollAnalytics = templateAnalyticsLogger.getMaxItemScrollAnalytics();
            if (maxItemScrollAnalytics != null) {
                Iterator<T> it = maxItemScrollAnalytics.iterator();
                while (it.hasNext()) {
                    templateAnalyticsLogger.logImpression((Analytics.Impression) it.next());
                }
            }
        }

        public static void resetScrollPosition(@NotNull TemplateAnalyticsLogger templateAnalyticsLogger) {
            templateAnalyticsLogger.setMaxItemScrollPosition(-1);
            templateAnalyticsLogger.setMaxItemScrollAnalytics(null);
        }
    }

    Set<Analytics.Impression> getMaxItemScrollAnalytics();

    int getMaxItemScrollPosition();

    void logAdTrackingWithUrl(@NotNull String url);

    void logClick(@NotNull Set<Analytics.Click> analytics);

    void logErrorPageLoad(@NotNull Analytics.PageLoad analytics);

    void logImpression(@NotNull Analytics.Impression analytics);

    void logPageLoad(@NotNull Analytics.PageLoad analytics);

    void logScrollDepth();

    void resetScrollPosition();

    void setMaxItemScrollAnalytics(Set<Analytics.Impression> set);

    void setMaxItemScrollPosition(int i14);
}
