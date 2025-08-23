package bn2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import f00.ProductReviews;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReviewsListData.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lbn2/a;", "", "Lf00/f0$b;", "noResultsMessage", "", "impressionAnalytics", "Lf00/f0$c;", "pagination", "<init>", "(Lf00/f0$b;Ljava/lang/String;Lf00/f0$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lf00/f0$b;", "b", "()Lf00/f0$b;", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lf00/f0$c;", "()Lf00/f0$c;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bn2.a, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ReviewsListData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final ProductReviews.NoResultsMessage noResultsMessage;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String impressionAnalytics;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final ProductReviews.Pagination pagination;

    public ReviewsListData() {
        this(null, null, null, 7, null);
    }

    /* renamed from: a, reason: from getter */
    public final String getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    /* renamed from: b, reason: from getter */
    public final ProductReviews.NoResultsMessage getNoResultsMessage() {
        return this.noResultsMessage;
    }

    /* renamed from: c, reason: from getter */
    public final ProductReviews.Pagination getPagination() {
        return this.pagination;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReviewsListData)) {
            return false;
        }
        ReviewsListData reviewsListData = (ReviewsListData) other;
        return Intrinsics.m123810e(this.noResultsMessage, reviewsListData.noResultsMessage) && Intrinsics.m123810e(this.impressionAnalytics, reviewsListData.impressionAnalytics) && Intrinsics.m123810e(this.pagination, reviewsListData.pagination);
    }

    public int hashCode() {
        ProductReviews.NoResultsMessage noResultsMessage = this.noResultsMessage;
        int iHashCode = (noResultsMessage == null ? 0 : noResultsMessage.hashCode()) * 31;
        String str = this.impressionAnalytics;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ProductReviews.Pagination pagination = this.pagination;
        return iHashCode2 + (pagination != null ? pagination.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ReviewsListData(noResultsMessage=" + this.noResultsMessage + ", impressionAnalytics=" + this.impressionAnalytics + ", pagination=" + this.pagination + ")";
    }

    public ReviewsListData(ProductReviews.NoResultsMessage noResultsMessage, String str, ProductReviews.Pagination pagination) {
        this.noResultsMessage = noResultsMessage;
        this.impressionAnalytics = str;
        this.pagination = pagination;
    }

    public /* synthetic */ ReviewsListData(ProductReviews.NoResultsMessage noResultsMessage, String str, ProductReviews.Pagination pagination, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : noResultsMessage, (i14 & 2) != 0 ? null : str, (i14 & 4) != 0 ? null : pagination);
    }
}
