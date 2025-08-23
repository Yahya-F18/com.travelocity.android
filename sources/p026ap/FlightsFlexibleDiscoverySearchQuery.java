package p026ap;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.FlightsJourneyCriteriaInput;
import md0.FlightsSearchContextInput;
import md0.FlightsSearchPreferencesInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p044bp.C6802b;
import p044bp.C6807g;
import p159cp.FlightsFlexSearchResultCell;
import p217ep.C25369a;
import p415lq.FlightsAnalytics;
import qa.InterfaceC62145g;

/* compiled from: FlightsFlexibleDiscoverySearchQuery.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0013\b\u0087\b\u0018\u0000 72\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000707.489+B7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0011J'\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b#\u0010\u0011J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020\u00182\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b0\u00102\u001a\u0004\b.\u00103R\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b4\u00106¨\u0006:"}, m122960d2 = {"Lap/a;", "Lma/y0;", "Lap/a$c;", "Lmd0/u40;", "context", "", "Lmd0/j51;", "journeyCriteria", "Lmd0/o91;", "flightsSearchContext", "Lma/w0;", "Lmd0/v91;", "searchPreferences", "<init>", "(Lmd0/u40;Ljava/util/List;Lmd0/o91;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "Lmd0/o91;", "()Lmd0/o91;", "d", "Lma/w0;", "()Lma/w0;", "e", "g", PhoneLaunchActivity.TAG, "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ap.a, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsFlexibleDiscoverySearchQuery implements InterfaceC46510y0<Data> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f27292f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FlightsJourneyCriteriaInput> journeyCriteria;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightsSearchContextInput flightsSearchContext;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsSearchPreferencesInput> searchPreferences;

    /* compiled from: FlightsFlexibleDiscoverySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lap/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ap.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m23765a() {
            return "query FlightsFlexibleDiscoverySearch($context: ContextInput!, $journeyCriteria: [FlightsJourneyCriteriaInput!]!, $flightsSearchContext: FlightsSearchContextInput!, $searchPreferences: FlightsSearchPreferencesInput) { flexibleSearch(context: $context, journeyCriteria: $journeyCriteria, flightsSearchContext: $flightsSearchContext, searchPreferences: $searchPreferences) { coverageAnalytics { __typename ...FlightsAnalytics } displayAnalytics { __typename ...clientSideAnalytics } resultsGrid { results { __typename ...FlightsFlexSearchResultCell } } titleAccessibility } }  fragment FlightsAnalytics on FlightsAnalytics { referrerId linkName }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment FlightsNextJourneyCriteria on FlightsNextJourneyCriteriaValues { journeyCriteria { departureDate { day month year } } }  fragment FlightsFlexSearchResultCell on FlightsFlexibleSearchResultCell { nextSearchCriteria { __typename ...FlightsNextJourneyCriteria } valueText labelText theme accessibility { highlightDescription selectionDescription } selectAnalytics { __typename ...FlightsAnalytics } }";
        }

        public Companion() {
        }
    }

    /* compiled from: FlightsFlexibleDiscoverySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lap/a$b;", "", "", "__typename", "Llq/q2;", "flightsAnalytics", "<init>", "(Ljava/lang/String;Llq/q2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/q2;", "()Llq/q2;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ap.a$b, reason: from toString */
    public static final /* data */ class CoverageAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsAnalytics flightsAnalytics;

        public CoverageAnalytics(@NotNull String __typename, @NotNull FlightsAnalytics flightsAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsAnalytics, "flightsAnalytics");
            this.__typename = __typename;
            this.flightsAnalytics = flightsAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsAnalytics getFlightsAnalytics() {
            return this.flightsAnalytics;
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
            if (!(other instanceof CoverageAnalytics)) {
                return false;
            }
            CoverageAnalytics coverageAnalytics = (CoverageAnalytics) other;
            return Intrinsics.m123810e(this.__typename, coverageAnalytics.__typename) && Intrinsics.m123810e(this.flightsAnalytics, coverageAnalytics.flightsAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "CoverageAnalytics(__typename=" + this.__typename + ", flightsAnalytics=" + this.flightsAnalytics + ")";
        }
    }

    /* compiled from: FlightsFlexibleDiscoverySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lap/a$c;", "Lma/y0$a;", "Lap/a$e;", "flexibleSearch", "<init>", "(Lap/a$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lap/a$e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lap/a$e;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ap.a$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final FlexibleSearch flexibleSearch;

        public Data(FlexibleSearch flexibleSearch) {
            this.flexibleSearch = flexibleSearch;
        }

        /* renamed from: a, reason: from getter */
        public final FlexibleSearch getFlexibleSearch() {
            return this.flexibleSearch;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.flexibleSearch, ((Data) other).flexibleSearch);
        }

        public int hashCode() {
            FlexibleSearch flexibleSearch = this.flexibleSearch;
            if (flexibleSearch == null) {
                return 0;
            }
            return flexibleSearch.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(flexibleSearch=" + this.flexibleSearch + ")";
        }
    }

    /* compiled from: FlightsFlexibleDiscoverySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lap/a$d;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ap.a$d, reason: from toString */
    public static final /* data */ class DisplayAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public DisplayAnalytic(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            if (!(other instanceof DisplayAnalytic)) {
                return false;
            }
            DisplayAnalytic displayAnalytic = (DisplayAnalytic) other;
            return Intrinsics.m123810e(this.__typename, displayAnalytic.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, displayAnalytic.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "DisplayAnalytic(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: FlightsFlexibleDiscoverySearchQuery.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010\u000e¨\u0006!"}, m122960d2 = {"Lap/a$e;", "", "Lap/a$b;", "coverageAnalytics", "", "Lap/a$d;", "displayAnalytics", "Lap/a$g;", "resultsGrid", "", "titleAccessibility", "<init>", "(Lap/a$b;Ljava/util/List;Lap/a$g;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lap/a$b;", "()Lap/a$b;", "b", "Ljava/util/List;", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lap/a$g;", "()Lap/a$g;", "d", "Ljava/lang/String;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ap.a$e, reason: from toString */
    public static final /* data */ class FlexibleSearch {

        /* renamed from: e */
        public static final int f27302e = 8;

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final CoverageAnalytics coverageAnalytics;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<DisplayAnalytic> displayAnalytics;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final ResultsGrid resultsGrid;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String titleAccessibility;

        public FlexibleSearch(@NotNull CoverageAnalytics coverageAnalytics, @NotNull List<DisplayAnalytic> displayAnalytics, @NotNull ResultsGrid resultsGrid, @NotNull String titleAccessibility) {
            Intrinsics.checkNotNullParameter(coverageAnalytics, "coverageAnalytics");
            Intrinsics.checkNotNullParameter(displayAnalytics, "displayAnalytics");
            Intrinsics.checkNotNullParameter(resultsGrid, "resultsGrid");
            Intrinsics.checkNotNullParameter(titleAccessibility, "titleAccessibility");
            this.coverageAnalytics = coverageAnalytics;
            this.displayAnalytics = displayAnalytics;
            this.resultsGrid = resultsGrid;
            this.titleAccessibility = titleAccessibility;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CoverageAnalytics getCoverageAnalytics() {
            return this.coverageAnalytics;
        }

        @NotNull
        /* renamed from: b */
        public final List<DisplayAnalytic> m23772b() {
            return this.displayAnalytics;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final ResultsGrid getResultsGrid() {
            return this.resultsGrid;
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
            if (!(other instanceof FlexibleSearch)) {
                return false;
            }
            FlexibleSearch flexibleSearch = (FlexibleSearch) other;
            return Intrinsics.m123810e(this.coverageAnalytics, flexibleSearch.coverageAnalytics) && Intrinsics.m123810e(this.displayAnalytics, flexibleSearch.displayAnalytics) && Intrinsics.m123810e(this.resultsGrid, flexibleSearch.resultsGrid) && Intrinsics.m123810e(this.titleAccessibility, flexibleSearch.titleAccessibility);
        }

        public int hashCode() {
            return (((((this.coverageAnalytics.hashCode() * 31) + this.displayAnalytics.hashCode()) * 31) + this.resultsGrid.hashCode()) * 31) + this.titleAccessibility.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlexibleSearch(coverageAnalytics=" + this.coverageAnalytics + ", displayAnalytics=" + this.displayAnalytics + ", resultsGrid=" + this.resultsGrid + ", titleAccessibility=" + this.titleAccessibility + ")";
        }
    }

    /* compiled from: FlightsFlexibleDiscoverySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lap/a$f;", "", "", "__typename", "Lcp/a;", "flightsFlexSearchResultCell", "<init>", "(Ljava/lang/String;Lcp/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcp/a;", "()Lcp/a;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ap.a$f, reason: from toString */
    public static final /* data */ class Result {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final FlightsFlexSearchResultCell flightsFlexSearchResultCell;

        public Result(@NotNull String __typename, FlightsFlexSearchResultCell c20408a) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.flightsFlexSearchResultCell = c20408a;
        }

        /* renamed from: a, reason: from getter */
        public final FlightsFlexSearchResultCell getFlightsFlexSearchResultCell() {
            return this.flightsFlexSearchResultCell;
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
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return Intrinsics.m123810e(this.__typename, result.__typename) && Intrinsics.m123810e(this.flightsFlexSearchResultCell, result.flightsFlexSearchResultCell);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            FlightsFlexSearchResultCell c20408a = this.flightsFlexSearchResultCell;
            return iHashCode + (c20408a == null ? 0 : c20408a.hashCode());
        }

        @NotNull
        public String toString() {
            return "Result(__typename=" + this.__typename + ", flightsFlexSearchResultCell=" + this.flightsFlexSearchResultCell + ")";
        }
    }

    /* compiled from: FlightsFlexibleDiscoverySearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R#\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lap/a$g;", "", "", "Lap/a$f;", "results", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ap.a$g, reason: from toString */
    public static final /* data */ class ResultsGrid {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<List<Result>> results;

        /* JADX WARN: Multi-variable type inference failed */
        public ResultsGrid(@NotNull List<? extends List<Result>> results) {
            Intrinsics.checkNotNullParameter(results, "results");
            this.results = results;
        }

        @NotNull
        /* renamed from: a */
        public final List<List<Result>> m23777a() {
            return this.results;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ResultsGrid) && Intrinsics.m123810e(this.results, ((ResultsGrid) other).results);
        }

        public int hashCode() {
            return this.results.hashCode();
        }

        @NotNull
        public String toString() {
            return "ResultsGrid(results=" + this.results + ")";
        }
    }

    public FlightsFlexibleDiscoverySearchQuery(@NotNull ContextInput context, @NotNull List<FlightsJourneyCriteriaInput> journeyCriteria, @NotNull FlightsSearchContextInput flightsSearchContext, @NotNull AbstractC46506w0<FlightsSearchPreferencesInput> searchPreferences) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(journeyCriteria, "journeyCriteria");
        Intrinsics.checkNotNullParameter(flightsSearchContext, "flightsSearchContext");
        Intrinsics.checkNotNullParameter(searchPreferences, "searchPreferences");
        this.context = context;
        this.journeyCriteria = journeyCriteria;
        this.flightsSearchContext = flightsSearchContext;
        this.searchPreferences = searchPreferences;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C6802b.f35579a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final FlightsSearchContextInput getFlightsSearchContext() {
        return this.flightsSearchContext;
    }

    @NotNull
    /* renamed from: c */
    public final List<FlightsJourneyCriteriaInput> m23763c() {
        return this.journeyCriteria;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<FlightsSearchPreferencesInput> m23764d() {
        return this.searchPreferences;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m23765a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsFlexibleDiscoverySearchQuery)) {
            return false;
        }
        FlightsFlexibleDiscoverySearchQuery flightsFlexibleDiscoverySearchQuery = (FlightsFlexibleDiscoverySearchQuery) other;
        return Intrinsics.m123810e(this.context, flightsFlexibleDiscoverySearchQuery.context) && Intrinsics.m123810e(this.journeyCriteria, flightsFlexibleDiscoverySearchQuery.journeyCriteria) && Intrinsics.m123810e(this.flightsSearchContext, flightsFlexibleDiscoverySearchQuery.flightsSearchContext) && Intrinsics.m123810e(this.searchPreferences, flightsFlexibleDiscoverySearchQuery.searchPreferences);
    }

    public int hashCode() {
        return (((((this.context.hashCode() * 31) + this.journeyCriteria.hashCode()) * 31) + this.flightsSearchContext.hashCode()) * 31) + this.searchPreferences.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "a3772ec4dbada27ea8894c379e5663767fd8234129d78a0fbffb67df5613120a";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "FlightsFlexibleDiscoverySearch";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C25369a.f91426a.m75260a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C6807g.f35594a.m29381a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "FlightsFlexibleDiscoverySearchQuery(context=" + this.context + ", journeyCriteria=" + this.journeyCriteria + ", flightsSearchContext=" + this.flightsSearchContext + ", searchPreferences=" + this.searchPreferences + ")";
    }
}
