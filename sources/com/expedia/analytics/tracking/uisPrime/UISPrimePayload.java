package com.expedia.analytics.tracking.uisPrime;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UISPrimePayload.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/analytics/tracking/uisPrime/UISPrimePayload;", "", "applicationName", "", "traceIdOfTheView", "microMessages", "", "Lcom/expedia/analytics/tracking/uisPrime/AnalyticsMicroMessage;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getApplicationName", "()Ljava/lang/String;", "getTraceIdOfTheView", "getMicroMessages", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class UISPrimePayload {

    @NotNull
    private final String applicationName;

    @NotNull
    private final List<AnalyticsMicroMessage> microMessages;

    @NotNull
    private final String traceIdOfTheView;

    public UISPrimePayload(@NotNull String applicationName, @NotNull String traceIdOfTheView, @NotNull List<AnalyticsMicroMessage> microMessages) {
        Intrinsics.checkNotNullParameter(applicationName, "applicationName");
        Intrinsics.checkNotNullParameter(traceIdOfTheView, "traceIdOfTheView");
        Intrinsics.checkNotNullParameter(microMessages, "microMessages");
        this.applicationName = applicationName;
        this.traceIdOfTheView = traceIdOfTheView;
        this.microMessages = microMessages;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UISPrimePayload copy$default(UISPrimePayload uISPrimePayload, String str, String str2, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = uISPrimePayload.applicationName;
        }
        if ((i14 & 2) != 0) {
            str2 = uISPrimePayload.traceIdOfTheView;
        }
        if ((i14 & 4) != 0) {
            list = uISPrimePayload.microMessages;
        }
        return uISPrimePayload.copy(str, str2, list);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getApplicationName() {
        return this.applicationName;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getTraceIdOfTheView() {
        return this.traceIdOfTheView;
    }

    @NotNull
    public final List<AnalyticsMicroMessage> component3() {
        return this.microMessages;
    }

    @NotNull
    public final UISPrimePayload copy(@NotNull String applicationName, @NotNull String traceIdOfTheView, @NotNull List<AnalyticsMicroMessage> microMessages) {
        Intrinsics.checkNotNullParameter(applicationName, "applicationName");
        Intrinsics.checkNotNullParameter(traceIdOfTheView, "traceIdOfTheView");
        Intrinsics.checkNotNullParameter(microMessages, "microMessages");
        return new UISPrimePayload(applicationName, traceIdOfTheView, microMessages);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UISPrimePayload)) {
            return false;
        }
        UISPrimePayload uISPrimePayload = (UISPrimePayload) other;
        return Intrinsics.m123810e(this.applicationName, uISPrimePayload.applicationName) && Intrinsics.m123810e(this.traceIdOfTheView, uISPrimePayload.traceIdOfTheView) && Intrinsics.m123810e(this.microMessages, uISPrimePayload.microMessages);
    }

    @NotNull
    public final String getApplicationName() {
        return this.applicationName;
    }

    @NotNull
    public final List<AnalyticsMicroMessage> getMicroMessages() {
        return this.microMessages;
    }

    @NotNull
    public final String getTraceIdOfTheView() {
        return this.traceIdOfTheView;
    }

    public int hashCode() {
        return (((this.applicationName.hashCode() * 31) + this.traceIdOfTheView.hashCode()) * 31) + this.microMessages.hashCode();
    }

    @NotNull
    public String toString() {
        return "UISPrimePayload(applicationName=" + this.applicationName + ", traceIdOfTheView=" + this.traceIdOfTheView + ", microMessages=" + this.microMessages + ")";
    }
}
