package en2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n00.ProductReviewSummaryQuery;
import org.jetbrains.annotations.NotNull;
import p793yz.ProductReviewDetailsQuery;

/* compiled from: ProductReviewsOverlayState.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ4\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Len2/h;", "", "Lyz/a$c;", "reviewsDetail", "Len2/j;", "reviewFilterData", "Ln00/a$k;", "reviewSummarization", "<init>", "(Lyz/a$c;Len2/j;Ln00/a$k;)V", "", PhoneLaunchActivity.TAG, "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lyz/a$c;Len2/j;Ln00/a$k;)Len2/h;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lyz/a$c;", "e", "()Lyz/a$c;", "b", "Len2/j;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Len2/j;", "Ln00/a$k;", "d", "()Ln00/a$k;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: en2.h, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ProductReviewsOverlayState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final ProductReviewDetailsQuery.Data reviewsDetail;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ReviewFilterData reviewFilterData;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final ProductReviewSummaryQuery.ProductReviewSummary reviewSummarization;

    public ProductReviewsOverlayState() {
        this(null, null, null, 7, null);
    }

    /* renamed from: b */
    public static /* synthetic */ ProductReviewsOverlayState m75029b(ProductReviewsOverlayState productReviewsOverlayState, ProductReviewDetailsQuery.Data data, ReviewFilterData reviewFilterData, ProductReviewSummaryQuery.ProductReviewSummary productReviewSummary, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            data = productReviewsOverlayState.reviewsDetail;
        }
        if ((i14 & 2) != 0) {
            reviewFilterData = productReviewsOverlayState.reviewFilterData;
        }
        if ((i14 & 4) != 0) {
            productReviewSummary = productReviewsOverlayState.reviewSummarization;
        }
        return productReviewsOverlayState.m75030a(data, reviewFilterData, productReviewSummary);
    }

    @NotNull
    /* renamed from: a */
    public final ProductReviewsOverlayState m75030a(ProductReviewDetailsQuery.Data reviewsDetail, ReviewFilterData reviewFilterData, ProductReviewSummaryQuery.ProductReviewSummary reviewSummarization) {
        return new ProductReviewsOverlayState(reviewsDetail, reviewFilterData, reviewSummarization);
    }

    /* renamed from: c, reason: from getter */
    public final ReviewFilterData getReviewFilterData() {
        return this.reviewFilterData;
    }

    /* renamed from: d, reason: from getter */
    public final ProductReviewSummaryQuery.ProductReviewSummary getReviewSummarization() {
        return this.reviewSummarization;
    }

    /* renamed from: e, reason: from getter */
    public final ProductReviewDetailsQuery.Data getReviewsDetail() {
        return this.reviewsDetail;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductReviewsOverlayState)) {
            return false;
        }
        ProductReviewsOverlayState productReviewsOverlayState = (ProductReviewsOverlayState) other;
        return Intrinsics.m123810e(this.reviewsDetail, productReviewsOverlayState.reviewsDetail) && Intrinsics.m123810e(this.reviewFilterData, productReviewsOverlayState.reviewFilterData) && Intrinsics.m123810e(this.reviewSummarization, productReviewsOverlayState.reviewSummarization);
    }

    /* renamed from: f */
    public final boolean m75034f() {
        return this.reviewsDetail == null && this.reviewFilterData == null && this.reviewSummarization == null;
    }

    public int hashCode() {
        ProductReviewDetailsQuery.Data data = this.reviewsDetail;
        int iHashCode = (data == null ? 0 : data.hashCode()) * 31;
        ReviewFilterData reviewFilterData = this.reviewFilterData;
        int iHashCode2 = (iHashCode + (reviewFilterData == null ? 0 : reviewFilterData.hashCode())) * 31;
        ProductReviewSummaryQuery.ProductReviewSummary productReviewSummary = this.reviewSummarization;
        return iHashCode2 + (productReviewSummary != null ? productReviewSummary.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ProductReviewsOverlayState(reviewsDetail=" + this.reviewsDetail + ", reviewFilterData=" + this.reviewFilterData + ", reviewSummarization=" + this.reviewSummarization + ")";
    }

    public ProductReviewsOverlayState(ProductReviewDetailsQuery.Data data, ReviewFilterData reviewFilterData, ProductReviewSummaryQuery.ProductReviewSummary productReviewSummary) {
        this.reviewsDetail = data;
        this.reviewFilterData = reviewFilterData;
        this.reviewSummarization = productReviewSummary;
    }

    public /* synthetic */ ProductReviewsOverlayState(ProductReviewDetailsQuery.Data data, ReviewFilterData reviewFilterData, ProductReviewSummaryQuery.ProductReviewSummary productReviewSummary, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : data, (i14 & 2) != 0 ? null : reviewFilterData, (i14 & 4) != 0 ? null : productReviewSummary);
    }
}
