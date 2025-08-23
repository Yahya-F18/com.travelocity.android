package ri1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXReviewsDataModel.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lri1/a;", "", "", "heading", "Lri1/f;", "reviewRating", "Lri1/h;", "sortTabs", "<init>", "(Ljava/lang/String;Lri1/f;Lri1/h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lri1/f;", "()Lri1/f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lri1/h;", "()Lri1/h;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ri1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class LXReviewsHeaderData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String heading;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ReviewRating reviewRating;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final ReviewSortTabs sortTabs;

    public LXReviewsHeaderData(String str, ReviewRating reviewRating, ReviewSortTabs reviewSortTabs) {
        this.heading = str;
        this.reviewRating = reviewRating;
        this.sortTabs = reviewSortTabs;
    }

    /* renamed from: a, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* renamed from: b, reason: from getter */
    public final ReviewRating getReviewRating() {
        return this.reviewRating;
    }

    /* renamed from: c, reason: from getter */
    public final ReviewSortTabs getSortTabs() {
        return this.sortTabs;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LXReviewsHeaderData)) {
            return false;
        }
        LXReviewsHeaderData lXReviewsHeaderData = (LXReviewsHeaderData) other;
        return Intrinsics.m123810e(this.heading, lXReviewsHeaderData.heading) && Intrinsics.m123810e(this.reviewRating, lXReviewsHeaderData.reviewRating) && Intrinsics.m123810e(this.sortTabs, lXReviewsHeaderData.sortTabs);
    }

    public int hashCode() {
        String str = this.heading;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ReviewRating reviewRating = this.reviewRating;
        int iHashCode2 = (iHashCode + (reviewRating == null ? 0 : reviewRating.hashCode())) * 31;
        ReviewSortTabs reviewSortTabs = this.sortTabs;
        return iHashCode2 + (reviewSortTabs != null ? reviewSortTabs.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LXReviewsHeaderData(heading=" + this.heading + ", reviewRating=" + this.reviewRating + ", sortTabs=" + this.sortTabs + ")";
    }
}
