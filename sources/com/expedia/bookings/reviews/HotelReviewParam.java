package com.expedia.bookings.reviews;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelReviewParam.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003JA\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010 \u001a\u00020\u00182\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0005HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000f\"\u0004\b\u0016\u0010\u0011R\u0011\u0010\u0017\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0019¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/reviews/HotelReviewParam;", "", "productId", "", "pageNumber", "", "numReviewsPerPage", "filters", "", "totalReviewsCount", "<init>", "(Ljava/lang/String;IILjava/util/List;I)V", "getProductId", "()Ljava/lang/String;", "getPageNumber", "()I", "setPageNumber", "(I)V", "getNumReviewsPerPage", "getFilters", "()Ljava/util/List;", "getTotalReviewsCount", "setTotalReviewsCount", "isPaginationCall", "", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class HotelReviewParam {
    public static final int $stable = 8;

    @NotNull
    private final List<String> filters;
    private final int numReviewsPerPage;
    private int pageNumber;

    @NotNull
    private final String productId;
    private int totalReviewsCount;

    public HotelReviewParam(@NotNull String productId, int i14, int i15, @NotNull List<String> filters, int i16) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(filters, "filters");
        this.productId = productId;
        this.pageNumber = i14;
        this.numReviewsPerPage = i15;
        this.filters = filters;
        this.totalReviewsCount = i16;
    }

    public static /* synthetic */ HotelReviewParam copy$default(HotelReviewParam hotelReviewParam, String str, int i14, int i15, List list, int i16, int i17, Object obj) {
        if ((i17 & 1) != 0) {
            str = hotelReviewParam.productId;
        }
        if ((i17 & 2) != 0) {
            i14 = hotelReviewParam.pageNumber;
        }
        if ((i17 & 4) != 0) {
            i15 = hotelReviewParam.numReviewsPerPage;
        }
        if ((i17 & 8) != 0) {
            list = hotelReviewParam.filters;
        }
        if ((i17 & 16) != 0) {
            i16 = hotelReviewParam.totalReviewsCount;
        }
        int i18 = i16;
        int i19 = i15;
        return hotelReviewParam.copy(str, i14, i19, list, i18);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getProductId() {
        return this.productId;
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
    public final List<String> component4() {
        return this.filters;
    }

    /* renamed from: component5, reason: from getter */
    public final int getTotalReviewsCount() {
        return this.totalReviewsCount;
    }

    @NotNull
    public final HotelReviewParam copy(@NotNull String productId, int pageNumber, int numReviewsPerPage, @NotNull List<String> filters, int totalReviewsCount) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(filters, "filters");
        return new HotelReviewParam(productId, pageNumber, numReviewsPerPage, filters, totalReviewsCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HotelReviewParam)) {
            return false;
        }
        HotelReviewParam hotelReviewParam = (HotelReviewParam) other;
        return Intrinsics.m123810e(this.productId, hotelReviewParam.productId) && this.pageNumber == hotelReviewParam.pageNumber && this.numReviewsPerPage == hotelReviewParam.numReviewsPerPage && Intrinsics.m123810e(this.filters, hotelReviewParam.filters) && this.totalReviewsCount == hotelReviewParam.totalReviewsCount;
    }

    @NotNull
    public final List<String> getFilters() {
        return this.filters;
    }

    public final int getNumReviewsPerPage() {
        return this.numReviewsPerPage;
    }

    public final int getPageNumber() {
        return this.pageNumber;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    public final int getTotalReviewsCount() {
        return this.totalReviewsCount;
    }

    public int hashCode() {
        return (((((((this.productId.hashCode() * 31) + Integer.hashCode(this.pageNumber)) * 31) + Integer.hashCode(this.numReviewsPerPage)) * 31) + this.filters.hashCode()) * 31) + Integer.hashCode(this.totalReviewsCount);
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
        return "HotelReviewParam(productId=" + this.productId + ", pageNumber=" + this.pageNumber + ", numReviewsPerPage=" + this.numReviewsPerPage + ", filters=" + this.filters + ", totalReviewsCount=" + this.totalReviewsCount + ")";
    }

    public /* synthetic */ HotelReviewParam(String str, int i14, int i15, List list, int i16, int i17, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i14, i15, (i17 & 8) != 0 ? C41063f.m123527n() : list, (i17 & 16) != 0 ? 0 : i16);
    }
}
