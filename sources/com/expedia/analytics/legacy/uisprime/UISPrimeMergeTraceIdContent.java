package com.expedia.analytics.legacy.uisprime;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UISPrimeMergeTraceIdContent.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/analytics/legacy/uisprime/UISPrimeMergeTraceIdContent;", "", "traceIds", "", "", "<init>", "(Ljava/util/List;)V", "getTraceIds", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class UISPrimeMergeTraceIdContent {

    @NotNull
    private final List<String> traceIds;

    public UISPrimeMergeTraceIdContent(@NotNull List<String> traceIds) {
        Intrinsics.checkNotNullParameter(traceIds, "traceIds");
        this.traceIds = traceIds;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UISPrimeMergeTraceIdContent copy$default(UISPrimeMergeTraceIdContent uISPrimeMergeTraceIdContent, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = uISPrimeMergeTraceIdContent.traceIds;
        }
        return uISPrimeMergeTraceIdContent.copy(list);
    }

    @NotNull
    public final List<String> component1() {
        return this.traceIds;
    }

    @NotNull
    public final UISPrimeMergeTraceIdContent copy(@NotNull List<String> traceIds) {
        Intrinsics.checkNotNullParameter(traceIds, "traceIds");
        return new UISPrimeMergeTraceIdContent(traceIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof UISPrimeMergeTraceIdContent) && Intrinsics.m123810e(this.traceIds, ((UISPrimeMergeTraceIdContent) other).traceIds);
    }

    @NotNull
    public final List<String> getTraceIds() {
        return this.traceIds;
    }

    public int hashCode() {
        return this.traceIds.hashCode();
    }

    @NotNull
    public String toString() {
        return "UISPrimeMergeTraceIdContent(traceIds=" + this.traceIds + ")";
    }
}
