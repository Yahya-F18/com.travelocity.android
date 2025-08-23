package hh2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sy.TravelerSortAndFilter;

/* compiled from: ReviewsListState.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJJ\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018¨\u0006\u001f"}, m122960d2 = {"Lhh2/a;", "", "Lsy/jz$g;", "filters", "sortSections", "searchData", "", "searchTerm", "popularMentionsData", "<init>", "(Lsy/jz$g;Lsy/jz$g;Lsy/jz$g;Ljava/lang/String;Lsy/jz$g;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lsy/jz$g;Lsy/jz$g;Lsy/jz$g;Ljava/lang/String;Lsy/jz$g;)Lhh2/a;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lsy/jz$g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lsy/jz$g;", "b", "g", "e", "d", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hh2.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ReviewFilterState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final TravelerSortAndFilter.SortAndFilter filters;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final TravelerSortAndFilter.SortAndFilter sortSections;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final TravelerSortAndFilter.SortAndFilter searchData;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String searchTerm;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final TravelerSortAndFilter.SortAndFilter popularMentionsData;

    public ReviewFilterState() {
        this(null, null, null, null, null, 31, null);
    }

    /* renamed from: b */
    public static /* synthetic */ ReviewFilterState m95040b(ReviewFilterState reviewFilterState, TravelerSortAndFilter.SortAndFilter sortAndFilter, TravelerSortAndFilter.SortAndFilter sortAndFilter2, TravelerSortAndFilter.SortAndFilter sortAndFilter3, String str, TravelerSortAndFilter.SortAndFilter sortAndFilter4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            sortAndFilter = reviewFilterState.filters;
        }
        if ((i14 & 2) != 0) {
            sortAndFilter2 = reviewFilterState.sortSections;
        }
        if ((i14 & 4) != 0) {
            sortAndFilter3 = reviewFilterState.searchData;
        }
        if ((i14 & 8) != 0) {
            str = reviewFilterState.searchTerm;
        }
        if ((i14 & 16) != 0) {
            sortAndFilter4 = reviewFilterState.popularMentionsData;
        }
        TravelerSortAndFilter.SortAndFilter sortAndFilter5 = sortAndFilter4;
        TravelerSortAndFilter.SortAndFilter sortAndFilter6 = sortAndFilter3;
        return reviewFilterState.m95041a(sortAndFilter, sortAndFilter2, sortAndFilter6, str, sortAndFilter5);
    }

    @NotNull
    /* renamed from: a */
    public final ReviewFilterState m95041a(TravelerSortAndFilter.SortAndFilter filters, TravelerSortAndFilter.SortAndFilter sortSections, TravelerSortAndFilter.SortAndFilter searchData, @NotNull String searchTerm, TravelerSortAndFilter.SortAndFilter popularMentionsData) {
        Intrinsics.checkNotNullParameter(searchTerm, "searchTerm");
        return new ReviewFilterState(filters, sortSections, searchData, searchTerm, popularMentionsData);
    }

    /* renamed from: c, reason: from getter */
    public final TravelerSortAndFilter.SortAndFilter getFilters() {
        return this.filters;
    }

    /* renamed from: d, reason: from getter */
    public final TravelerSortAndFilter.SortAndFilter getPopularMentionsData() {
        return this.popularMentionsData;
    }

    /* renamed from: e, reason: from getter */
    public final TravelerSortAndFilter.SortAndFilter getSearchData() {
        return this.searchData;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReviewFilterState)) {
            return false;
        }
        ReviewFilterState reviewFilterState = (ReviewFilterState) other;
        return Intrinsics.m123810e(this.filters, reviewFilterState.filters) && Intrinsics.m123810e(this.sortSections, reviewFilterState.sortSections) && Intrinsics.m123810e(this.searchData, reviewFilterState.searchData) && Intrinsics.m123810e(this.searchTerm, reviewFilterState.searchTerm) && Intrinsics.m123810e(this.popularMentionsData, reviewFilterState.popularMentionsData);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getSearchTerm() {
        return this.searchTerm;
    }

    /* renamed from: g, reason: from getter */
    public final TravelerSortAndFilter.SortAndFilter getSortSections() {
        return this.sortSections;
    }

    public int hashCode() {
        TravelerSortAndFilter.SortAndFilter sortAndFilter = this.filters;
        int iHashCode = (sortAndFilter == null ? 0 : sortAndFilter.hashCode()) * 31;
        TravelerSortAndFilter.SortAndFilter sortAndFilter2 = this.sortSections;
        int iHashCode2 = (iHashCode + (sortAndFilter2 == null ? 0 : sortAndFilter2.hashCode())) * 31;
        TravelerSortAndFilter.SortAndFilter sortAndFilter3 = this.searchData;
        int iHashCode3 = (((iHashCode2 + (sortAndFilter3 == null ? 0 : sortAndFilter3.hashCode())) * 31) + this.searchTerm.hashCode()) * 31;
        TravelerSortAndFilter.SortAndFilter sortAndFilter4 = this.popularMentionsData;
        return iHashCode3 + (sortAndFilter4 != null ? sortAndFilter4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ReviewFilterState(filters=" + this.filters + ", sortSections=" + this.sortSections + ", searchData=" + this.searchData + ", searchTerm=" + this.searchTerm + ", popularMentionsData=" + this.popularMentionsData + ")";
    }

    public ReviewFilterState(TravelerSortAndFilter.SortAndFilter sortAndFilter, TravelerSortAndFilter.SortAndFilter sortAndFilter2, TravelerSortAndFilter.SortAndFilter sortAndFilter3, @NotNull String searchTerm, TravelerSortAndFilter.SortAndFilter sortAndFilter4) {
        Intrinsics.checkNotNullParameter(searchTerm, "searchTerm");
        this.filters = sortAndFilter;
        this.sortSections = sortAndFilter2;
        this.searchData = sortAndFilter3;
        this.searchTerm = searchTerm;
        this.popularMentionsData = sortAndFilter4;
    }

    public /* synthetic */ ReviewFilterState(TravelerSortAndFilter.SortAndFilter sortAndFilter, TravelerSortAndFilter.SortAndFilter sortAndFilter2, TravelerSortAndFilter.SortAndFilter sortAndFilter3, String str, TravelerSortAndFilter.SortAndFilter sortAndFilter4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : sortAndFilter, (i14 & 2) != 0 ? null : sortAndFilter2, (i14 & 4) != 0 ? null : sortAndFilter3, (i14 & 8) != 0 ? "" : str, (i14 & 16) != 0 ? null : sortAndFilter4);
    }
}
