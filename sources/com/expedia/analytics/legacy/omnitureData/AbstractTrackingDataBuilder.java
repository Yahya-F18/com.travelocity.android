package com.expedia.analytics.legacy.omnitureData;

import com.expedia.analytics.legacy.data.AbstractSearchTrackingData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: AbstractTrackingDataBuilder.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0007\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0019\u001a\u00020\u001aJ\u0006\u0010\u001b\u001a\u00020\u001aJ\u0006\u0010\u001c\u001a\u00020\u001aJ\u0006\u0010\u001d\u001a\u00020\u001aJ\u0006\u0010\u001e\u001a\u00020\u001aJ\u0006\u0010\u001f\u001a\u00020\fJ\b\u0010 \u001a\u00020\u0002H&R\u0018\u0010\u0006\u001a\u00028\u0000X¤\u000e¢\u0006\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\r\u0010\u0005\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0012\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0013\u0010\u0005\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\u001a\u0010\u0016\u001a\u00020\fX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u000f\"\u0004\b\u0018\u0010\u0011¨\u0006!"}, m122960d2 = {"Lcom/expedia/analytics/legacy/omnitureData/AbstractTrackingDataBuilder;", "T", "Lcom/expedia/analytics/legacy/data/AbstractSearchTrackingData;", "", "<init>", "()V", "trackingData", "getTrackingData", "()Lcom/expedia/analytics/legacy/data/AbstractSearchTrackingData;", "setTrackingData", "(Lcom/expedia/analytics/legacy/data/AbstractSearchTrackingData;)V", "paramsPopulated", "", "getParamsPopulated$annotations", "getParamsPopulated", "()Z", "setParamsPopulated", "(Z)V", "responsePopulated", "getResponsePopulated$annotations", "getResponsePopulated", "setResponsePopulated", "responseTimePopulated", "getResponseTimePopulated", "setResponseTimePopulated", "markSearchClicked", "", "markSearchApiCallMade", "markApiResponseReceived", "markResultsProcessed", "markResultsUsable", "isWorkComplete", "build", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class AbstractTrackingDataBuilder<T extends AbstractSearchTrackingData> {
    private boolean paramsPopulated;
    private boolean responsePopulated;
    private boolean responseTimePopulated;

    @NotNull
    public abstract AbstractSearchTrackingData build();

    public final boolean getParamsPopulated() {
        return this.paramsPopulated;
    }

    public final boolean getResponsePopulated() {
        return this.responsePopulated;
    }

    public final boolean getResponseTimePopulated() {
        return this.responseTimePopulated;
    }

    @NotNull
    public abstract T getTrackingData();

    public final boolean isWorkComplete() {
        return this.paramsPopulated && this.responsePopulated && this.responseTimePopulated;
    }

    public final void markApiResponseReceived() {
        getTrackingData().getPerformanceData().markApiResponseReceived(System.currentTimeMillis());
    }

    public final void markResultsProcessed() {
        getTrackingData().getPerformanceData().markResultsProcessed(System.currentTimeMillis());
    }

    public final void markResultsUsable() {
        getTrackingData().getPerformanceData().markResultsUsable(System.currentTimeMillis());
        this.responseTimePopulated = true;
    }

    public final void markSearchApiCallMade() {
        getTrackingData().getPerformanceData().markSearchApiCallMade(System.currentTimeMillis());
    }

    public final void markSearchClicked() {
        getTrackingData().getPerformanceData().markSearchClicked(System.currentTimeMillis());
    }

    public final void setParamsPopulated(boolean z14) {
        this.paramsPopulated = z14;
    }

    public final void setResponsePopulated(boolean z14) {
        this.responsePopulated = z14;
    }

    public final void setResponseTimePopulated(boolean z14) {
        this.responseTimePopulated = z14;
    }

    public abstract void setTrackingData(@NotNull T t14);

    public static /* synthetic */ void getParamsPopulated$annotations() {
    }

    public static /* synthetic */ void getResponsePopulated$annotations() {
    }
}
