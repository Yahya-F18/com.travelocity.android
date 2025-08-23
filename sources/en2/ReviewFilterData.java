package en2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import f00.SortAndFilterFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReviewFilterAction.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJJ\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018¨\u0006\u001f"}, m122960d2 = {"Len2/j;", "", "Lf00/m1$c;", Constants.HOTEL_FILTER_TRAVELER_TYPE, "sortSections", "searchData", "", "searchTerm", "popularMentionsData", "<init>", "(Lf00/m1$c;Lf00/m1$c;Lf00/m1$c;Ljava/lang/String;Lf00/m1$c;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lf00/m1$c;Lf00/m1$c;Lf00/m1$c;Ljava/lang/String;Lf00/m1$c;)Len2/j;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lf00/m1$c;", "g", "()Lf00/m1$c;", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Ljava/lang/String;", "e", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: en2.j, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ReviewFilterData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final SortAndFilterFragment.SortAndFilter travelerType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final SortAndFilterFragment.SortAndFilter sortSections;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final SortAndFilterFragment.SortAndFilter searchData;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String searchTerm;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final SortAndFilterFragment.SortAndFilter popularMentionsData;

    public ReviewFilterData() {
        this(null, null, null, null, null, 31, null);
    }

    /* renamed from: b */
    public static /* synthetic */ ReviewFilterData m75040b(ReviewFilterData reviewFilterData, SortAndFilterFragment.SortAndFilter sortAndFilter, SortAndFilterFragment.SortAndFilter sortAndFilter2, SortAndFilterFragment.SortAndFilter sortAndFilter3, String str, SortAndFilterFragment.SortAndFilter sortAndFilter4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            sortAndFilter = reviewFilterData.travelerType;
        }
        if ((i14 & 2) != 0) {
            sortAndFilter2 = reviewFilterData.sortSections;
        }
        if ((i14 & 4) != 0) {
            sortAndFilter3 = reviewFilterData.searchData;
        }
        if ((i14 & 8) != 0) {
            str = reviewFilterData.searchTerm;
        }
        if ((i14 & 16) != 0) {
            sortAndFilter4 = reviewFilterData.popularMentionsData;
        }
        SortAndFilterFragment.SortAndFilter sortAndFilter5 = sortAndFilter4;
        SortAndFilterFragment.SortAndFilter sortAndFilter6 = sortAndFilter3;
        return reviewFilterData.m75041a(sortAndFilter, sortAndFilter2, sortAndFilter6, str, sortAndFilter5);
    }

    @NotNull
    /* renamed from: a */
    public final ReviewFilterData m75041a(SortAndFilterFragment.SortAndFilter travelerType, SortAndFilterFragment.SortAndFilter sortSections, SortAndFilterFragment.SortAndFilter searchData, @NotNull String searchTerm, SortAndFilterFragment.SortAndFilter popularMentionsData) {
        Intrinsics.checkNotNullParameter(searchTerm, "searchTerm");
        return new ReviewFilterData(travelerType, sortSections, searchData, searchTerm, popularMentionsData);
    }

    /* renamed from: c, reason: from getter */
    public final SortAndFilterFragment.SortAndFilter getPopularMentionsData() {
        return this.popularMentionsData;
    }

    /* renamed from: d, reason: from getter */
    public final SortAndFilterFragment.SortAndFilter getSearchData() {
        return this.searchData;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getSearchTerm() {
        return this.searchTerm;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReviewFilterData)) {
            return false;
        }
        ReviewFilterData reviewFilterData = (ReviewFilterData) other;
        return Intrinsics.m123810e(this.travelerType, reviewFilterData.travelerType) && Intrinsics.m123810e(this.sortSections, reviewFilterData.sortSections) && Intrinsics.m123810e(this.searchData, reviewFilterData.searchData) && Intrinsics.m123810e(this.searchTerm, reviewFilterData.searchTerm) && Intrinsics.m123810e(this.popularMentionsData, reviewFilterData.popularMentionsData);
    }

    /* renamed from: f, reason: from getter */
    public final SortAndFilterFragment.SortAndFilter getSortSections() {
        return this.sortSections;
    }

    /* renamed from: g, reason: from getter */
    public final SortAndFilterFragment.SortAndFilter getTravelerType() {
        return this.travelerType;
    }

    public int hashCode() {
        SortAndFilterFragment.SortAndFilter sortAndFilter = this.travelerType;
        int iHashCode = (sortAndFilter == null ? 0 : sortAndFilter.hashCode()) * 31;
        SortAndFilterFragment.SortAndFilter sortAndFilter2 = this.sortSections;
        int iHashCode2 = (iHashCode + (sortAndFilter2 == null ? 0 : sortAndFilter2.hashCode())) * 31;
        SortAndFilterFragment.SortAndFilter sortAndFilter3 = this.searchData;
        int iHashCode3 = (((iHashCode2 + (sortAndFilter3 == null ? 0 : sortAndFilter3.hashCode())) * 31) + this.searchTerm.hashCode()) * 31;
        SortAndFilterFragment.SortAndFilter sortAndFilter4 = this.popularMentionsData;
        return iHashCode3 + (sortAndFilter4 != null ? sortAndFilter4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ReviewFilterData(travelerType=" + this.travelerType + ", sortSections=" + this.sortSections + ", searchData=" + this.searchData + ", searchTerm=" + this.searchTerm + ", popularMentionsData=" + this.popularMentionsData + ")";
    }

    public ReviewFilterData(SortAndFilterFragment.SortAndFilter sortAndFilter, SortAndFilterFragment.SortAndFilter sortAndFilter2, SortAndFilterFragment.SortAndFilter sortAndFilter3, @NotNull String searchTerm, SortAndFilterFragment.SortAndFilter sortAndFilter4) {
        Intrinsics.checkNotNullParameter(searchTerm, "searchTerm");
        this.travelerType = sortAndFilter;
        this.sortSections = sortAndFilter2;
        this.searchData = sortAndFilter3;
        this.searchTerm = searchTerm;
        this.popularMentionsData = sortAndFilter4;
    }

    public /* synthetic */ ReviewFilterData(SortAndFilterFragment.SortAndFilter sortAndFilter, SortAndFilterFragment.SortAndFilter sortAndFilter2, SortAndFilterFragment.SortAndFilter sortAndFilter3, String str, SortAndFilterFragment.SortAndFilter sortAndFilter4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : sortAndFilter, (i14 & 2) != 0 ? null : sortAndFilter2, (i14 & 4) != 0 ? null : sortAndFilter3, (i14 & 8) != 0 ? "" : str, (i14 & 16) != 0 ? null : sortAndFilter4);
    }
}
