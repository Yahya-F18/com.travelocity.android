package com.expedia.analytics.legacy.data;

import com.expedia.bookings.androidcommon.utils.PageUsableData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AbstractSearchTrackingData.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/analytics/legacy/data/AbstractSearchTrackingData;", "", "<init>", "()V", "performanceData", "Lcom/expedia/analytics/legacy/data/AbstractSearchTrackingData$PerformanceData;", "getPerformanceData", "()Lcom/expedia/analytics/legacy/data/AbstractSearchTrackingData$PerformanceData;", "setPerformanceData", "(Lcom/expedia/analytics/legacy/data/AbstractSearchTrackingData$PerformanceData;)V", "PerformanceData", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public class AbstractSearchTrackingData {

    @NotNull
    private PerformanceData performanceData = new PerformanceData();

    /* compiled from: AbstractSearchTrackingData.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0007J\u000e\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0007J\u000e\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0007J\u000e\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0007J\u000e\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0007J\n\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\r\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\u0011\u0010\t\"\u0004\b\u0012\u0010\u000bR\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\u0014\u0010\t\"\u0004\b\u0015\u0010\u000b¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/analytics/legacy/data/AbstractSearchTrackingData$PerformanceData;", "", "<init>", "()V", "pageUsableData", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "requestStartTime", "", "getRequestStartTime", "()Ljava/lang/Long;", "setRequestStartTime", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "responseReceivedTime", "getResponseReceivedTime", "setResponseReceivedTime", "resultsProcessedTime", "getResultsProcessedTime", "setResultsProcessedTime", "resultsUserActiveTime", "getResultsUserActiveTime", "setResultsUserActiveTime", "markSearchClicked", "", "time", "markSearchApiCallMade", "markApiResponseReceived", "markResultsProcessed", "markResultsUsable", "getPageLoadTime", "", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static class PerformanceData {

        @NotNull
        private final PageUsableData pageUsableData = new PageUsableData();
        private Long requestStartTime;
        private Long responseReceivedTime;
        private Long resultsProcessedTime;
        private Long resultsUserActiveTime;

        public String getPageLoadTime() {
            return this.pageUsableData.getLoadTimeInSeconds();
        }

        public final Long getRequestStartTime() {
            return this.requestStartTime;
        }

        public final Long getResponseReceivedTime() {
            return this.responseReceivedTime;
        }

        public final Long getResultsProcessedTime() {
            return this.resultsProcessedTime;
        }

        public final Long getResultsUserActiveTime() {
            return this.resultsUserActiveTime;
        }

        public final void markApiResponseReceived(long time) {
            this.responseReceivedTime = Long.valueOf(time);
        }

        public final void markResultsProcessed(long time) {
            this.resultsProcessedTime = Long.valueOf(time);
        }

        public final void markResultsUsable(long time) {
            this.pageUsableData.markAllViewsLoaded(time);
            this.resultsUserActiveTime = Long.valueOf(time);
        }

        public final void markSearchApiCallMade(long time) {
            this.requestStartTime = Long.valueOf(time);
        }

        public final void markSearchClicked(long time) {
            this.pageUsableData.markPageLoadStarted(time);
        }

        public final void setRequestStartTime(Long l14) {
            this.requestStartTime = l14;
        }

        public final void setResponseReceivedTime(Long l14) {
            this.responseReceivedTime = l14;
        }

        public final void setResultsProcessedTime(Long l14) {
            this.resultsProcessedTime = l14;
        }

        public final void setResultsUserActiveTime(Long l14) {
            this.resultsUserActiveTime = l14;
        }
    }

    @NotNull
    public final PerformanceData getPerformanceData() {
        return this.performanceData;
    }

    public final void setPerformanceData(@NotNull PerformanceData performanceData) {
        Intrinsics.checkNotNullParameter(performanceData, "<set-?>");
        this.performanceData = performanceData;
    }
}
