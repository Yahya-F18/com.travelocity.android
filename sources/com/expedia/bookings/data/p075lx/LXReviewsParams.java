package com.expedia.bookings.data.p075lx;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXReviewsParams.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/data/lx/LXReviewsParams;", "", "activityId", "", "pageNumber", "", "numReviewsPerPage", "<init>", "(Ljava/lang/String;II)V", "getActivityId", "()Ljava/lang/String;", "getPageNumber", "()I", "getNumReviewsPerPage", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class LXReviewsParams {

    @NotNull
    private final String activityId;
    private final int numReviewsPerPage;
    private final int pageNumber;

    public LXReviewsParams(@NotNull String activityId, int i14, int i15) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        this.activityId = activityId;
        this.pageNumber = i14;
        this.numReviewsPerPage = i15;
    }

    public static /* synthetic */ LXReviewsParams copy$default(LXReviewsParams lXReviewsParams, String str, int i14, int i15, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = lXReviewsParams.activityId;
        }
        if ((i16 & 2) != 0) {
            i14 = lXReviewsParams.pageNumber;
        }
        if ((i16 & 4) != 0) {
            i15 = lXReviewsParams.numReviewsPerPage;
        }
        return lXReviewsParams.copy(str, i14, i15);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getActivityId() {
        return this.activityId;
    }

    /* renamed from: component2, reason: from getter */
    public final int getPageNumber() {
        return this.pageNumber;
    }

    /* renamed from: component3, reason: from getter */
    public final int getNumReviewsPerPage() {
        return this.numReviewsPerPage;
    }

    @NotNull
    public final LXReviewsParams copy(@NotNull String activityId, int pageNumber, int numReviewsPerPage) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        return new LXReviewsParams(activityId, pageNumber, numReviewsPerPage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LXReviewsParams)) {
            return false;
        }
        LXReviewsParams lXReviewsParams = (LXReviewsParams) other;
        return Intrinsics.m123810e(this.activityId, lXReviewsParams.activityId) && this.pageNumber == lXReviewsParams.pageNumber && this.numReviewsPerPage == lXReviewsParams.numReviewsPerPage;
    }

    @NotNull
    public final String getActivityId() {
        return this.activityId;
    }

    public final int getNumReviewsPerPage() {
        return this.numReviewsPerPage;
    }

    public final int getPageNumber() {
        return this.pageNumber;
    }

    public int hashCode() {
        return (((this.activityId.hashCode() * 31) + Integer.hashCode(this.pageNumber)) * 31) + Integer.hashCode(this.numReviewsPerPage);
    }

    @NotNull
    public String toString() {
        return "LXReviewsParams(activityId=" + this.activityId + ", pageNumber=" + this.pageNumber + ", numReviewsPerPage=" + this.numReviewsPerPage + ")";
    }
}
