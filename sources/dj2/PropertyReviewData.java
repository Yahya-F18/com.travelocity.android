package dj2;

import az.ReviewsSummaryQuery;
import com.expedia.bookings.apollographql.PropertySearchQuery;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p408lh.PropertyLodgingCardQuery;
import p556qy.ReviewsListQuery;

/* compiled from: PropertyReviewData.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u001bR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0019\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Ldj2/r;", "", "Lqy/u$d;", "propertyInfo", "", "Laz/e$c;", "propertyReviewSummaries", "Llh/c$c;", PropertySearchQuery.OPERATION_NAME, "<init>", "(Lqy/u$d;Ljava/util/List;Llh/c$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lqy/u$d;", "getPropertyInfo", "()Lqy/u$d;", "b", "Ljava/util/List;", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Llh/c$c;", "()Llh/c$c;", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dj2.r, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class PropertyReviewData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final ReviewsListQuery.PropertyInfo propertyInfo;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final List<ReviewsSummaryQuery.PropertyReviewSummary> propertyReviewSummaries;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final PropertyLodgingCardQuery.PropertySearch propertySearch;

    public PropertyReviewData() {
        this(null, null, null, 7, null);
    }

    /* renamed from: a */
    public final List<ReviewsSummaryQuery.PropertyReviewSummary> m65009a() {
        return this.propertyReviewSummaries;
    }

    /* renamed from: b, reason: from getter */
    public final PropertyLodgingCardQuery.PropertySearch getPropertySearch() {
        return this.propertySearch;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyReviewData)) {
            return false;
        }
        PropertyReviewData propertyReviewData = (PropertyReviewData) other;
        return Intrinsics.m123810e(this.propertyInfo, propertyReviewData.propertyInfo) && Intrinsics.m123810e(this.propertyReviewSummaries, propertyReviewData.propertyReviewSummaries) && Intrinsics.m123810e(this.propertySearch, propertyReviewData.propertySearch);
    }

    public int hashCode() {
        ReviewsListQuery.PropertyInfo propertyInfo = this.propertyInfo;
        int iHashCode = (propertyInfo == null ? 0 : propertyInfo.hashCode()) * 31;
        List<ReviewsSummaryQuery.PropertyReviewSummary> list = this.propertyReviewSummaries;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        PropertyLodgingCardQuery.PropertySearch propertySearch = this.propertySearch;
        return iHashCode2 + (propertySearch != null ? propertySearch.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PropertyReviewData(propertyInfo=" + this.propertyInfo + ", propertyReviewSummaries=" + this.propertyReviewSummaries + ", propertySearch=" + this.propertySearch + ")";
    }

    public PropertyReviewData(ReviewsListQuery.PropertyInfo propertyInfo, List<ReviewsSummaryQuery.PropertyReviewSummary> list, PropertyLodgingCardQuery.PropertySearch propertySearch) {
        this.propertyInfo = propertyInfo;
        this.propertyReviewSummaries = list;
        this.propertySearch = propertySearch;
    }

    public /* synthetic */ PropertyReviewData(ReviewsListQuery.PropertyInfo propertyInfo, List list, PropertyLodgingCardQuery.PropertySearch propertySearch, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : propertyInfo, (i14 & 2) != 0 ? C41063f.m123527n() : list, (i14 & 4) != 0 ? null : propertySearch);
    }
}
