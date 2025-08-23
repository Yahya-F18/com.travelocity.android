package hh2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p556qy.ReviewsListQuery;
import sy.NoResultsMessageFragment;
import sy.ReviewFlag;
import sy.ReviewItem;
import sy.TravelerSortAndFilter;
import sy.WriteReviewLink;

/* compiled from: ReviewsListState.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b8\b\u0087\b\u0018\u00002\u00020\u0001BÇ\u0001\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJÐ\u0001\u0010 \u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00112\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00112\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010%\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b+\u0010(\u001a\u0004\b,\u0010*R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b \u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u0010#R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b;\u00108\u001a\u0004\b<\u0010:R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b9\u0010=\u001a\u0004\b>\u0010?R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b2\u0010(\u001a\u0004\b@\u0010*R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b)\u0010A\u001a\u0004\b7\u0010BR\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bC\u0010=\u001a\u0004\bD\u0010?R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b6\u0010E\u001a\u0004\bF\u0010GR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b<\u0010H\u001a\u0004\b;\u0010IR\u0017\u0010\u001a\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b>\u0010=\u001a\u0004\b\u001a\u0010?R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\bJ\u0010E\u001a\u0004\bK\u0010GR\u0017\u0010M\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bL\u0010=\u001a\u0004\b4\u0010?R\u0017\u0010O\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bN\u0010=\u001a\u0004\bC\u0010?¨\u0006P"}, m122960d2 = {"Lhh2/e;", "", "", "Lsy/jv;", "reviewsList", "Lsy/jz$g;", "filters", "Lsy/h00$e;", "writeReviewData", "Lsy/nu$b;", "reportReviewData", "", "totalCount", "", "", "removedReviewIds", "upvotedReviewIds", "", "isLoading", "sortSections", "Lqy/u$f;", "expando", "filteredStateAndCannotLoadMore", "searchData", "Lsy/z9;", "noResultsMessageFragment", "isNewlyLoadedReviewListEmpty", "popularMentionsData", "<init>", "(Ljava/util/List;Ljava/util/List;Lsy/h00$e;Lsy/nu$b;ILjava/util/Set;Ljava/util/Set;ZLjava/util/List;Lqy/u$f;ZLsy/jz$g;Lsy/z9;ZLsy/jz$g;)V", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;Ljava/util/List;Lsy/h00$e;Lsy/nu$b;ILjava/util/Set;Ljava/util/Set;ZLjava/util/List;Lqy/u$f;ZLsy/jz$g;Lsy/z9;ZLsy/jz$g;)Lhh2/e;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "j", "()Ljava/util/List;", "b", "getFilters", "Lsy/h00$e;", "getWriteReviewData", "()Lsy/h00$e;", "d", "Lsy/nu$b;", "i", "()Lsy/nu$b;", "e", "I", "l", PhoneLaunchActivity.TAG, "Ljava/util/Set;", "h", "()Ljava/util/Set;", "g", "m", "Z", "n", "()Z", "getSortSections", "Lqy/u$f;", "()Lqy/u$f;", "k", "getFilteredStateAndCannotLoadMore", "Lsy/jz$g;", "getSearchData", "()Lsy/jz$g;", "Lsy/z9;", "()Lsy/z9;", "o", "getPopularMentionsData", "p", "canLoadMore", "q", "shouldShowFooter", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hh2.e */
/* loaded from: classes19.dex */
public final /* data */ class C32107e {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<ReviewItem> reviewsList;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<TravelerSortAndFilter.SortAndFilter> filters;

    /* renamed from: c, reason: from kotlin metadata */
    public final WriteReviewLink.WriteReviewLink writeReviewData;

    /* renamed from: d, reason: from kotlin metadata */
    public final ReviewFlag.ReviewFlag reportReviewData;

    /* renamed from: e, reason: from kotlin metadata */
    public final int totalCount;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Set<String> removedReviewIds;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Set<String> upvotedReviewIds;

    /* renamed from: h, reason: from kotlin metadata */
    public final boolean isLoading;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final List<TravelerSortAndFilter.SortAndFilter> sortSections;

    /* renamed from: j, reason: from kotlin metadata */
    public final ReviewsListQuery.ReviewsExpando expando;

    /* renamed from: k, reason: from kotlin metadata */
    public final boolean filteredStateAndCannotLoadMore;

    /* renamed from: l, reason: from kotlin metadata */
    public final TravelerSortAndFilter.SortAndFilter searchData;

    /* renamed from: m, reason: from kotlin metadata */
    public final NoResultsMessageFragment noResultsMessageFragment;

    /* renamed from: n, reason: from kotlin metadata */
    public final boolean isNewlyLoadedReviewListEmpty;

    /* renamed from: o, reason: from kotlin metadata */
    public final TravelerSortAndFilter.SortAndFilter popularMentionsData;

    /* renamed from: p, reason: from kotlin metadata */
    public final boolean canLoadMore;

    /* renamed from: q, reason: from kotlin metadata */
    public final boolean shouldShowFooter;

    public C32107e() {
        this(null, null, null, null, 0, null, null, false, null, null, false, null, null, false, null, 32767, null);
    }

    /* renamed from: o */
    public static final CharSequence m95054o(TravelerSortAndFilter.SortAndFilter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    /* renamed from: p */
    public static final CharSequence m95055p(TravelerSortAndFilter.SortAndFilter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    @NotNull
    /* renamed from: c */
    public final C32107e m95056c(@NotNull List<ReviewItem> reviewsList, @NotNull List<TravelerSortAndFilter.SortAndFilter> filters, WriteReviewLink.WriteReviewLink writeReviewData, ReviewFlag.ReviewFlag reportReviewData, int totalCount, @NotNull Set<String> removedReviewIds, @NotNull Set<String> upvotedReviewIds, boolean isLoading, @NotNull List<TravelerSortAndFilter.SortAndFilter> sortSections, ReviewsListQuery.ReviewsExpando expando, boolean filteredStateAndCannotLoadMore, TravelerSortAndFilter.SortAndFilter searchData, NoResultsMessageFragment noResultsMessageFragment, boolean isNewlyLoadedReviewListEmpty, TravelerSortAndFilter.SortAndFilter popularMentionsData) {
        Intrinsics.checkNotNullParameter(reviewsList, "reviewsList");
        Intrinsics.checkNotNullParameter(filters, "filters");
        Intrinsics.checkNotNullParameter(removedReviewIds, "removedReviewIds");
        Intrinsics.checkNotNullParameter(upvotedReviewIds, "upvotedReviewIds");
        Intrinsics.checkNotNullParameter(sortSections, "sortSections");
        return new C32107e(reviewsList, filters, writeReviewData, reportReviewData, totalCount, removedReviewIds, upvotedReviewIds, isLoading, sortSections, expando, filteredStateAndCannotLoadMore, searchData, noResultsMessageFragment, isNewlyLoadedReviewListEmpty, popularMentionsData);
    }

    /* renamed from: e, reason: from getter */
    public final boolean getCanLoadMore() {
        return this.canLoadMore;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C32107e)) {
            return false;
        }
        C32107e c32107e = (C32107e) other;
        return Intrinsics.m123810e(this.reviewsList, c32107e.reviewsList) && Intrinsics.m123810e(this.filters, c32107e.filters) && Intrinsics.m123810e(this.writeReviewData, c32107e.writeReviewData) && Intrinsics.m123810e(this.reportReviewData, c32107e.reportReviewData) && this.totalCount == c32107e.totalCount && Intrinsics.m123810e(this.removedReviewIds, c32107e.removedReviewIds) && Intrinsics.m123810e(this.upvotedReviewIds, c32107e.upvotedReviewIds) && this.isLoading == c32107e.isLoading && Intrinsics.m123810e(this.sortSections, c32107e.sortSections) && Intrinsics.m123810e(this.expando, c32107e.expando) && this.filteredStateAndCannotLoadMore == c32107e.filteredStateAndCannotLoadMore && Intrinsics.m123810e(this.searchData, c32107e.searchData) && Intrinsics.m123810e(this.noResultsMessageFragment, c32107e.noResultsMessageFragment) && this.isNewlyLoadedReviewListEmpty == c32107e.isNewlyLoadedReviewListEmpty && Intrinsics.m123810e(this.popularMentionsData, c32107e.popularMentionsData);
    }

    /* renamed from: f, reason: from getter */
    public final ReviewsListQuery.ReviewsExpando getExpando() {
        return this.expando;
    }

    /* renamed from: g, reason: from getter */
    public final NoResultsMessageFragment getNoResultsMessageFragment() {
        return this.noResultsMessageFragment;
    }

    @NotNull
    /* renamed from: h */
    public final Set<String> m95060h() {
        return this.removedReviewIds;
    }

    public int hashCode() {
        int iHashCode = ((this.reviewsList.hashCode() * 31) + this.filters.hashCode()) * 31;
        WriteReviewLink.WriteReviewLink writeReviewLink = this.writeReviewData;
        int iHashCode2 = (iHashCode + (writeReviewLink == null ? 0 : writeReviewLink.hashCode())) * 31;
        ReviewFlag.ReviewFlag reviewFlag = this.reportReviewData;
        int iHashCode3 = (((((((((((iHashCode2 + (reviewFlag == null ? 0 : reviewFlag.hashCode())) * 31) + Integer.hashCode(this.totalCount)) * 31) + this.removedReviewIds.hashCode()) * 31) + this.upvotedReviewIds.hashCode()) * 31) + Boolean.hashCode(this.isLoading)) * 31) + this.sortSections.hashCode()) * 31;
        ReviewsListQuery.ReviewsExpando fVar = this.expando;
        int iHashCode4 = (((iHashCode3 + (fVar == null ? 0 : fVar.hashCode())) * 31) + Boolean.hashCode(this.filteredStateAndCannotLoadMore)) * 31;
        TravelerSortAndFilter.SortAndFilter sortAndFilter = this.searchData;
        int iHashCode5 = (iHashCode4 + (sortAndFilter == null ? 0 : sortAndFilter.hashCode())) * 31;
        NoResultsMessageFragment noResultsMessageFragment = this.noResultsMessageFragment;
        int iHashCode6 = (((iHashCode5 + (noResultsMessageFragment == null ? 0 : noResultsMessageFragment.hashCode())) * 31) + Boolean.hashCode(this.isNewlyLoadedReviewListEmpty)) * 31;
        TravelerSortAndFilter.SortAndFilter sortAndFilter2 = this.popularMentionsData;
        return iHashCode6 + (sortAndFilter2 != null ? sortAndFilter2.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final ReviewFlag.ReviewFlag getReportReviewData() {
        return this.reportReviewData;
    }

    @NotNull
    /* renamed from: j */
    public final List<ReviewItem> m95062j() {
        return this.reviewsList;
    }

    /* renamed from: k, reason: from getter */
    public final boolean getShouldShowFooter() {
        return this.shouldShowFooter;
    }

    /* renamed from: l, reason: from getter */
    public final int getTotalCount() {
        return this.totalCount;
    }

    @NotNull
    /* renamed from: m */
    public final Set<String> m95065m() {
        return this.upvotedReviewIds;
    }

    /* renamed from: n, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    @NotNull
    public String toString() {
        int size = this.reviewsList.size();
        int i14 = this.totalCount;
        boolean z14 = this.isLoading;
        boolean z15 = this.canLoadMore;
        String strE0 = CollectionsKt.m123302E0(this.filters, null, null, null, 0, null, new Function1() { // from class: hh2.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C32107e.m95054o((TravelerSortAndFilter.SortAndFilter) obj);
            }
        }, 31, null);
        String strE02 = CollectionsKt.m123302E0(this.sortSections, null, null, null, 0, null, new Function1() { // from class: hh2.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C32107e.m95055p((TravelerSortAndFilter.SortAndFilter) obj);
            }
        }, 31, null);
        ReviewsListQuery.ReviewsExpando fVar = this.expando;
        String strM197437a = fVar != null ? fVar.getCollapsedLabel() : null;
        ReviewsListQuery.ReviewsExpando fVar2 = this.expando;
        return "Reviews Count: " + size + AgentHeaderCreator.AGENT_DIVIDER + i14 + " -- isLoading: " + z14 + " -- Can Load More: " + z15 + " -- Filters: " + strE0 + " -- Sort: " + strE02 + " --Expando: CollapsedLabel=" + strM197437a + " ExpandedLabel=" + (fVar2 != null ? fVar2.getExpandedLabel() : null) + " --";
    }

    public C32107e(@NotNull List<ReviewItem> reviewsList, @NotNull List<TravelerSortAndFilter.SortAndFilter> filters, WriteReviewLink.WriteReviewLink writeReviewLink, ReviewFlag.ReviewFlag reviewFlag, int i14, @NotNull Set<String> removedReviewIds, @NotNull Set<String> upvotedReviewIds, boolean z14, @NotNull List<TravelerSortAndFilter.SortAndFilter> sortSections, ReviewsListQuery.ReviewsExpando fVar, boolean z15, TravelerSortAndFilter.SortAndFilter sortAndFilter, NoResultsMessageFragment noResultsMessageFragment, boolean z16, TravelerSortAndFilter.SortAndFilter sortAndFilter2) {
        Intrinsics.checkNotNullParameter(reviewsList, "reviewsList");
        Intrinsics.checkNotNullParameter(filters, "filters");
        Intrinsics.checkNotNullParameter(removedReviewIds, "removedReviewIds");
        Intrinsics.checkNotNullParameter(upvotedReviewIds, "upvotedReviewIds");
        Intrinsics.checkNotNullParameter(sortSections, "sortSections");
        this.reviewsList = reviewsList;
        this.filters = filters;
        this.writeReviewData = writeReviewLink;
        this.reportReviewData = reviewFlag;
        this.totalCount = i14;
        this.removedReviewIds = removedReviewIds;
        this.upvotedReviewIds = upvotedReviewIds;
        this.isLoading = z14;
        this.sortSections = sortSections;
        this.expando = fVar;
        this.filteredStateAndCannotLoadMore = z15;
        this.searchData = sortAndFilter;
        this.noResultsMessageFragment = noResultsMessageFragment;
        this.isNewlyLoadedReviewListEmpty = z16;
        this.popularMentionsData = sortAndFilter2;
        boolean z17 = false;
        this.canLoadMore = (reviewsList.size() >= i14 || z14 || z16 || z15 || reviewsList.size() < 10) ? false : true;
        if ((reviewsList.size() < i14 || z14) && !z16 && !z15 && reviewsList.size() >= 10) {
            z17 = true;
        }
        this.shouldShowFooter = z17;
    }

    public /* synthetic */ C32107e(List list, List list2, WriteReviewLink.WriteReviewLink writeReviewLink, ReviewFlag.ReviewFlag reviewFlag, int i14, Set set, Set set2, boolean z14, List list3, ReviewsListQuery.ReviewsExpando fVar, boolean z15, TravelerSortAndFilter.SortAndFilter sortAndFilter, NoResultsMessageFragment noResultsMessageFragment, boolean z16, TravelerSortAndFilter.SortAndFilter sortAndFilter2, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? C41063f.m123527n() : list, (i15 & 2) != 0 ? C41063f.m123527n() : list2, (i15 & 4) != 0 ? null : writeReviewLink, (i15 & 8) != 0 ? null : reviewFlag, (i15 & 16) != 0 ? 0 : i14, (i15 & 32) != 0 ? new LinkedHashSet() : set, (i15 & 64) != 0 ? new LinkedHashSet() : set2, (i15 & 128) != 0 ? true : z14, (i15 & 256) != 0 ? C41063f.m123527n() : list3, (i15 & 512) != 0 ? null : fVar, (i15 & 1024) != 0 ? false : z15, (i15 & 2048) != 0 ? null : sortAndFilter, (i15 & 4096) != 0 ? null : noResultsMessageFragment, (i15 & Segment.SIZE) == 0 ? z16 : false, (i15 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? null : sortAndFilter2);
    }
}
