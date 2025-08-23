package s00;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchLocationItemFragment.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u0018\u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"Ls00/z;", "Lma/m0;", "", "__typename", "Ls00/l;", "searchLocationBasicItemFragment", "Ls00/h0;", "searchLocationItemWithSubItemsFragment", "Ls00/l0;", "searchLocationRecentSearchFragment", "Ls00/b0;", "searchLocationItemWithLinkFragment", "<init>", "(Ljava/lang/String;Ls00/l;Ls00/h0;Ls00/l0;Ls00/b0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Ls00/l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ls00/l;", PhoneLaunchActivity.TAG, "Ls00/h0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ls00/h0;", "g", "Ls00/l0;", "()Ls00/l0;", "h", "Ls00/b0;", "b", "()Ls00/b0;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s00.z, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class SearchLocationItemFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final SearchLocationBasicItemFragment searchLocationBasicItemFragment;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final SearchLocationItemWithSubItemsFragment searchLocationItemWithSubItemsFragment;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final SearchLocationRecentSearchFragment searchLocationRecentSearchFragment;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final SearchLocationItemWithLinkFragment searchLocationItemWithLinkFragment;

    public SearchLocationItemFragment(@NotNull String __typename, SearchLocationBasicItemFragment searchLocationBasicItemFragment, SearchLocationItemWithSubItemsFragment searchLocationItemWithSubItemsFragment, SearchLocationRecentSearchFragment searchLocationRecentSearchFragment, SearchLocationItemWithLinkFragment searchLocationItemWithLinkFragment) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.searchLocationBasicItemFragment = searchLocationBasicItemFragment;
        this.searchLocationItemWithSubItemsFragment = searchLocationItemWithSubItemsFragment;
        this.searchLocationRecentSearchFragment = searchLocationRecentSearchFragment;
        this.searchLocationItemWithLinkFragment = searchLocationItemWithLinkFragment;
    }

    /* renamed from: a, reason: from getter */
    public final SearchLocationBasicItemFragment getSearchLocationBasicItemFragment() {
        return this.searchLocationBasicItemFragment;
    }

    /* renamed from: b, reason: from getter */
    public final SearchLocationItemWithLinkFragment getSearchLocationItemWithLinkFragment() {
        return this.searchLocationItemWithLinkFragment;
    }

    /* renamed from: c, reason: from getter */
    public final SearchLocationItemWithSubItemsFragment getSearchLocationItemWithSubItemsFragment() {
        return this.searchLocationItemWithSubItemsFragment;
    }

    /* renamed from: d, reason: from getter */
    public final SearchLocationRecentSearchFragment getSearchLocationRecentSearchFragment() {
        return this.searchLocationRecentSearchFragment;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchLocationItemFragment)) {
            return false;
        }
        SearchLocationItemFragment searchLocationItemFragment = (SearchLocationItemFragment) other;
        return Intrinsics.m123810e(this.__typename, searchLocationItemFragment.__typename) && Intrinsics.m123810e(this.searchLocationBasicItemFragment, searchLocationItemFragment.searchLocationBasicItemFragment) && Intrinsics.m123810e(this.searchLocationItemWithSubItemsFragment, searchLocationItemFragment.searchLocationItemWithSubItemsFragment) && Intrinsics.m123810e(this.searchLocationRecentSearchFragment, searchLocationItemFragment.searchLocationRecentSearchFragment) && Intrinsics.m123810e(this.searchLocationItemWithLinkFragment, searchLocationItemFragment.searchLocationItemWithLinkFragment);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        SearchLocationBasicItemFragment searchLocationBasicItemFragment = this.searchLocationBasicItemFragment;
        int iHashCode2 = (iHashCode + (searchLocationBasicItemFragment == null ? 0 : searchLocationBasicItemFragment.hashCode())) * 31;
        SearchLocationItemWithSubItemsFragment searchLocationItemWithSubItemsFragment = this.searchLocationItemWithSubItemsFragment;
        int iHashCode3 = (iHashCode2 + (searchLocationItemWithSubItemsFragment == null ? 0 : searchLocationItemWithSubItemsFragment.hashCode())) * 31;
        SearchLocationRecentSearchFragment searchLocationRecentSearchFragment = this.searchLocationRecentSearchFragment;
        int iHashCode4 = (iHashCode3 + (searchLocationRecentSearchFragment == null ? 0 : searchLocationRecentSearchFragment.hashCode())) * 31;
        SearchLocationItemWithLinkFragment searchLocationItemWithLinkFragment = this.searchLocationItemWithLinkFragment;
        return iHashCode4 + (searchLocationItemWithLinkFragment != null ? searchLocationItemWithLinkFragment.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SearchLocationItemFragment(__typename=" + this.__typename + ", searchLocationBasicItemFragment=" + this.searchLocationBasicItemFragment + ", searchLocationItemWithSubItemsFragment=" + this.searchLocationItemWithSubItemsFragment + ", searchLocationRecentSearchFragment=" + this.searchLocationRecentSearchFragment + ", searchLocationItemWithLinkFragment=" + this.searchLocationItemWithLinkFragment + ")";
    }
}
