package com.expedia.bookings.reviews;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.ActivitySelectedValueInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelReviewParam.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0010JH\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\n\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000eJ\u0010\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0010J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\u0010\"\u0004\b!\u0010\"R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b#\u0010\u0010R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b%\u0010\u0013R\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u001f\u001a\u0004\b&\u0010\u0010\"\u0004\b'\u0010\"R\u0011\u0010(\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006*"}, m122960d2 = {"Lcom/expedia/bookings/reviews/LXReviewParam;", "", "", "activityId", "", "pageNumber", "numReviewsPerPage", "", "Lmd0/u4;", "filters", "totalReviewsCount", "<init>", "(Ljava/lang/String;IILjava/util/List;I)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "component4", "()Ljava/util/List;", "component5", "copy", "(Ljava/lang/String;IILjava/util/List;I)Lcom/expedia/bookings/reviews/LXReviewParam;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getActivityId", "I", "getPageNumber", "setPageNumber", "(I)V", "getNumReviewsPerPage", "Ljava/util/List;", "getFilters", "getTotalReviewsCount", "setTotalReviewsCount", "isPaginationCall", "()Z", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class LXReviewParam {
    public static final int $stable = 8;

    @NotNull
    private final String activityId;

    @NotNull
    private final List<ActivitySelectedValueInput> filters;
    private final int numReviewsPerPage;
    private int pageNumber;
    private int totalReviewsCount;

    public LXReviewParam(@NotNull String activityId, int i14, int i15, @NotNull List<ActivitySelectedValueInput> filters, int i16) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(filters, "filters");
        this.activityId = activityId;
        this.pageNumber = i14;
        this.numReviewsPerPage = i15;
        this.filters = filters;
        this.totalReviewsCount = i16;
    }

    public static /* synthetic */ LXReviewParam copy$default(LXReviewParam lXReviewParam, String str, int i14, int i15, List list, int i16, int i17, Object obj) {
        if ((i17 & 1) != 0) {
            str = lXReviewParam.activityId;
        }
        if ((i17 & 2) != 0) {
            i14 = lXReviewParam.pageNumber;
        }
        if ((i17 & 4) != 0) {
            i15 = lXReviewParam.numReviewsPerPage;
        }
        if ((i17 & 8) != 0) {
            list = lXReviewParam.filters;
        }
        if ((i17 & 16) != 0) {
            i16 = lXReviewParam.totalReviewsCount;
        }
        int i18 = i16;
        int i19 = i15;
        return lXReviewParam.copy(str, i14, i19, list, i18);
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
    public final List<ActivitySelectedValueInput> component4() {
        return this.filters;
    }

    /* renamed from: component5, reason: from getter */
    public final int getTotalReviewsCount() {
        return this.totalReviewsCount;
    }

    @NotNull
    public final LXReviewParam copy(@NotNull String activityId, int pageNumber, int numReviewsPerPage, @NotNull List<ActivitySelectedValueInput> filters, int totalReviewsCount) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(filters, "filters");
        return new LXReviewParam(activityId, pageNumber, numReviewsPerPage, filters, totalReviewsCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LXReviewParam)) {
            return false;
        }
        LXReviewParam lXReviewParam = (LXReviewParam) other;
        return Intrinsics.m123810e(this.activityId, lXReviewParam.activityId) && this.pageNumber == lXReviewParam.pageNumber && this.numReviewsPerPage == lXReviewParam.numReviewsPerPage && Intrinsics.m123810e(this.filters, lXReviewParam.filters) && this.totalReviewsCount == lXReviewParam.totalReviewsCount;
    }

    @NotNull
    public final String getActivityId() {
        return this.activityId;
    }

    @NotNull
    public final List<ActivitySelectedValueInput> getFilters() {
        return this.filters;
    }

    public final int getNumReviewsPerPage() {
        return this.numReviewsPerPage;
    }

    public final int getPageNumber() {
        return this.pageNumber;
    }

    public final int getTotalReviewsCount() {
        return this.totalReviewsCount;
    }

    public int hashCode() {
        return (((((((this.activityId.hashCode() * 31) + Integer.hashCode(this.pageNumber)) * 31) + Integer.hashCode(this.numReviewsPerPage)) * 31) + this.filters.hashCode()) * 31) + Integer.hashCode(this.totalReviewsCount);
    }

    public final boolean isPaginationCall() {
        return this.pageNumber > 0;
    }

    public final void setPageNumber(int i14) {
        this.pageNumber = i14;
    }

    public final void setTotalReviewsCount(int i14) {
        this.totalReviewsCount = i14;
    }

    @NotNull
    public String toString() {
        return "LXReviewParam(activityId=" + this.activityId + ", pageNumber=" + this.pageNumber + ", numReviewsPerPage=" + this.numReviewsPerPage + ", filters=" + this.filters + ", totalReviewsCount=" + this.totalReviewsCount + ")";
    }

    public /* synthetic */ LXReviewParam(String str, int i14, int i15, List list, int i16, int i17, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i14, i15, (i17 & 8) != 0 ? C41063f.m123527n() : list, (i17 & 16) != 0 ? 0 : i16);
    }
}
