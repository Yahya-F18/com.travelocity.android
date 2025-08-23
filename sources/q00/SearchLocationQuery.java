package q00;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.SearchLocationCriteriaInput;
import md0.q83;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;
import r00.C63513i;
import r00.C63517m;
import s00.SearchLocationItemFragment;
import s00.SearchLocationResultsAnalyticsFragment;
import u00.C74605c;

/* compiled from: SearchLocationQuery.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0006+,-.%(B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*¨\u0006/"}, m122960d2 = {"Lq00/c;", "Lma/y0;", "Lq00/c$c;", "Lmd0/u40;", "context", "Lmd0/g83;", "searchLocationCriteria", "<init>", "(Lmd0/u40;Lmd0/g83;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/g83;", "()Lmd0/g83;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "e", "d", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q00.c, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class SearchLocationQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f245476d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final SearchLocationCriteriaInput searchLocationCriteria;

    /* compiled from: SearchLocationQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lq00/c$a;", "", "", "__typename", "Ls00/u0;", "searchLocationResultsAnalyticsFragment", "<init>", "(Ljava/lang/String;Ls00/u0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls00/u0;", "()Ls00/u0;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q00.c$a, reason: from toString */
    public static final /* data */ class AnalyticsInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SearchLocationResultsAnalyticsFragment searchLocationResultsAnalyticsFragment;

        public AnalyticsInfo(@NotNull String __typename, @NotNull SearchLocationResultsAnalyticsFragment searchLocationResultsAnalyticsFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(searchLocationResultsAnalyticsFragment, "searchLocationResultsAnalyticsFragment");
            this.__typename = __typename;
            this.searchLocationResultsAnalyticsFragment = searchLocationResultsAnalyticsFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SearchLocationResultsAnalyticsFragment getSearchLocationResultsAnalyticsFragment() {
            return this.searchLocationResultsAnalyticsFragment;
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
            if (!(other instanceof AnalyticsInfo)) {
                return false;
            }
            AnalyticsInfo analyticsInfo = (AnalyticsInfo) other;
            return Intrinsics.m123810e(this.__typename, analyticsInfo.__typename) && Intrinsics.m123810e(this.searchLocationResultsAnalyticsFragment, analyticsInfo.searchLocationResultsAnalyticsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.searchLocationResultsAnalyticsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "AnalyticsInfo(__typename=" + this.__typename + ", searchLocationResultsAnalyticsFragment=" + this.searchLocationResultsAnalyticsFragment + ")";
        }
    }

    /* compiled from: SearchLocationQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lq00/c$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q00.c$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m192550a() {
            return "query SearchLocationQuery($context: ContextInput!, $searchLocationCriteria: SearchLocationCriteriaInput!) { searchLocation(context: $context, searchLocationCriteria: $searchLocationCriteria) { poweredBy itemsGroups { title items { __typename ...SearchLocationItemFragment } } analyticsInfo { __typename ...SearchLocationResultsAnalyticsFragment } } }  fragment BasicIconFragment on Icon { id title token description size }  fragment BasicImageFragment on Image { url description aspectRatio }  fragment SearchLocationGraphicFragment on SearchLocationGraphic { __typename ...BasicIconFragment ...BasicImageFragment }  fragment SearchLocationButtonFragment on SearchLocationButton { text accessibilityText icon { __typename ...BasicIconFragment } }  fragment SearchLocationBasicItemFragment on SearchLocationBasicItem { airportCode coordinates { latitude longitude } geoType graphic { __typename ...SearchLocationGraphicFragment } itemAccessibilityText analyticsInfo { category relation sourceName } impressionAnalytics { referrerId linkName } primaryText propertyId regionId locationFullName secondaryText remove { __typename ...SearchLocationButtonFragment } }  fragment SearchLocationItemWithSubItemsFragment on SearchLocationItemWithSubItems { item { __typename ...SearchLocationBasicItemFragment } subItems { __typename ...SearchLocationBasicItemFragment } }  fragment DateFragment on Date { day month year }  fragment SearchLocationBasicTravelersFragment on SearchLocationBasicTravelers { adults childrenAges pets }  fragment SearchLocationTravelersByRoomFragment on SearchLocationTravelersByRoom { rooms { __typename ...SearchLocationBasicTravelersFragment } }  fragment SearchLocationRecentSearchFragment on SearchLocationRecentSearch { dateRange { start { __typename ...DateFragment } end { __typename ...DateFragment } } item { __typename ...SearchLocationBasicItemFragment } travelers { __typename ... on SearchLocationBasicTravelers { __typename ...SearchLocationBasicTravelersFragment } ... on SearchLocationTravelersByRoom { __typename ...SearchLocationTravelersByRoomFragment } } }  fragment clientSideIncludeUISPrimeAnalytics on ClientSideAnalytics { eventType linkName referrerId urls uisPrimeMessages { messageContent schemaName } }  fragment SearchLocationItemWithLinkFragment on SearchLocationItemWithLink { item { __typename ...SearchLocationBasicItemFragment } link { accessibility resource { value } analytics { __typename ...clientSideIncludeUISPrimeAnalytics } target useRelativePath } }  fragment SearchLocationItemFragment on SearchLocationItem { __typename ...SearchLocationBasicItemFragment ...SearchLocationItemWithSubItemsFragment ...SearchLocationRecentSearchFragment ...SearchLocationItemWithLinkFragment }  fragment SearchLocationResultsAnalyticsFragment on SearchLocationResultsAnalytics { recommendationId resultId }";
        }

        public Companion() {
        }
    }

    /* compiled from: SearchLocationQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lq00/c$c;", "Lma/y0$a;", "Lq00/c$f;", "searchLocation", "<init>", "(Lq00/c$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lq00/c$f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lq00/c$f;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q00.c$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final SearchLocation searchLocation;

        public Data(SearchLocation searchLocation) {
            this.searchLocation = searchLocation;
        }

        /* renamed from: a, reason: from getter */
        public final SearchLocation getSearchLocation() {
            return this.searchLocation;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.searchLocation, ((Data) other).searchLocation);
        }

        public int hashCode() {
            SearchLocation searchLocation = this.searchLocation;
            if (searchLocation == null) {
                return 0;
            }
            return searchLocation.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(searchLocation=" + this.searchLocation + ")";
        }
    }

    /* compiled from: SearchLocationQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lq00/c$d;", "", "", "__typename", "Ls00/z;", "searchLocationItemFragment", "<init>", "(Ljava/lang/String;Ls00/z;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls00/z;", "()Ls00/z;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q00.c$d, reason: from toString */
    public static final /* data */ class Item {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SearchLocationItemFragment searchLocationItemFragment;

        public Item(@NotNull String __typename, @NotNull SearchLocationItemFragment searchLocationItemFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(searchLocationItemFragment, "searchLocationItemFragment");
            this.__typename = __typename;
            this.searchLocationItemFragment = searchLocationItemFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SearchLocationItemFragment getSearchLocationItemFragment() {
            return this.searchLocationItemFragment;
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
            return Intrinsics.m123810e(this.__typename, item.__typename) && Intrinsics.m123810e(this.searchLocationItemFragment, item.searchLocationItemFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.searchLocationItemFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Item(__typename=" + this.__typename + ", searchLocationItemFragment=" + this.searchLocationItemFragment + ")";
        }
    }

    /* compiled from: SearchLocationQuery.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lq00/c$e;", "", "", "title", "", "Lq00/c$d;", "items", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/util/List;", "()Ljava/util/List;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q00.c$e, reason: from toString */
    public static final /* data */ class ItemsGroup {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Item> items;

        public ItemsGroup(String str, @NotNull List<Item> items) {
            Intrinsics.checkNotNullParameter(items, "items");
            this.title = str;
            this.items = items;
        }

        @NotNull
        /* renamed from: a */
        public final List<Item> m192554a() {
            return this.items;
        }

        /* renamed from: b, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ItemsGroup)) {
                return false;
            }
            ItemsGroup itemsGroup = (ItemsGroup) other;
            return Intrinsics.m123810e(this.title, itemsGroup.title) && Intrinsics.m123810e(this.items, itemsGroup.items);
        }

        public int hashCode() {
            String str = this.title;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.items.hashCode();
        }

        @NotNull
        public String toString() {
            return "ItemsGroup(title=" + this.title + ", items=" + this.items + ")";
        }
    }

    /* compiled from: SearchLocationQuery.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ4\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 ¨\u0006!"}, m122960d2 = {"Lq00/c$f;", "", "Lmd0/q83;", "poweredBy", "", "Lq00/c$e;", "itemsGroups", "Lq00/c$a;", "analyticsInfo", "<init>", "(Lmd0/q83;Ljava/util/List;Lq00/c$a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/q83;Ljava/util/List;Lq00/c$a;)Lq00/c$f;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmd0/q83;", "e", "()Lmd0/q83;", "b", "Ljava/util/List;", "d", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lq00/c$a;", "()Lq00/c$a;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q00.c$f, reason: from toString */
    public static final /* data */ class SearchLocation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final q83 poweredBy;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<ItemsGroup> itemsGroups;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final AnalyticsInfo analyticsInfo;

        public SearchLocation(@NotNull q83 poweredBy, @NotNull List<ItemsGroup> itemsGroups, @NotNull AnalyticsInfo analyticsInfo) {
            Intrinsics.checkNotNullParameter(poweredBy, "poweredBy");
            Intrinsics.checkNotNullParameter(itemsGroups, "itemsGroups");
            Intrinsics.checkNotNullParameter(analyticsInfo, "analyticsInfo");
            this.poweredBy = poweredBy;
            this.itemsGroups = itemsGroups;
            this.analyticsInfo = analyticsInfo;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: b */
        public static /* synthetic */ SearchLocation m192556b(SearchLocation searchLocation, q83 q83Var, List list, AnalyticsInfo analyticsInfo, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                q83Var = searchLocation.poweredBy;
            }
            if ((i14 & 2) != 0) {
                list = searchLocation.itemsGroups;
            }
            if ((i14 & 4) != 0) {
                analyticsInfo = searchLocation.analyticsInfo;
            }
            return searchLocation.m192557a(q83Var, list, analyticsInfo);
        }

        @NotNull
        /* renamed from: a */
        public final SearchLocation m192557a(@NotNull q83 poweredBy, @NotNull List<ItemsGroup> itemsGroups, @NotNull AnalyticsInfo analyticsInfo) {
            Intrinsics.checkNotNullParameter(poweredBy, "poweredBy");
            Intrinsics.checkNotNullParameter(itemsGroups, "itemsGroups");
            Intrinsics.checkNotNullParameter(analyticsInfo, "analyticsInfo");
            return new SearchLocation(poweredBy, itemsGroups, analyticsInfo);
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final AnalyticsInfo getAnalyticsInfo() {
            return this.analyticsInfo;
        }

        @NotNull
        /* renamed from: d */
        public final List<ItemsGroup> m192559d() {
            return this.itemsGroups;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final q83 getPoweredBy() {
            return this.poweredBy;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SearchLocation)) {
                return false;
            }
            SearchLocation searchLocation = (SearchLocation) other;
            return this.poweredBy == searchLocation.poweredBy && Intrinsics.m123810e(this.itemsGroups, searchLocation.itemsGroups) && Intrinsics.m123810e(this.analyticsInfo, searchLocation.analyticsInfo);
        }

        public int hashCode() {
            return (((this.poweredBy.hashCode() * 31) + this.itemsGroups.hashCode()) * 31) + this.analyticsInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "SearchLocation(poweredBy=" + this.poweredBy + ", itemsGroups=" + this.itemsGroups + ", analyticsInfo=" + this.analyticsInfo + ")";
        }
    }

    public SearchLocationQuery(@NotNull ContextInput context, @NotNull SearchLocationCriteriaInput searchLocationCriteria) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(searchLocationCriteria, "searchLocationCriteria");
        this.context = context;
        this.searchLocationCriteria = searchLocationCriteria;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C63513i.f253361a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final SearchLocationCriteriaInput getSearchLocationCriteria() {
        return this.searchLocationCriteria;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m192550a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchLocationQuery)) {
            return false;
        }
        SearchLocationQuery searchLocationQuery = (SearchLocationQuery) other;
        return Intrinsics.m123810e(this.context, searchLocationQuery.context) && Intrinsics.m123810e(this.searchLocationCriteria, searchLocationQuery.searchLocationCriteria);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.searchLocationCriteria.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "43775d8b573f76fa93b18481e29421f934b03e603d755e9fcdaab717f464cb38";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "SearchLocationQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C74605c.f301662a.m234696a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C63517m.f253373a.m197759a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "SearchLocationQuery(context=" + this.context + ", searchLocationCriteria=" + this.searchLocationCriteria + ")";
    }
}
