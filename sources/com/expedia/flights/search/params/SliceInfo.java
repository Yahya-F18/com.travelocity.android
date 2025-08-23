package com.expedia.flights.search.params;

import kotlin.Metadata;
import md0.b41;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsSearchResultsData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\fJ:\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000fJ\u001a\u0010\u001b\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001f\u0010\u000fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b!\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b\b\u0010\f¨\u0006#"}, m122960d2 = {"Lcom/expedia/flights/search/params/SliceInfo;", "", "", "responseCount", "totalExpectedSliceCount", "Lmd0/b41;", "lastSliceReceived", "", "isAllSlicesFailed", "<init>", "(IILmd0/b41;Z)V", "isFirstSlice", "()Z", "isLastSlice", "component1", "()I", "component2", "component3", "()Lmd0/b41;", "component4", "copy", "(IILmd0/b41;Z)Lcom/expedia/flights/search/params/SliceInfo;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "I", "getResponseCount", "getTotalExpectedSliceCount", "Lmd0/b41;", "getLastSliceReceived", "Z", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class SliceInfo {
    public static final int $stable = 0;
    private final boolean isAllSlicesFailed;
    private final b41 lastSliceReceived;
    private final int responseCount;
    private final int totalExpectedSliceCount;

    public SliceInfo(int i14, int i15, b41 b41Var, boolean z14) {
        this.responseCount = i14;
        this.totalExpectedSliceCount = i15;
        this.lastSliceReceived = b41Var;
        this.isAllSlicesFailed = z14;
    }

    public static /* synthetic */ SliceInfo copy$default(SliceInfo sliceInfo, int i14, int i15, b41 b41Var, boolean z14, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            i14 = sliceInfo.responseCount;
        }
        if ((i16 & 2) != 0) {
            i15 = sliceInfo.totalExpectedSliceCount;
        }
        if ((i16 & 4) != 0) {
            b41Var = sliceInfo.lastSliceReceived;
        }
        if ((i16 & 8) != 0) {
            z14 = sliceInfo.isAllSlicesFailed;
        }
        return sliceInfo.copy(i14, i15, b41Var, z14);
    }

    /* renamed from: component1, reason: from getter */
    public final int getResponseCount() {
        return this.responseCount;
    }

    /* renamed from: component2, reason: from getter */
    public final int getTotalExpectedSliceCount() {
        return this.totalExpectedSliceCount;
    }

    /* renamed from: component3, reason: from getter */
    public final b41 getLastSliceReceived() {
        return this.lastSliceReceived;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getIsAllSlicesFailed() {
        return this.isAllSlicesFailed;
    }

    @NotNull
    public final SliceInfo copy(int responseCount, int totalExpectedSliceCount, b41 lastSliceReceived, boolean isAllSlicesFailed) {
        return new SliceInfo(responseCount, totalExpectedSliceCount, lastSliceReceived, isAllSlicesFailed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SliceInfo)) {
            return false;
        }
        SliceInfo sliceInfo = (SliceInfo) other;
        return this.responseCount == sliceInfo.responseCount && this.totalExpectedSliceCount == sliceInfo.totalExpectedSliceCount && this.lastSliceReceived == sliceInfo.lastSliceReceived && this.isAllSlicesFailed == sliceInfo.isAllSlicesFailed;
    }

    public final b41 getLastSliceReceived() {
        return this.lastSliceReceived;
    }

    public final int getResponseCount() {
        return this.responseCount;
    }

    public final int getTotalExpectedSliceCount() {
        return this.totalExpectedSliceCount;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.responseCount) * 31) + Integer.hashCode(this.totalExpectedSliceCount)) * 31;
        b41 b41Var = this.lastSliceReceived;
        return ((iHashCode + (b41Var == null ? 0 : b41Var.hashCode())) * 31) + Boolean.hashCode(this.isAllSlicesFailed);
    }

    public final boolean isAllSlicesFailed() {
        return this.isAllSlicesFailed;
    }

    public final boolean isFirstSlice() {
        return this.responseCount == 1;
    }

    public final boolean isLastSlice() {
        return this.responseCount == this.totalExpectedSliceCount;
    }

    @NotNull
    public String toString() {
        return "SliceInfo(responseCount=" + this.responseCount + ", totalExpectedSliceCount=" + this.totalExpectedSliceCount + ", lastSliceReceived=" + this.lastSliceReceived + ", isAllSlicesFailed=" + this.isAllSlicesFailed + ")";
    }
}
