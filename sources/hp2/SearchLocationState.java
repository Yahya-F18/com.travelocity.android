package hp2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import gp2.DebounceInfo;
import gp2.SearchLocationCriteriaInputInternal;
import gp2.SearchLocationDeleteRecentSearchMutationCriteria;
import java.util.List;
import kotlin.Metadata;
import kotlin.SearchLocationItemsGroup;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchLocationState.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0019\b\u0081\b\u0018\u00002\u00020\u0001BY\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011Jb\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eHÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u0015R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u001d\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b+\u0010-\u001a\u0004\b#\u0010.¨\u0006/"}, m122960d2 = {"Lhp2/b;", "", "Lgp2/c;", "searchLocationCriteriaInput", "", "Lfp2/e0;", "searchLocationItemsList", "", "inputValue", "", "isGoogle", "defaultItems", "Lgp2/e;", "searchLocationDeleteRecentSearchMutationCriteria", "Lgp2/a;", "debounceInfo", "<init>", "(Lgp2/c;Ljava/util/List;Ljava/lang/String;ZLjava/util/List;Lgp2/e;Lgp2/a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lgp2/c;Ljava/util/List;Ljava/lang/String;ZLjava/util/List;Lgp2/e;Lgp2/a;)Lhp2/b;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lgp2/c;", PhoneLaunchActivity.TAG, "()Lgp2/c;", "b", "Ljava/util/List;", "h", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "e", "d", "Z", "i", "()Z", "Lgp2/e;", "g", "()Lgp2/e;", "Lgp2/a;", "()Lgp2/a;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hp2.b, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class SearchLocationState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final SearchLocationCriteriaInputInternal searchLocationCriteriaInput;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<SearchLocationItemsGroup> searchLocationItemsList;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String inputValue;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean isGoogle;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<SearchLocationItemsGroup> defaultItems;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final SearchLocationDeleteRecentSearchMutationCriteria searchLocationDeleteRecentSearchMutationCriteria;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final DebounceInfo debounceInfo;

    public SearchLocationState() {
        this(null, null, null, false, null, null, null, 127, null);
    }

    /* renamed from: b */
    public static /* synthetic */ SearchLocationState m96884b(SearchLocationState searchLocationState, SearchLocationCriteriaInputInternal searchLocationCriteriaInputInternal, List list, String str, boolean z14, List list2, SearchLocationDeleteRecentSearchMutationCriteria searchLocationDeleteRecentSearchMutationCriteria, DebounceInfo debounceInfo, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            searchLocationCriteriaInputInternal = searchLocationState.searchLocationCriteriaInput;
        }
        if ((i14 & 2) != 0) {
            list = searchLocationState.searchLocationItemsList;
        }
        if ((i14 & 4) != 0) {
            str = searchLocationState.inputValue;
        }
        if ((i14 & 8) != 0) {
            z14 = searchLocationState.isGoogle;
        }
        if ((i14 & 16) != 0) {
            list2 = searchLocationState.defaultItems;
        }
        if ((i14 & 32) != 0) {
            searchLocationDeleteRecentSearchMutationCriteria = searchLocationState.searchLocationDeleteRecentSearchMutationCriteria;
        }
        if ((i14 & 64) != 0) {
            debounceInfo = searchLocationState.debounceInfo;
        }
        SearchLocationDeleteRecentSearchMutationCriteria searchLocationDeleteRecentSearchMutationCriteria2 = searchLocationDeleteRecentSearchMutationCriteria;
        DebounceInfo debounceInfo2 = debounceInfo;
        List list3 = list2;
        String str2 = str;
        return searchLocationState.m96885a(searchLocationCriteriaInputInternal, list, str2, z14, list3, searchLocationDeleteRecentSearchMutationCriteria2, debounceInfo2);
    }

    @NotNull
    /* renamed from: a */
    public final SearchLocationState m96885a(@NotNull SearchLocationCriteriaInputInternal searchLocationCriteriaInput, @NotNull List<SearchLocationItemsGroup> searchLocationItemsList, @NotNull String inputValue, boolean isGoogle, @NotNull List<SearchLocationItemsGroup> defaultItems, @NotNull SearchLocationDeleteRecentSearchMutationCriteria searchLocationDeleteRecentSearchMutationCriteria, @NotNull DebounceInfo debounceInfo) {
        Intrinsics.checkNotNullParameter(searchLocationCriteriaInput, "searchLocationCriteriaInput");
        Intrinsics.checkNotNullParameter(searchLocationItemsList, "searchLocationItemsList");
        Intrinsics.checkNotNullParameter(inputValue, "inputValue");
        Intrinsics.checkNotNullParameter(defaultItems, "defaultItems");
        Intrinsics.checkNotNullParameter(searchLocationDeleteRecentSearchMutationCriteria, "searchLocationDeleteRecentSearchMutationCriteria");
        Intrinsics.checkNotNullParameter(debounceInfo, "debounceInfo");
        return new SearchLocationState(searchLocationCriteriaInput, searchLocationItemsList, inputValue, isGoogle, defaultItems, searchLocationDeleteRecentSearchMutationCriteria, debounceInfo);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final DebounceInfo getDebounceInfo() {
        return this.debounceInfo;
    }

    @NotNull
    /* renamed from: d */
    public final List<SearchLocationItemsGroup> m96887d() {
        return this.defaultItems;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getInputValue() {
        return this.inputValue;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchLocationState)) {
            return false;
        }
        SearchLocationState searchLocationState = (SearchLocationState) other;
        return Intrinsics.m123810e(this.searchLocationCriteriaInput, searchLocationState.searchLocationCriteriaInput) && Intrinsics.m123810e(this.searchLocationItemsList, searchLocationState.searchLocationItemsList) && Intrinsics.m123810e(this.inputValue, searchLocationState.inputValue) && this.isGoogle == searchLocationState.isGoogle && Intrinsics.m123810e(this.defaultItems, searchLocationState.defaultItems) && Intrinsics.m123810e(this.searchLocationDeleteRecentSearchMutationCriteria, searchLocationState.searchLocationDeleteRecentSearchMutationCriteria) && Intrinsics.m123810e(this.debounceInfo, searchLocationState.debounceInfo);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final SearchLocationCriteriaInputInternal getSearchLocationCriteriaInput() {
        return this.searchLocationCriteriaInput;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final SearchLocationDeleteRecentSearchMutationCriteria getSearchLocationDeleteRecentSearchMutationCriteria() {
        return this.searchLocationDeleteRecentSearchMutationCriteria;
    }

    @NotNull
    /* renamed from: h */
    public final List<SearchLocationItemsGroup> m96891h() {
        return this.searchLocationItemsList;
    }

    public int hashCode() {
        return (((((((((((this.searchLocationCriteriaInput.hashCode() * 31) + this.searchLocationItemsList.hashCode()) * 31) + this.inputValue.hashCode()) * 31) + Boolean.hashCode(this.isGoogle)) * 31) + this.defaultItems.hashCode()) * 31) + this.searchLocationDeleteRecentSearchMutationCriteria.hashCode()) * 31) + this.debounceInfo.hashCode();
    }

    /* renamed from: i, reason: from getter */
    public final boolean getIsGoogle() {
        return this.isGoogle;
    }

    @NotNull
    public String toString() {
        return "SearchLocationState(searchLocationCriteriaInput=" + this.searchLocationCriteriaInput + ", searchLocationItemsList=" + this.searchLocationItemsList + ", inputValue=" + this.inputValue + ", isGoogle=" + this.isGoogle + ", defaultItems=" + this.defaultItems + ", searchLocationDeleteRecentSearchMutationCriteria=" + this.searchLocationDeleteRecentSearchMutationCriteria + ", debounceInfo=" + this.debounceInfo + ")";
    }

    public SearchLocationState(@NotNull SearchLocationCriteriaInputInternal searchLocationCriteriaInput, @NotNull List<SearchLocationItemsGroup> searchLocationItemsList, @NotNull String inputValue, boolean z14, @NotNull List<SearchLocationItemsGroup> defaultItems, @NotNull SearchLocationDeleteRecentSearchMutationCriteria searchLocationDeleteRecentSearchMutationCriteria, @NotNull DebounceInfo debounceInfo) {
        Intrinsics.checkNotNullParameter(searchLocationCriteriaInput, "searchLocationCriteriaInput");
        Intrinsics.checkNotNullParameter(searchLocationItemsList, "searchLocationItemsList");
        Intrinsics.checkNotNullParameter(inputValue, "inputValue");
        Intrinsics.checkNotNullParameter(defaultItems, "defaultItems");
        Intrinsics.checkNotNullParameter(searchLocationDeleteRecentSearchMutationCriteria, "searchLocationDeleteRecentSearchMutationCriteria");
        Intrinsics.checkNotNullParameter(debounceInfo, "debounceInfo");
        this.searchLocationCriteriaInput = searchLocationCriteriaInput;
        this.searchLocationItemsList = searchLocationItemsList;
        this.inputValue = inputValue;
        this.isGoogle = z14;
        this.defaultItems = defaultItems;
        this.searchLocationDeleteRecentSearchMutationCriteria = searchLocationDeleteRecentSearchMutationCriteria;
        this.debounceInfo = debounceInfo;
    }

    public /* synthetic */ SearchLocationState(SearchLocationCriteriaInputInternal searchLocationCriteriaInputInternal, List list, String str, boolean z14, List list2, SearchLocationDeleteRecentSearchMutationCriteria searchLocationDeleteRecentSearchMutationCriteria, DebounceInfo debounceInfo, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? new SearchLocationCriteriaInputInternal(null, null, null, "", null, "", 23, null) : searchLocationCriteriaInputInternal, (i14 & 2) != 0 ? C41063f.m123527n() : list, (i14 & 4) != 0 ? "" : str, (i14 & 8) != 0 ? false : z14, (i14 & 16) != 0 ? C41063f.m123527n() : list2, (i14 & 32) != 0 ? new SearchLocationDeleteRecentSearchMutationCriteria(null, "", null, null, 13, null) : searchLocationDeleteRecentSearchMutationCriteria, (i14 & 64) != 0 ? new DebounceInfo(false, false, 0L, 7, null) : debounceInfo);
    }
}
