package s00;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import l10.DateFragment;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchLocationRecentSearchFragment.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001:\u0007\u0017\u001f!\u001d\u001b\u0015\u0019B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m122960d2 = {"Ls00/l0;", "Lma/m0;", "Ls00/l0$a;", "dateRange", "Ls00/l0$c;", "item", "Ls00/l0$g;", "travelers", "<init>", "(Ls00/l0$a;Ls00/l0$c;Ls00/l0$g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ls00/l0$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ls00/l0$a;", "e", "Ls00/l0$c;", "b", "()Ls00/l0$c;", PhoneLaunchActivity.TAG, "Ls00/l0$g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ls00/l0$g;", "g", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s00.l0, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class SearchLocationRecentSearchFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final DateRange dateRange;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Item item;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Travelers travelers;

    /* compiled from: SearchLocationRecentSearchFragment.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Ls00/l0$a;", "", "Ls00/l0$f;", "start", "Ls00/l0$b;", "end", "<init>", "(Ls00/l0$f;Ls00/l0$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ls00/l0$f;", "b", "()Ls00/l0$f;", "Ls00/l0$b;", "()Ls00/l0$b;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s00.l0$a, reason: from toString */
    public static final /* data */ class DateRange {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Start start;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final End end;

        public DateRange(@NotNull Start start, @NotNull End end) {
            Intrinsics.checkNotNullParameter(start, "start");
            Intrinsics.checkNotNullParameter(end, "end");
            this.start = start;
            this.end = end;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final End getEnd() {
            return this.end;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Start getStart() {
            return this.start;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DateRange)) {
                return false;
            }
            DateRange dateRange = (DateRange) other;
            return Intrinsics.m123810e(this.start, dateRange.start) && Intrinsics.m123810e(this.end, dateRange.end);
        }

        public int hashCode() {
            return (this.start.hashCode() * 31) + this.end.hashCode();
        }

        @NotNull
        public String toString() {
            return "DateRange(start=" + this.start + ", end=" + this.end + ")";
        }
    }

    /* compiled from: SearchLocationRecentSearchFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls00/l0$b;", "", "", "__typename", "Ll10/e;", "dateFragment", "<init>", "(Ljava/lang/String;Ll10/e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ll10/e;", "()Ll10/e;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s00.l0$b, reason: from toString */
    public static final /* data */ class End {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DateFragment dateFragment;

        public End(@NotNull String __typename, @NotNull DateFragment dateFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(dateFragment, "dateFragment");
            this.__typename = __typename;
            this.dateFragment = dateFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DateFragment getDateFragment() {
            return this.dateFragment;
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
            if (!(other instanceof End)) {
                return false;
            }
            End end = (End) other;
            return Intrinsics.m123810e(this.__typename, end.__typename) && Intrinsics.m123810e(this.dateFragment, end.dateFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.dateFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "End(__typename=" + this.__typename + ", dateFragment=" + this.dateFragment + ")";
        }
    }

    /* compiled from: SearchLocationRecentSearchFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls00/l0$c;", "", "", "__typename", "Ls00/l;", "searchLocationBasicItemFragment", "<init>", "(Ljava/lang/String;Ls00/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls00/l;", "()Ls00/l;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s00.l0$c, reason: from toString */
    public static final /* data */ class Item {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SearchLocationBasicItemFragment searchLocationBasicItemFragment;

        public Item(@NotNull String __typename, @NotNull SearchLocationBasicItemFragment searchLocationBasicItemFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(searchLocationBasicItemFragment, "searchLocationBasicItemFragment");
            this.__typename = __typename;
            this.searchLocationBasicItemFragment = searchLocationBasicItemFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SearchLocationBasicItemFragment getSearchLocationBasicItemFragment() {
            return this.searchLocationBasicItemFragment;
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
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return Intrinsics.m123810e(this.__typename, item.__typename) && Intrinsics.m123810e(this.searchLocationBasicItemFragment, item.searchLocationBasicItemFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.searchLocationBasicItemFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Item(__typename=" + this.__typename + ", searchLocationBasicItemFragment=" + this.searchLocationBasicItemFragment + ")";
        }
    }

    /* compiled from: SearchLocationRecentSearchFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls00/l0$d;", "", "", "__typename", "Ls00/s;", "searchLocationBasicTravelersFragment", "<init>", "(Ljava/lang/String;Ls00/s;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls00/s;", "()Ls00/s;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s00.l0$d, reason: from toString */
    public static final /* data */ class OnSearchLocationBasicTravelers {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SearchLocationBasicTravelersFragment searchLocationBasicTravelersFragment;

        public OnSearchLocationBasicTravelers(@NotNull String __typename, @NotNull SearchLocationBasicTravelersFragment searchLocationBasicTravelersFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(searchLocationBasicTravelersFragment, "searchLocationBasicTravelersFragment");
            this.__typename = __typename;
            this.searchLocationBasicTravelersFragment = searchLocationBasicTravelersFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SearchLocationBasicTravelersFragment getSearchLocationBasicTravelersFragment() {
            return this.searchLocationBasicTravelersFragment;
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
            if (!(other instanceof OnSearchLocationBasicTravelers)) {
                return false;
            }
            OnSearchLocationBasicTravelers onSearchLocationBasicTravelers = (OnSearchLocationBasicTravelers) other;
            return Intrinsics.m123810e(this.__typename, onSearchLocationBasicTravelers.__typename) && Intrinsics.m123810e(this.searchLocationBasicTravelersFragment, onSearchLocationBasicTravelers.searchLocationBasicTravelersFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.searchLocationBasicTravelersFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnSearchLocationBasicTravelers(__typename=" + this.__typename + ", searchLocationBasicTravelersFragment=" + this.searchLocationBasicTravelersFragment + ")";
        }
    }

    /* compiled from: SearchLocationRecentSearchFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls00/l0$e;", "", "", "__typename", "Ls00/w0;", "searchLocationTravelersByRoomFragment", "<init>", "(Ljava/lang/String;Ls00/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls00/w0;", "()Ls00/w0;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s00.l0$e, reason: from toString */
    public static final /* data */ class OnSearchLocationTravelersByRoom {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SearchLocationTravelersByRoomFragment searchLocationTravelersByRoomFragment;

        public OnSearchLocationTravelersByRoom(@NotNull String __typename, @NotNull SearchLocationTravelersByRoomFragment searchLocationTravelersByRoomFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(searchLocationTravelersByRoomFragment, "searchLocationTravelersByRoomFragment");
            this.__typename = __typename;
            this.searchLocationTravelersByRoomFragment = searchLocationTravelersByRoomFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SearchLocationTravelersByRoomFragment getSearchLocationTravelersByRoomFragment() {
            return this.searchLocationTravelersByRoomFragment;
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
            if (!(other instanceof OnSearchLocationTravelersByRoom)) {
                return false;
            }
            OnSearchLocationTravelersByRoom onSearchLocationTravelersByRoom = (OnSearchLocationTravelersByRoom) other;
            return Intrinsics.m123810e(this.__typename, onSearchLocationTravelersByRoom.__typename) && Intrinsics.m123810e(this.searchLocationTravelersByRoomFragment, onSearchLocationTravelersByRoom.searchLocationTravelersByRoomFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.searchLocationTravelersByRoomFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnSearchLocationTravelersByRoom(__typename=" + this.__typename + ", searchLocationTravelersByRoomFragment=" + this.searchLocationTravelersByRoomFragment + ")";
        }
    }

    /* compiled from: SearchLocationRecentSearchFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls00/l0$f;", "", "", "__typename", "Ll10/e;", "dateFragment", "<init>", "(Ljava/lang/String;Ll10/e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ll10/e;", "()Ll10/e;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s00.l0$f, reason: from toString */
    public static final /* data */ class Start {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DateFragment dateFragment;

        public Start(@NotNull String __typename, @NotNull DateFragment dateFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(dateFragment, "dateFragment");
            this.__typename = __typename;
            this.dateFragment = dateFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DateFragment getDateFragment() {
            return this.dateFragment;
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
            if (!(other instanceof Start)) {
                return false;
            }
            Start start = (Start) other;
            return Intrinsics.m123810e(this.__typename, start.__typename) && Intrinsics.m123810e(this.dateFragment, start.dateFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.dateFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Start(__typename=" + this.__typename + ", dateFragment=" + this.dateFragment + ")";
        }
    }

    /* compiled from: SearchLocationRecentSearchFragment.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Ls00/l0$g;", "", "", "__typename", "Ls00/l0$d;", "onSearchLocationBasicTravelers", "Ls00/l0$e;", "onSearchLocationTravelersByRoom", "<init>", "(Ljava/lang/String;Ls00/l0$d;Ls00/l0$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ls00/l0$d;", "()Ls00/l0$d;", "Ls00/l0$e;", "()Ls00/l0$e;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s00.l0$g, reason: from toString */
    public static final /* data */ class Travelers {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnSearchLocationBasicTravelers onSearchLocationBasicTravelers;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnSearchLocationTravelersByRoom onSearchLocationTravelersByRoom;

        public Travelers(@NotNull String __typename, OnSearchLocationBasicTravelers onSearchLocationBasicTravelers, OnSearchLocationTravelersByRoom onSearchLocationTravelersByRoom) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onSearchLocationBasicTravelers = onSearchLocationBasicTravelers;
            this.onSearchLocationTravelersByRoom = onSearchLocationTravelersByRoom;
        }

        /* renamed from: a, reason: from getter */
        public final OnSearchLocationBasicTravelers getOnSearchLocationBasicTravelers() {
            return this.onSearchLocationBasicTravelers;
        }

        /* renamed from: b, reason: from getter */
        public final OnSearchLocationTravelersByRoom getOnSearchLocationTravelersByRoom() {
            return this.onSearchLocationTravelersByRoom;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Travelers)) {
                return false;
            }
            Travelers travelers = (Travelers) other;
            return Intrinsics.m123810e(this.__typename, travelers.__typename) && Intrinsics.m123810e(this.onSearchLocationBasicTravelers, travelers.onSearchLocationBasicTravelers) && Intrinsics.m123810e(this.onSearchLocationTravelersByRoom, travelers.onSearchLocationTravelersByRoom);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnSearchLocationBasicTravelers onSearchLocationBasicTravelers = this.onSearchLocationBasicTravelers;
            int iHashCode2 = (iHashCode + (onSearchLocationBasicTravelers == null ? 0 : onSearchLocationBasicTravelers.hashCode())) * 31;
            OnSearchLocationTravelersByRoom onSearchLocationTravelersByRoom = this.onSearchLocationTravelersByRoom;
            return iHashCode2 + (onSearchLocationTravelersByRoom != null ? onSearchLocationTravelersByRoom.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Travelers(__typename=" + this.__typename + ", onSearchLocationBasicTravelers=" + this.onSearchLocationBasicTravelers + ", onSearchLocationTravelersByRoom=" + this.onSearchLocationTravelersByRoom + ")";
        }
    }

    public SearchLocationRecentSearchFragment(DateRange dateRange, @NotNull Item item, Travelers travelers) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.dateRange = dateRange;
        this.item = item;
        this.travelers = travelers;
    }

    /* renamed from: a, reason: from getter */
    public final DateRange getDateRange() {
        return this.dateRange;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Item getItem() {
        return this.item;
    }

    /* renamed from: c, reason: from getter */
    public final Travelers getTravelers() {
        return this.travelers;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchLocationRecentSearchFragment)) {
            return false;
        }
        SearchLocationRecentSearchFragment searchLocationRecentSearchFragment = (SearchLocationRecentSearchFragment) other;
        return Intrinsics.m123810e(this.dateRange, searchLocationRecentSearchFragment.dateRange) && Intrinsics.m123810e(this.item, searchLocationRecentSearchFragment.item) && Intrinsics.m123810e(this.travelers, searchLocationRecentSearchFragment.travelers);
    }

    public int hashCode() {
        DateRange dateRange = this.dateRange;
        int iHashCode = (((dateRange == null ? 0 : dateRange.hashCode()) * 31) + this.item.hashCode()) * 31;
        Travelers travelers = this.travelers;
        return iHashCode + (travelers != null ? travelers.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SearchLocationRecentSearchFragment(dateRange=" + this.dateRange + ", item=" + this.item + ", travelers=" + this.travelers + ")";
    }
}
