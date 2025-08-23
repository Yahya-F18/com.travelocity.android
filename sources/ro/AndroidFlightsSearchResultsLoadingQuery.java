package ro;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
import java.util.List;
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
import md0.FlightsDevicePermissionsInput;
import md0.FlightsJourneyCriteriaInput;
import md0.FlightsSearchComponentCriteriaInput;
import md0.FlightsSearchContextInput;
import md0.FlightsSearchFilterValuesInput;
import md0.FlightsSearchPreferencesInput;
import md0.FlightsSortOptionTypeInput;
import md0.FlightsTravelerDetailsInput;
import md0.InsuranceCriteriaInput;
import md0.PaginationInput;
import md0.ShoppingContextInput;
import md0.ShoppingSearchCriteriaInput;
import md0.b41;
import md0.i91;
import md0.v33;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p187ds.C23056d;
import p415lq.PaginationFragment;
import qa.InterfaceC62145g;
import so.C69440f1;
import so.C69464n1;

/* compiled from: AndroidFlightsSearchResultsLoadingQuery.kt */
@Metadata(m122959d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001a\b\u0086\b\u0018\u0000 V2\b\u0012\u0004\u0012\u00020\u00020\u0001:\tDFMOQJHNAB\u0093\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0005\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\b0\u0005\u0012\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\b0\u0005\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0005\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0005\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0005\u0012\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0005\u0012\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0005\u0012\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0005\u0012\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0005\u0012\u0010\b\u0002\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u0005\u0012\u0010\b\u0002\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0\u0005¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020%H\u0016¢\u0006\u0004\b(\u0010'J\u000f\u0010)\u001a\u00020%H\u0016¢\u0006\u0004\b)\u0010'J'\u00101\u001a\u0002002\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b1\u00102J\u0015\u00104\u001a\b\u0012\u0004\u0012\u00020\u000203H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00107\u001a\u000206H\u0016¢\u0006\u0004\b7\u00108J\u0010\u00109\u001a\u00020%HÖ\u0001¢\u0006\u0004\b9\u0010'J\u0010\u0010;\u001a\u00020:HÖ\u0001¢\u0006\u0004\b;\u0010<J\u001a\u0010?\u001a\u00020.2\b\u0010>\u001a\u0004\u0018\u00010=HÖ\u0003¢\u0006\u0004\b?\u0010@R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bA\u0010CR\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00058\u0006¢\u0006\f\n\u0004\bF\u0010E\u001a\u0004\bL\u0010GR%\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\b0\u00058\u0006¢\u0006\f\n\u0004\bM\u0010E\u001a\u0004\bN\u0010GR%\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\b0\u00058\u0006¢\u0006\f\n\u0004\bO\u0010E\u001a\u0004\bP\u0010GR\u001f\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00058\u0006¢\u0006\f\n\u0004\bJ\u0010E\u001a\u0004\bM\u0010GR\u001f\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00058\u0006¢\u0006\f\n\u0004\bQ\u0010E\u001a\u0004\bQ\u0010GR\u001f\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00058\u0006¢\u0006\f\n\u0004\bN\u0010E\u001a\u0004\bR\u0010GR\u001f\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00058\u0006¢\u0006\f\n\u0004\bS\u0010E\u001a\u0004\bT\u0010GR\u001f\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00058\u0006¢\u0006\f\n\u0004\bR\u0010E\u001a\u0004\bU\u0010GR\u001f\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u00058\u0006¢\u0006\f\n\u0004\bU\u0010E\u001a\u0004\bD\u0010GR\u001f\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u00058\u0006¢\u0006\f\n\u0004\bT\u0010E\u001a\u0004\bH\u0010GR\u001f\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u00058\u0006¢\u0006\f\n\u0004\bL\u0010E\u001a\u0004\bS\u0010GR\u001f\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0\u00058\u0006¢\u0006\f\n\u0004\bP\u0010E\u001a\u0004\bO\u0010G¨\u0006W"}, m122960d2 = {"Lro/d;", "Lma/y0;", "Lro/d$b;", "Lmd0/u40;", "context", "Lma/w0;", "Lmd0/m91;", "flightsSearchComponentCriteria", "", "Lmd0/j51;", "journeyCriteria", "Lmd0/dc1;", "sortOption", "Lmd0/r91;", "searchFiltersList", "Lmd0/qd1;", "travelerDetails", "Lmd0/o91;", "flightsSearchContext", "Lmd0/i91;", "queryState", "Lmd0/v91;", "searchPreferences", "Lmd0/ge3;", "shoppingSearchCriteria", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "Lmd0/b41;", "faresSeparationType", "Lmd0/e31;", "flightsDevicePermissionsInput", "Lmd0/fm2;", "searchPagination", "Lmd0/hq1;", "insuranceCriteria", "<init>", "(Lmd0/u40;Lma/w0;Ljava/util/List;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lma/w0;", "d", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "g", "()Ljava/util/List;", "n", "e", "i", PhoneLaunchActivity.TAG, "o", "h", "k", "j", "m", "l", "p", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ro.d, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class AndroidFlightsSearchResultsLoadingQuery implements InterfaceC46510y0<Data> {

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsSearchComponentCriteriaInput> flightsSearchComponentCriteria;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FlightsJourneyCriteriaInput> journeyCriteria;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsSortOptionTypeInput> sortOption;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<FlightsSearchFilterValuesInput>> searchFiltersList;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<FlightsTravelerDetailsInput>> travelerDetails;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsSearchContextInput> flightsSearchContext;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<i91> queryState;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsSearchPreferencesInput> searchPreferences;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ShoppingSearchCriteriaInput> shoppingSearchCriteria;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ShoppingContextInput> shoppingContext;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<b41> faresSeparationType;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsDevicePermissionsInput> flightsDevicePermissionsInput;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PaginationInput> searchPagination;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<InsuranceCriteriaInput> insuranceCriteria;

    /* compiled from: AndroidFlightsSearchResultsLoadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lro/d$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ro.d$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m206257a() {
            return "query androidFlightsSearchResultsLoading($context: ContextInput!, $flightsSearchComponentCriteria: FlightsSearchComponentCriteriaInput, $journeyCriteria: [FlightsJourneyCriteriaInput!]!, $sortOption: FlightsSortOptionTypeInput, $searchFiltersList: [FlightsSearchFilterValuesInput!], $travelerDetails: [FlightsTravelerDetailsInput!], $flightsSearchContext: FlightsSearchContextInput, $queryState: FlightsQueryState, $searchPreferences: FlightsSearchPreferencesInput, $shoppingSearchCriteria: ShoppingSearchCriteriaInput, $shoppingContext: ShoppingContextInput, $faresSeparationType: FlightsFaresSeparationType, $flightsDevicePermissionsInput: FlightsDevicePermissionsInput, $searchPagination: PaginationInput, $insuranceCriteria: InsuranceCriteriaInput) { flightsSearch(context: $context, flightsSearchComponentCriteria: $flightsSearchComponentCriteria, journeyCriteria: $journeyCriteria, sortOption: $sortOption, searchFilterValuesList: $searchFiltersList, travelerDetails: $travelerDetails, flightsSearchContext: $flightsSearchContext, searchPreferences: $searchPreferences, queryState: $queryState, shoppingSearchCriteria: $shoppingSearchCriteria, shoppingContext: $shoppingContext, faresSeparationType: $faresSeparationType, flightsDevicePermissionsInput: $flightsDevicePermissionsInput, searchPagination: $searchPagination, insuranceCriteria: $insuranceCriteria) { listingResult { __typename ... on FlightsLoadingListingResult { paginationConfig { faresSeparationType pagination { __typename ...PaginationFragment } } detailsConfig { paginationInfo { __typename ...PaginationFragment } } } } } }  fragment PaginationFragment on Pagination { size startingIndex }";
        }

        public Companion() {
        }
    }

    /* compiled from: AndroidFlightsSearchResultsLoadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lro/d$b;", "Lma/y0$a;", "Lro/d$d;", "flightsSearch", "<init>", "(Lro/d$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lro/d$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lro/d$d;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ro.d$b, reason: from toString */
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

    /* compiled from: AndroidFlightsSearchResultsLoadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lro/d$c;", "", "", "Lro/d$i;", "paginationInfo", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ro.d$c, reason: from toString */
    public static final /* data */ class DetailsConfig {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<PaginationInfo> paginationInfo;

        public DetailsConfig(@NotNull List<PaginationInfo> paginationInfo) {
            Intrinsics.checkNotNullParameter(paginationInfo, "paginationInfo");
            this.paginationInfo = paginationInfo;
        }

        @NotNull
        /* renamed from: a */
        public final List<PaginationInfo> m206259a() {
            return this.paginationInfo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DetailsConfig) && Intrinsics.m123810e(this.paginationInfo, ((DetailsConfig) other).paginationInfo);
        }

        public int hashCode() {
            return this.paginationInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "DetailsConfig(paginationInfo=" + this.paginationInfo + ")";
        }
    }

    /* compiled from: AndroidFlightsSearchResultsLoadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lro/d$d;", "", "Lro/d$e;", "listingResult", "<init>", "(Lro/d$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lro/d$e;", "()Lro/d$e;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ro.d$d, reason: from toString */
    public static final /* data */ class FlightsSearch {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final ListingResult listingResult;

        public FlightsSearch(ListingResult listingResult) {
            this.listingResult = listingResult;
        }

        /* renamed from: a, reason: from getter */
        public final ListingResult getListingResult() {
            return this.listingResult;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FlightsSearch) && Intrinsics.m123810e(this.listingResult, ((FlightsSearch) other).listingResult);
        }

        public int hashCode() {
            ListingResult listingResult = this.listingResult;
            if (listingResult == null) {
                return 0;
            }
            return listingResult.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsSearch(listingResult=" + this.listingResult + ")";
        }
    }

    /* compiled from: AndroidFlightsSearchResultsLoadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lro/d$e;", "", "", "__typename", "Lro/d$f;", "onFlightsLoadingListingResult", "<init>", "(Ljava/lang/String;Lro/d$f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lro/d$f;", "()Lro/d$f;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ro.d$e, reason: from toString */
    public static final /* data */ class ListingResult {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnFlightsLoadingListingResult onFlightsLoadingListingResult;

        public ListingResult(@NotNull String __typename, OnFlightsLoadingListingResult onFlightsLoadingListingResult) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onFlightsLoadingListingResult = onFlightsLoadingListingResult;
        }

        /* renamed from: a, reason: from getter */
        public final OnFlightsLoadingListingResult getOnFlightsLoadingListingResult() {
            return this.onFlightsLoadingListingResult;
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
            if (!(other instanceof ListingResult)) {
                return false;
            }
            ListingResult listingResult = (ListingResult) other;
            return Intrinsics.m123810e(this.__typename, listingResult.__typename) && Intrinsics.m123810e(this.onFlightsLoadingListingResult, listingResult.onFlightsLoadingListingResult);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnFlightsLoadingListingResult onFlightsLoadingListingResult = this.onFlightsLoadingListingResult;
            return iHashCode + (onFlightsLoadingListingResult == null ? 0 : onFlightsLoadingListingResult.hashCode());
        }

        @NotNull
        public String toString() {
            return "ListingResult(__typename=" + this.__typename + ", onFlightsLoadingListingResult=" + this.onFlightsLoadingListingResult + ")";
        }
    }

    /* compiled from: AndroidFlightsSearchResultsLoadingQuery.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lro/d$f;", "", "", "Lro/d$h;", "paginationConfig", "Lro/d$c;", "detailsConfig", "<init>", "(Ljava/util/List;Lro/d$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "b", "()Ljava/util/List;", "Lro/d$c;", "()Lro/d$c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ro.d$f, reason: from toString */
    public static final /* data */ class OnFlightsLoadingListingResult {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<PaginationConfig> paginationConfig;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final DetailsConfig detailsConfig;

        public OnFlightsLoadingListingResult(List<PaginationConfig> list, DetailsConfig detailsConfig) {
            this.paginationConfig = list;
            this.detailsConfig = detailsConfig;
        }

        /* renamed from: a, reason: from getter */
        public final DetailsConfig getDetailsConfig() {
            return this.detailsConfig;
        }

        /* renamed from: b */
        public final List<PaginationConfig> m206264b() {
            return this.paginationConfig;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnFlightsLoadingListingResult)) {
                return false;
            }
            OnFlightsLoadingListingResult onFlightsLoadingListingResult = (OnFlightsLoadingListingResult) other;
            return Intrinsics.m123810e(this.paginationConfig, onFlightsLoadingListingResult.paginationConfig) && Intrinsics.m123810e(this.detailsConfig, onFlightsLoadingListingResult.detailsConfig);
        }

        public int hashCode() {
            List<PaginationConfig> list = this.paginationConfig;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            DetailsConfig detailsConfig = this.detailsConfig;
            return iHashCode + (detailsConfig != null ? detailsConfig.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnFlightsLoadingListingResult(paginationConfig=" + this.paginationConfig + ", detailsConfig=" + this.detailsConfig + ")";
        }
    }

    /* compiled from: AndroidFlightsSearchResultsLoadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lro/d$g;", "", "", "__typename", "Llq/kg;", "paginationFragment", "<init>", "(Ljava/lang/String;Llq/kg;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/kg;", "()Llq/kg;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ro.d$g, reason: from toString */
    public static final /* data */ class Pagination {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PaginationFragment paginationFragment;

        public Pagination(@NotNull String __typename, @NotNull PaginationFragment paginationFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(paginationFragment, "paginationFragment");
            this.__typename = __typename;
            this.paginationFragment = paginationFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PaginationFragment getPaginationFragment() {
            return this.paginationFragment;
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
            if (!(other instanceof Pagination)) {
                return false;
            }
            Pagination pagination = (Pagination) other;
            return Intrinsics.m123810e(this.__typename, pagination.__typename) && Intrinsics.m123810e(this.paginationFragment, pagination.paginationFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.paginationFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Pagination(__typename=" + this.__typename + ", paginationFragment=" + this.paginationFragment + ")";
        }
    }

    /* compiled from: AndroidFlightsSearchResultsLoadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lro/d$h;", "", "Lmd0/b41;", "faresSeparationType", "Lro/d$g;", "pagination", "<init>", "(Lmd0/b41;Lro/d$g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/b41;", "()Lmd0/b41;", "b", "Lro/d$g;", "()Lro/d$g;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ro.d$h, reason: from toString */
    public static final /* data */ class PaginationConfig {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final b41 faresSeparationType;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Pagination pagination;

        public PaginationConfig(@NotNull b41 faresSeparationType, @NotNull Pagination pagination) {
            Intrinsics.checkNotNullParameter(faresSeparationType, "faresSeparationType");
            Intrinsics.checkNotNullParameter(pagination, "pagination");
            this.faresSeparationType = faresSeparationType;
            this.pagination = pagination;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final b41 getFaresSeparationType() {
            return this.faresSeparationType;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Pagination getPagination() {
            return this.pagination;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PaginationConfig)) {
                return false;
            }
            PaginationConfig paginationConfig = (PaginationConfig) other;
            return this.faresSeparationType == paginationConfig.faresSeparationType && Intrinsics.m123810e(this.pagination, paginationConfig.pagination);
        }

        public int hashCode() {
            return (this.faresSeparationType.hashCode() * 31) + this.pagination.hashCode();
        }

        @NotNull
        public String toString() {
            return "PaginationConfig(faresSeparationType=" + this.faresSeparationType + ", pagination=" + this.pagination + ")";
        }
    }

    /* compiled from: AndroidFlightsSearchResultsLoadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lro/d$i;", "", "", "__typename", "Llq/kg;", "paginationFragment", "<init>", "(Ljava/lang/String;Llq/kg;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/kg;", "()Llq/kg;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ro.d$i, reason: from toString */
    public static final /* data */ class PaginationInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PaginationFragment paginationFragment;

        public PaginationInfo(@NotNull String __typename, @NotNull PaginationFragment paginationFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(paginationFragment, "paginationFragment");
            this.__typename = __typename;
            this.paginationFragment = paginationFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PaginationFragment getPaginationFragment() {
            return this.paginationFragment;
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
            if (!(other instanceof PaginationInfo)) {
                return false;
            }
            PaginationInfo paginationInfo = (PaginationInfo) other;
            return Intrinsics.m123810e(this.__typename, paginationInfo.__typename) && Intrinsics.m123810e(this.paginationFragment, paginationInfo.paginationFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.paginationFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "PaginationInfo(__typename=" + this.__typename + ", paginationFragment=" + this.paginationFragment + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AndroidFlightsSearchResultsLoadingQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<FlightsSearchComponentCriteriaInput> flightsSearchComponentCriteria, @NotNull List<FlightsJourneyCriteriaInput> journeyCriteria, @NotNull AbstractC46506w0<FlightsSortOptionTypeInput> sortOption, @NotNull AbstractC46506w0<? extends List<FlightsSearchFilterValuesInput>> searchFiltersList, @NotNull AbstractC46506w0<? extends List<FlightsTravelerDetailsInput>> travelerDetails, @NotNull AbstractC46506w0<FlightsSearchContextInput> flightsSearchContext, @NotNull AbstractC46506w0<? extends i91> queryState, @NotNull AbstractC46506w0<FlightsSearchPreferencesInput> searchPreferences, @NotNull AbstractC46506w0<ShoppingSearchCriteriaInput> shoppingSearchCriteria, @NotNull AbstractC46506w0<ShoppingContextInput> shoppingContext, @NotNull AbstractC46506w0<? extends b41> faresSeparationType, @NotNull AbstractC46506w0<FlightsDevicePermissionsInput> flightsDevicePermissionsInput, @NotNull AbstractC46506w0<PaginationInput> searchPagination, @NotNull AbstractC46506w0<InsuranceCriteriaInput> insuranceCriteria) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(flightsSearchComponentCriteria, "flightsSearchComponentCriteria");
        Intrinsics.checkNotNullParameter(journeyCriteria, "journeyCriteria");
        Intrinsics.checkNotNullParameter(sortOption, "sortOption");
        Intrinsics.checkNotNullParameter(searchFiltersList, "searchFiltersList");
        Intrinsics.checkNotNullParameter(travelerDetails, "travelerDetails");
        Intrinsics.checkNotNullParameter(flightsSearchContext, "flightsSearchContext");
        Intrinsics.checkNotNullParameter(queryState, "queryState");
        Intrinsics.checkNotNullParameter(searchPreferences, "searchPreferences");
        Intrinsics.checkNotNullParameter(shoppingSearchCriteria, "shoppingSearchCriteria");
        Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
        Intrinsics.checkNotNullParameter(faresSeparationType, "faresSeparationType");
        Intrinsics.checkNotNullParameter(flightsDevicePermissionsInput, "flightsDevicePermissionsInput");
        Intrinsics.checkNotNullParameter(searchPagination, "searchPagination");
        Intrinsics.checkNotNullParameter(insuranceCriteria, "insuranceCriteria");
        this.context = context;
        this.flightsSearchComponentCriteria = flightsSearchComponentCriteria;
        this.journeyCriteria = journeyCriteria;
        this.sortOption = sortOption;
        this.searchFiltersList = searchFiltersList;
        this.travelerDetails = travelerDetails;
        this.flightsSearchContext = flightsSearchContext;
        this.queryState = queryState;
        this.searchPreferences = searchPreferences;
        this.shoppingSearchCriteria = shoppingSearchCriteria;
        this.shoppingContext = shoppingContext;
        this.faresSeparationType = faresSeparationType;
        this.flightsDevicePermissionsInput = flightsDevicePermissionsInput;
        this.searchPagination = searchPagination;
        this.insuranceCriteria = insuranceCriteria;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C69440f1.f278314a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<b41> m206243b() {
        return this.faresSeparationType;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<FlightsDevicePermissionsInput> m206244c() {
        return this.flightsDevicePermissionsInput;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<FlightsSearchComponentCriteriaInput> m206245d() {
        return this.flightsSearchComponentCriteria;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m206257a();
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<FlightsSearchContextInput> m206246e() {
        return this.flightsSearchContext;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AndroidFlightsSearchResultsLoadingQuery)) {
            return false;
        }
        AndroidFlightsSearchResultsLoadingQuery androidFlightsSearchResultsLoadingQuery = (AndroidFlightsSearchResultsLoadingQuery) other;
        return Intrinsics.m123810e(this.context, androidFlightsSearchResultsLoadingQuery.context) && Intrinsics.m123810e(this.flightsSearchComponentCriteria, androidFlightsSearchResultsLoadingQuery.flightsSearchComponentCriteria) && Intrinsics.m123810e(this.journeyCriteria, androidFlightsSearchResultsLoadingQuery.journeyCriteria) && Intrinsics.m123810e(this.sortOption, androidFlightsSearchResultsLoadingQuery.sortOption) && Intrinsics.m123810e(this.searchFiltersList, androidFlightsSearchResultsLoadingQuery.searchFiltersList) && Intrinsics.m123810e(this.travelerDetails, androidFlightsSearchResultsLoadingQuery.travelerDetails) && Intrinsics.m123810e(this.flightsSearchContext, androidFlightsSearchResultsLoadingQuery.flightsSearchContext) && Intrinsics.m123810e(this.queryState, androidFlightsSearchResultsLoadingQuery.queryState) && Intrinsics.m123810e(this.searchPreferences, androidFlightsSearchResultsLoadingQuery.searchPreferences) && Intrinsics.m123810e(this.shoppingSearchCriteria, androidFlightsSearchResultsLoadingQuery.shoppingSearchCriteria) && Intrinsics.m123810e(this.shoppingContext, androidFlightsSearchResultsLoadingQuery.shoppingContext) && Intrinsics.m123810e(this.faresSeparationType, androidFlightsSearchResultsLoadingQuery.faresSeparationType) && Intrinsics.m123810e(this.flightsDevicePermissionsInput, androidFlightsSearchResultsLoadingQuery.flightsDevicePermissionsInput) && Intrinsics.m123810e(this.searchPagination, androidFlightsSearchResultsLoadingQuery.searchPagination) && Intrinsics.m123810e(this.insuranceCriteria, androidFlightsSearchResultsLoadingQuery.insuranceCriteria);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<InsuranceCriteriaInput> m206247f() {
        return this.insuranceCriteria;
    }

    @NotNull
    /* renamed from: g */
    public final List<FlightsJourneyCriteriaInput> m206248g() {
        return this.journeyCriteria;
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC46506w0<i91> m206249h() {
        return this.queryState;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((this.context.hashCode() * 31) + this.flightsSearchComponentCriteria.hashCode()) * 31) + this.journeyCriteria.hashCode()) * 31) + this.sortOption.hashCode()) * 31) + this.searchFiltersList.hashCode()) * 31) + this.travelerDetails.hashCode()) * 31) + this.flightsSearchContext.hashCode()) * 31) + this.queryState.hashCode()) * 31) + this.searchPreferences.hashCode()) * 31) + this.shoppingSearchCriteria.hashCode()) * 31) + this.shoppingContext.hashCode()) * 31) + this.faresSeparationType.hashCode()) * 31) + this.flightsDevicePermissionsInput.hashCode()) * 31) + this.searchPagination.hashCode()) * 31) + this.insuranceCriteria.hashCode();
    }

    @NotNull
    /* renamed from: i */
    public final AbstractC46506w0<List<FlightsSearchFilterValuesInput>> m206250i() {
        return this.searchFiltersList;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "0e7e4e47a67008e54cf666d743a1ba42d9baef94b4d115cbe7192d50ea72a9e9";
    }

    @NotNull
    /* renamed from: j */
    public final AbstractC46506w0<PaginationInput> m206251j() {
        return this.searchPagination;
    }

    @NotNull
    /* renamed from: k */
    public final AbstractC46506w0<FlightsSearchPreferencesInput> m206252k() {
        return this.searchPreferences;
    }

    @NotNull
    /* renamed from: l */
    public final AbstractC46506w0<ShoppingContextInput> m206253l() {
        return this.shoppingContext;
    }

    @NotNull
    /* renamed from: m */
    public final AbstractC46506w0<ShoppingSearchCriteriaInput> m206254m() {
        return this.shoppingSearchCriteria;
    }

    @NotNull
    /* renamed from: n */
    public final AbstractC46506w0<FlightsSortOptionTypeInput> m206255n() {
        return this.sortOption;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "androidFlightsSearchResultsLoading";
    }

    @NotNull
    /* renamed from: o */
    public final AbstractC46506w0<List<FlightsTravelerDetailsInput>> m206256o() {
        return this.travelerDetails;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C23056d.f79971a.m67569a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C69464n1.f278370a.m216893a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "AndroidFlightsSearchResultsLoadingQuery(context=" + this.context + ", flightsSearchComponentCriteria=" + this.flightsSearchComponentCriteria + ", journeyCriteria=" + this.journeyCriteria + ", sortOption=" + this.sortOption + ", searchFiltersList=" + this.searchFiltersList + ", travelerDetails=" + this.travelerDetails + ", flightsSearchContext=" + this.flightsSearchContext + ", queryState=" + this.queryState + ", searchPreferences=" + this.searchPreferences + ", shoppingSearchCriteria=" + this.shoppingSearchCriteria + ", shoppingContext=" + this.shoppingContext + ", faresSeparationType=" + this.faresSeparationType + ", flightsDevicePermissionsInput=" + this.flightsDevicePermissionsInput + ", searchPagination=" + this.searchPagination + ", insuranceCriteria=" + this.insuranceCriteria + ")";
    }

    public /* synthetic */ AndroidFlightsSearchResultsLoadingQuery(ContextInput contextInput, AbstractC46506w0 abstractC46506w0, List list, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, AbstractC46506w0 abstractC46506w08, AbstractC46506w0 abstractC46506w09, AbstractC46506w0 abstractC46506w010, AbstractC46506w0 abstractC46506w011, AbstractC46506w0 abstractC46506w012, AbstractC46506w0 abstractC46506w013, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextInput, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, list, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 64) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, (i14 & 128) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06, (i14 & 256) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w07, (i14 & 512) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w08, (i14 & 1024) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w09, (i14 & 2048) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w010, (i14 & 4096) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w011, (i14 & Segment.SIZE) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w012, (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w013);
    }
}
