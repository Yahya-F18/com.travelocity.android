package p573rf;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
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
import md0.FlightsJourneyCriteriaInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p601sf.C68623b;
import p601sf.C68628g;
import p670vf.C77733a;
import p714wr.FlightsFlexibleSearchResultCell;
import qa.InterfaceC62145g;

/* compiled from: AndroidFlightsFlexOWFlightsSearchQuery.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0086\b\u0018\u0000 ,2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0007,-.&/0)B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u001e\u0010\fJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u00132\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+¨\u00061"}, m122960d2 = {"Lrf/a;", "Lma/y0;", "Lrf/a$c;", "Lmd0/u40;", "context", "", "Lmd0/j51;", "journeyCriteria", "<init>", "(Lmd0/u40;Ljava/util/List;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Ljava/util/List;", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "e", "g", "d", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rf.a, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class AndroidFlightsFlexOWFlightsSearchQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FlightsJourneyCriteriaInput> journeyCriteria;

    /* compiled from: AndroidFlightsFlexOWFlightsSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lrf/a$a;", "", "", "priceFillRate", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rf.a$a, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String priceFillRate;

        public Analytics(@NotNull String priceFillRate) {
            Intrinsics.checkNotNullParameter(priceFillRate, "priceFillRate");
            this.priceFillRate = priceFillRate;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getPriceFillRate() {
            return this.priceFillRate;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Analytics) && Intrinsics.m123810e(this.priceFillRate, ((Analytics) other).priceFillRate);
        }

        public int hashCode() {
            return this.priceFillRate.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(priceFillRate=" + this.priceFillRate + ")";
        }
    }

    /* compiled from: AndroidFlightsFlexOWFlightsSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lrf/a$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rf.a$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m204385a() {
            return "query androidFlightsFlexOWFlightsSearch($context: ContextInput!, $journeyCriteria: [FlightsJourneyCriteriaInput!]!) { flightsSearch(context: $context, journeyCriteria: $journeyCriteria) { flexibleSearchResponse { title titleAccessibility analytics { priceFillRate } resultsGrid { flexCellResults: results { __typename ...flightsFlexibleSearchResultCell } } } } }  fragment flightsNextJourneyCriteriaValues on FlightsNextJourneyCriteriaValues { journeyCriteria { destination departureDate { day month year } origin } }  fragment FlightsAnalytics on FlightsAnalytics { referrerId linkName }  fragment flightsFlexibleSearchResultCell on FlightsFlexibleSearchResultCell { valueText labelText theme accessibility { departureDate price } analytics { departureDateDifferential priceDifferential } domain { price { amount currencyInfo { symbol code } } } nextSearchCriteria { __typename ...flightsNextJourneyCriteriaValues } selectAnalytics { __typename ...FlightsAnalytics } }";
        }

        public Companion() {
        }
    }

    /* compiled from: AndroidFlightsFlexOWFlightsSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lrf/a$c;", "Lma/y0$a;", "Lrf/a$f;", "flightsSearch", "<init>", "(Lrf/a$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lrf/a$f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lrf/a$f;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rf.a$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsSearch flightsSearch;

        public Data(@NotNull FlightsSearch flightsSearch) {
            Intrinsics.checkNotNullParameter(flightsSearch, "flightsSearch");
            this.flightsSearch = flightsSearch;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsSearch getFlightsSearch() {
            return this.flightsSearch;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.flightsSearch, ((Data) other).flightsSearch);
        }

        public int hashCode() {
            return this.flightsSearch.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(flightsSearch=" + this.flightsSearch + ")";
        }
    }

    /* compiled from: AndroidFlightsFlexOWFlightsSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrf/a$d;", "", "", "__typename", "Lwr/m8;", "flightsFlexibleSearchResultCell", "<init>", "(Ljava/lang/String;Lwr/m8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/m8;", "()Lwr/m8;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rf.a$d, reason: from toString */
    public static final /* data */ class FlexCellResult {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final FlightsFlexibleSearchResultCell flightsFlexibleSearchResultCell;

        public FlexCellResult(@NotNull String __typename, FlightsFlexibleSearchResultCell c80516m8) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.flightsFlexibleSearchResultCell = c80516m8;
        }

        /* renamed from: a, reason: from getter */
        public final FlightsFlexibleSearchResultCell getFlightsFlexibleSearchResultCell() {
            return this.flightsFlexibleSearchResultCell;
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
            if (!(other instanceof FlexCellResult)) {
                return false;
            }
            FlexCellResult flexCellResult = (FlexCellResult) other;
            return Intrinsics.m123810e(this.__typename, flexCellResult.__typename) && Intrinsics.m123810e(this.flightsFlexibleSearchResultCell, flexCellResult.flightsFlexibleSearchResultCell);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            FlightsFlexibleSearchResultCell c80516m8 = this.flightsFlexibleSearchResultCell;
            return iHashCode + (c80516m8 == null ? 0 : c80516m8.hashCode());
        }

        @NotNull
        public String toString() {
            return "FlexCellResult(__typename=" + this.__typename + ", flightsFlexibleSearchResultCell=" + this.flightsFlexibleSearchResultCell + ")";
        }
    }

    /* compiled from: AndroidFlightsFlexOWFlightsSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u0014\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u0017\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lrf/a$e;", "", "", "title", "titleAccessibility", "Lrf/a$a;", "analytics", "Lrf/a$g;", "resultsGrid", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lrf/a$a;Lrf/a$g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "d", "Lrf/a$a;", "()Lrf/a$a;", "Lrf/a$g;", "()Lrf/a$g;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rf.a$e, reason: from toString */
    public static final /* data */ class FlexibleSearchResponse {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String titleAccessibility;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Analytics analytics;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final ResultsGrid resultsGrid;

        public FlexibleSearchResponse(@NotNull String title, @NotNull String titleAccessibility, @NotNull Analytics analytics, @NotNull ResultsGrid resultsGrid) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(titleAccessibility, "titleAccessibility");
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            Intrinsics.checkNotNullParameter(resultsGrid, "resultsGrid");
            this.title = title;
            this.titleAccessibility = titleAccessibility;
            this.analytics = analytics;
            this.resultsGrid = resultsGrid;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Analytics getAnalytics() {
            return this.analytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final ResultsGrid getResultsGrid() {
            return this.resultsGrid;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlexibleSearchResponse)) {
                return false;
            }
            FlexibleSearchResponse flexibleSearchResponse = (FlexibleSearchResponse) other;
            return Intrinsics.m123810e(this.title, flexibleSearchResponse.title) && Intrinsics.m123810e(this.titleAccessibility, flexibleSearchResponse.titleAccessibility) && Intrinsics.m123810e(this.analytics, flexibleSearchResponse.analytics) && Intrinsics.m123810e(this.resultsGrid, flexibleSearchResponse.resultsGrid);
        }

        public int hashCode() {
            return (((((this.title.hashCode() * 31) + this.titleAccessibility.hashCode()) * 31) + this.analytics.hashCode()) * 31) + this.resultsGrid.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlexibleSearchResponse(title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", analytics=" + this.analytics + ", resultsGrid=" + this.resultsGrid + ")";
        }
    }

    /* compiled from: AndroidFlightsFlexOWFlightsSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lrf/a$f;", "", "Lrf/a$e;", "flexibleSearchResponse", "<init>", "(Lrf/a$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrf/a$e;", "()Lrf/a$e;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rf.a$f, reason: from toString */
    public static final /* data */ class FlightsSearch {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final FlexibleSearchResponse flexibleSearchResponse;

        public FlightsSearch(FlexibleSearchResponse flexibleSearchResponse) {
            this.flexibleSearchResponse = flexibleSearchResponse;
        }

        /* renamed from: a, reason: from getter */
        public final FlexibleSearchResponse getFlexibleSearchResponse() {
            return this.flexibleSearchResponse;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FlightsSearch) && Intrinsics.m123810e(this.flexibleSearchResponse, ((FlightsSearch) other).flexibleSearchResponse);
        }

        public int hashCode() {
            FlexibleSearchResponse flexibleSearchResponse = this.flexibleSearchResponse;
            if (flexibleSearchResponse == null) {
                return 0;
            }
            return flexibleSearchResponse.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsSearch(flexibleSearchResponse=" + this.flexibleSearchResponse + ")";
        }
    }

    /* compiled from: AndroidFlightsFlexOWFlightsSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R#\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lrf/a$g;", "", "", "Lrf/a$d;", "flexCellResults", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rf.a$g, reason: from toString */
    public static final /* data */ class ResultsGrid {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<List<FlexCellResult>> flexCellResults;

        /* JADX WARN: Multi-variable type inference failed */
        public ResultsGrid(@NotNull List<? extends List<FlexCellResult>> flexCellResults) {
            Intrinsics.checkNotNullParameter(flexCellResults, "flexCellResults");
            this.flexCellResults = flexCellResults;
        }

        @NotNull
        /* renamed from: a */
        public final List<List<FlexCellResult>> m204394a() {
            return this.flexCellResults;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ResultsGrid) && Intrinsics.m123810e(this.flexCellResults, ((ResultsGrid) other).flexCellResults);
        }

        public int hashCode() {
            return this.flexCellResults.hashCode();
        }

        @NotNull
        public String toString() {
            return "ResultsGrid(flexCellResults=" + this.flexCellResults + ")";
        }
    }

    public AndroidFlightsFlexOWFlightsSearchQuery(@NotNull ContextInput context, @NotNull List<FlightsJourneyCriteriaInput> journeyCriteria) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(journeyCriteria, "journeyCriteria");
        this.context = context;
        this.journeyCriteria = journeyCriteria;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C68623b.f275030a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final List<FlightsJourneyCriteriaInput> m204383b() {
        return this.journeyCriteria;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m204385a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AndroidFlightsFlexOWFlightsSearchQuery)) {
            return false;
        }
        AndroidFlightsFlexOWFlightsSearchQuery androidFlightsFlexOWFlightsSearchQuery = (AndroidFlightsFlexOWFlightsSearchQuery) other;
        return Intrinsics.m123810e(this.context, androidFlightsFlexOWFlightsSearchQuery.context) && Intrinsics.m123810e(this.journeyCriteria, androidFlightsFlexOWFlightsSearchQuery.journeyCriteria);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.journeyCriteria.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "aa618faa6b8863854413a81d170a06de678a7d1f291f121245b272ca760536f5";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "androidFlightsFlexOWFlightsSearch";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C77733a.f317158a.m243843a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C68628g.f275040a.m214577a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "AndroidFlightsFlexOWFlightsSearchQuery(context=" + this.context + ", journeyCriteria=" + this.journeyCriteria + ")";
    }
}
