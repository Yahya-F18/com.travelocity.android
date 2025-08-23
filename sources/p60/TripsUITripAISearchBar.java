package p60;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.search.utils.Key;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUITripAISearchBar.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u0018\u001c B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Lp60/z3;", "Lma/m0;", "Lp60/z3$a;", "searchButton", "Lp60/z3$b;", Key.SEARCH_INPUT, "", "Lp60/z3$c;", "suggestionPills", "<init>", "(Lp60/z3$a;Lp60/z3$b;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lp60/z3$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lp60/z3$a;", "e", "Lp60/z3$b;", "b", "()Lp60/z3$b;", PhoneLaunchActivity.TAG, "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p60.z3, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUITripAISearchBar implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final SearchButton searchButton;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final SearchInput searchInput;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<SuggestionPill> suggestionPills;

    /* compiled from: TripsUITripAISearchBar.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lp60/z3$a;", "", "", "__typename", "Lp60/a4;", "tripsUITripAISearchBarButton", "<init>", "(Ljava/lang/String;Lp60/a4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lp60/a4;", "()Lp60/a4;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: p60.z3$a, reason: from toString */
    public static final /* data */ class SearchButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUITripAISearchBarButton tripsUITripAISearchBarButton;

        public SearchButton(@NotNull String __typename, @NotNull TripsUITripAISearchBarButton tripsUITripAISearchBarButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUITripAISearchBarButton, "tripsUITripAISearchBarButton");
            this.__typename = __typename;
            this.tripsUITripAISearchBarButton = tripsUITripAISearchBarButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUITripAISearchBarButton getTripsUITripAISearchBarButton() {
            return this.tripsUITripAISearchBarButton;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SearchButton)) {
                return false;
            }
            SearchButton searchButton = (SearchButton) other;
            return Intrinsics.m123810e(this.__typename, searchButton.__typename) && Intrinsics.m123810e(this.tripsUITripAISearchBarButton, searchButton.tripsUITripAISearchBarButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUITripAISearchBarButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "SearchButton(__typename=" + this.__typename + ", tripsUITripAISearchBarButton=" + this.tripsUITripAISearchBarButton + ")";
        }
    }

    /* compiled from: TripsUITripAISearchBar.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lp60/z3$b;", "", "", "__typename", "Lp60/v3;", "tripsUITextInputField", "<init>", "(Ljava/lang/String;Lp60/v3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lp60/v3;", "()Lp60/v3;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: p60.z3$b, reason: from toString */
    public static final /* data */ class SearchInput {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUITextInputField tripsUITextInputField;

        public SearchInput(@NotNull String __typename, @NotNull TripsUITextInputField tripsUITextInputField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUITextInputField, "tripsUITextInputField");
            this.__typename = __typename;
            this.tripsUITextInputField = tripsUITextInputField;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUITextInputField getTripsUITextInputField() {
            return this.tripsUITextInputField;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SearchInput)) {
                return false;
            }
            SearchInput searchInput = (SearchInput) other;
            return Intrinsics.m123810e(this.__typename, searchInput.__typename) && Intrinsics.m123810e(this.tripsUITextInputField, searchInput.tripsUITextInputField);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUITextInputField.hashCode();
        }

        @NotNull
        public String toString() {
            return "SearchInput(__typename=" + this.__typename + ", tripsUITextInputField=" + this.tripsUITextInputField + ")";
        }
    }

    /* compiled from: TripsUITripAISearchBar.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lp60/z3$c;", "", "", "__typename", "Lp60/r2;", "tripsUIPill", "<init>", "(Ljava/lang/String;Lp60/r2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lp60/r2;", "()Lp60/r2;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: p60.z3$c, reason: from toString */
    public static final /* data */ class SuggestionPill {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIPill tripsUIPill;

        public SuggestionPill(@NotNull String __typename, @NotNull TripsUIPill tripsUIPill) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIPill, "tripsUIPill");
            this.__typename = __typename;
            this.tripsUIPill = tripsUIPill;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIPill getTripsUIPill() {
            return this.tripsUIPill;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SuggestionPill)) {
                return false;
            }
            SuggestionPill suggestionPill = (SuggestionPill) other;
            return Intrinsics.m123810e(this.__typename, suggestionPill.__typename) && Intrinsics.m123810e(this.tripsUIPill, suggestionPill.tripsUIPill);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIPill.hashCode();
        }

        @NotNull
        public String toString() {
            return "SuggestionPill(__typename=" + this.__typename + ", tripsUIPill=" + this.tripsUIPill + ")";
        }
    }

    public TripsUITripAISearchBar(@NotNull SearchButton searchButton, @NotNull SearchInput searchInput, List<SuggestionPill> list) {
        Intrinsics.checkNotNullParameter(searchButton, "searchButton");
        Intrinsics.checkNotNullParameter(searchInput, "searchInput");
        this.searchButton = searchButton;
        this.searchInput = searchInput;
        this.suggestionPills = list;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final SearchButton getSearchButton() {
        return this.searchButton;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final SearchInput getSearchInput() {
        return this.searchInput;
    }

    /* renamed from: c */
    public final List<SuggestionPill> m186529c() {
        return this.suggestionPills;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUITripAISearchBar)) {
            return false;
        }
        TripsUITripAISearchBar tripsUITripAISearchBar = (TripsUITripAISearchBar) other;
        return Intrinsics.m123810e(this.searchButton, tripsUITripAISearchBar.searchButton) && Intrinsics.m123810e(this.searchInput, tripsUITripAISearchBar.searchInput) && Intrinsics.m123810e(this.suggestionPills, tripsUITripAISearchBar.suggestionPills);
    }

    public int hashCode() {
        int iHashCode = ((this.searchButton.hashCode() * 31) + this.searchInput.hashCode()) * 31;
        List<SuggestionPill> list = this.suggestionPills;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "TripsUITripAISearchBar(searchButton=" + this.searchButton + ", searchInput=" + this.searchInput + ", suggestionPills=" + this.suggestionPills + ")";
    }
}
