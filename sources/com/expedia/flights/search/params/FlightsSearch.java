package com.expedia.flights.search.params;

import com.expedia.flights.shared.FlightsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.b41;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import ro.AndroidFlightsResultsFlightsSearchQuery;

/* compiled from: FlightsSearchResultsData.kt */
@Metadata(m122959d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b$\b\u0087\b\u0018\u0000 q2\u00020\u0001:\u0001qBÁ\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0016\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u0016\u0012\b\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b)\u0010*J\u0012\u0010+\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b+\u0010,J\u0012\u0010-\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b-\u0010.J\u0012\u0010/\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b/\u00100J\u0012\u00101\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b1\u00102J\u0012\u00103\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b3\u00104J\u0012\u00105\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b5\u00106J\u0012\u00107\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\b7\u00108J\u0012\u00109\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b9\u0010:J\u0018\u0010;\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016HÆ\u0003¢\u0006\u0004\b;\u0010<J\u0012\u0010=\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0004\b=\u0010>J\u0018\u0010?\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0016HÆ\u0003¢\u0006\u0004\b?\u0010<J\u0010\u0010@\u001a\u00020\u001dHÆ\u0003¢\u0006\u0004\b@\u0010AJ\u0010\u0010B\u001a\u00020\u001fHÆ\u0003¢\u0006\u0004\bB\u0010CJ\u0018\u0010D\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u0016HÆ\u0003¢\u0006\u0004\bD\u0010<J\u0012\u0010E\u001a\u0004\u0018\u00010#HÆ\u0003¢\u0006\u0004\bE\u0010FJê\u0001\u0010G\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u00162\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010 \u001a\u00020\u001f2\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u00162\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#HÆ\u0001¢\u0006\u0004\bG\u0010HJ\u0010\u0010I\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bI\u0010(J\u0010\u0010K\u001a\u00020JHÖ\u0001¢\u0006\u0004\bK\u0010LJ\u001a\u0010O\u001a\u00020N2\b\u0010M\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bO\u0010PR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010Q\u001a\u0004\bR\u0010(R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010S\u001a\u0004\bT\u0010*R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010U\u001a\u0004\bV\u0010,R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010W\u001a\u0004\bX\u0010.R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010Y\u001a\u0004\bZ\u00100R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010[\u001a\u0004\b\\\u00102R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010]\u001a\u0004\b^\u00104R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010_\u001a\u0004\b`\u00106R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010a\u001a\u0004\bb\u00108R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010c\u001a\u0004\bd\u0010:R\u001f\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\u0018\u0010e\u001a\u0004\bf\u0010<R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010g\u001a\u0004\bh\u0010>R\u001f\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\u001c\u0010e\u001a\u0004\bi\u0010<R\u0017\u0010\u001e\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010j\u001a\u0004\bk\u0010AR\u0017\u0010 \u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b \u0010l\u001a\u0004\bm\u0010CR\u001f\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\"\u0010e\u001a\u0004\bn\u0010<R\u0019\u0010$\u001a\u0004\u0018\u00010#8\u0006¢\u0006\f\n\u0004\b$\u0010o\u001a\u0004\bp\u0010F¨\u0006r"}, m122960d2 = {"Lcom/expedia/flights/search/params/FlightsSearch;", "", "", "toolbarTitle", "Lro/c$y;", "pageTitle", "Lro/c$g;", "pageSubTitle", "Lro/c$c;", "cheapestListingInfo", "Lro/c$c0;", "stepIndicator", "Lro/c$d;", "clientMetadata", "Lro/c$p;", "listingResult", "Lro/c$f0;", "universalSortAndFilterResult", "Lro/c$i;", "failedRequestMessaging", "Lro/c$q;", "noListingMessaging", "", "Lro/c$a;", "banners", "Lro/c$a0;", FlightsConstants.SHOPPING_CONTEXT, "Lro/c$m;", "flightsSheetList", "Lcom/expedia/flights/search/params/SliceInfo;", "sliceInfo", "Lcom/expedia/flights/search/params/FlightExtensions;", "flightExtensions", "Lro/c$l;", "flightsSearchListingHeader", "Lro/c$e0;", "toast", "<init>", "(Ljava/lang/String;Lro/c$y;Lro/c$g;Lro/c$c;Lro/c$c0;Lro/c$d;Lro/c$p;Lro/c$f0;Lro/c$i;Lro/c$q;Ljava/util/List;Lro/c$a0;Ljava/util/List;Lcom/expedia/flights/search/params/SliceInfo;Lcom/expedia/flights/search/params/FlightExtensions;Ljava/util/List;Lro/c$e0;)V", "component1", "()Ljava/lang/String;", "component2", "()Lro/c$y;", "component3", "()Lro/c$g;", "component4", "()Lro/c$c;", "component5", "()Lro/c$c0;", "component6", "()Lro/c$d;", "component7", "()Lro/c$p;", "component8", "()Lro/c$f0;", "component9", "()Lro/c$i;", "component10", "()Lro/c$q;", "component11", "()Ljava/util/List;", "component12", "()Lro/c$a0;", "component13", "component14", "()Lcom/expedia/flights/search/params/SliceInfo;", "component15", "()Lcom/expedia/flights/search/params/FlightExtensions;", "component16", "component17", "()Lro/c$e0;", "copy", "(Ljava/lang/String;Lro/c$y;Lro/c$g;Lro/c$c;Lro/c$c0;Lro/c$d;Lro/c$p;Lro/c$f0;Lro/c$i;Lro/c$q;Ljava/util/List;Lro/c$a0;Ljava/util/List;Lcom/expedia/flights/search/params/SliceInfo;Lcom/expedia/flights/search/params/FlightExtensions;Ljava/util/List;Lro/c$e0;)Lcom/expedia/flights/search/params/FlightsSearch;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getToolbarTitle", "Lro/c$y;", "getPageTitle", "Lro/c$g;", "getPageSubTitle", "Lro/c$c;", "getCheapestListingInfo", "Lro/c$c0;", "getStepIndicator", "Lro/c$d;", "getClientMetadata", "Lro/c$p;", "getListingResult", "Lro/c$f0;", "getUniversalSortAndFilterResult", "Lro/c$i;", "getFailedRequestMessaging", "Lro/c$q;", "getNoListingMessaging", "Ljava/util/List;", "getBanners", "Lro/c$a0;", "getShoppingContext", "getFlightsSheetList", "Lcom/expedia/flights/search/params/SliceInfo;", "getSliceInfo", "Lcom/expedia/flights/search/params/FlightExtensions;", "getFlightExtensions", "getFlightsSearchListingHeader", "Lro/c$e0;", "getToast", "Companion", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FlightsSearch {
    private final List<AndroidFlightsResultsFlightsSearchQuery.Banner> banners;
    private final AndroidFlightsResultsFlightsSearchQuery.CheapestListingInfo cheapestListingInfo;
    private final AndroidFlightsResultsFlightsSearchQuery.ClientMetadata clientMetadata;
    private final AndroidFlightsResultsFlightsSearchQuery.FailedRequestMessaging failedRequestMessaging;

    @NotNull
    private final FlightExtensions flightExtensions;
    private final List<AndroidFlightsResultsFlightsSearchQuery.FlightsSearchListingHeader> flightsSearchListingHeader;
    private final List<AndroidFlightsResultsFlightsSearchQuery.FlightsSheet> flightsSheetList;
    private final AndroidFlightsResultsFlightsSearchQuery.ListingResult listingResult;
    private final AndroidFlightsResultsFlightsSearchQuery.NoListingMessaging noListingMessaging;
    private final AndroidFlightsResultsFlightsSearchQuery.DisclaimerSubTitle pageSubTitle;
    private final AndroidFlightsResultsFlightsSearchQuery.PageTitle pageTitle;
    private final AndroidFlightsResultsFlightsSearchQuery.ShoppingContext shoppingContext;

    @NotNull
    private final SliceInfo sliceInfo;
    private final AndroidFlightsResultsFlightsSearchQuery.StepIndicator stepIndicator;
    private final AndroidFlightsResultsFlightsSearchQuery.Toast toast;
    private final String toolbarTitle;
    private final AndroidFlightsResultsFlightsSearchQuery.UniversalSortAndFilterResult universalSortAndFilterResult;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: FlightsSearchResultsData.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/flights/search/params/FlightsSearch$Companion;", "", "<init>", "()V", "Lro/c$f;", "queryData", "Lcom/expedia/flights/search/params/SlicesHolder;", "flightsSlicesWrapper", "Lmd0/b41;", "fareSeparationType", "Lcom/expedia/flights/search/params/FlightsSearch;", "convertResultsQueryToFlightsSearch", "(Lro/c$f;Lcom/expedia/flights/search/params/SlicesHolder;Lmd0/b41;)Lcom/expedia/flights/search/params/FlightsSearch;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final FlightsSearch convertResultsQueryToFlightsSearch(AndroidFlightsResultsFlightsSearchQuery.Data queryData, @NotNull SlicesHolder flightsSlicesWrapper, @NotNull b41 fareSeparationType) {
            Intrinsics.checkNotNullParameter(flightsSlicesWrapper, "flightsSlicesWrapper");
            Intrinsics.checkNotNullParameter(fareSeparationType, "fareSeparationType");
            if (queryData == null) {
                return null;
            }
            AndroidFlightsResultsFlightsSearchQuery.FlightsSearch kVarM206174a = queryData.getFlightsSearch();
            AndroidFlightsResultsFlightsSearchQuery.ListingResult pVarM206191g = kVarM206174a.getListingResult();
            AndroidFlightsResultsFlightsSearchQuery.OnFlightsLoadedListingResult rVarM206214a = pVarM206191g != null ? pVarM206191g.getOnFlightsLoadedListingResult() : null;
            return new FlightsSearch(flightsSlicesWrapper.getToolbarTitle(), flightsSlicesWrapper.getPageTitle(), flightsSlicesWrapper.getPageSubTitle(), kVarM206174a.getCheapestListingInfo(), kVarM206174a.getStepIndicator(), kVarM206174a.getClientMetadata(), rVarM206214a != null ? new AndroidFlightsResultsFlightsSearchQuery.ListingResult("", new AndroidFlightsResultsFlightsSearchQuery.OnFlightsLoadedListingResult(rVarM206214a.getAccessibilityMessage(), rVarM206214a.getAppliedFilterAccessibility(), rVarM206214a.getAppliedSortingAccessibility(), rVarM206214a.getPinnedListingUnavailableMessage(), flightsSlicesWrapper.getResultListItems(), rVarM206214a.getFlightsListingsAnalytics(), rVarM206214a.m206224g())) : null, kVarM206174a.getUniversalSortAndFilterResult(), kVarM206174a.getFailedRequestMessaging(), kVarM206174a.getNoListingMessaging(), kVarM206174a.m206185a(), kVarM206174a.getShoppingContext(), flightsSlicesWrapper.getFlightsSheetList(), new SliceInfo(flightsSlicesWrapper.getSliceResponseCount(), flightsSlicesWrapper.getTotalExpectedSliceCount(), fareSeparationType, flightsSlicesWrapper.isAllSlicesFailed()), new FlightExtensions(flightsSlicesWrapper.getResultTrackExtension(), flightsSlicesWrapper.getExtensionList()), kVarM206174a.m206189e(), flightsSlicesWrapper.getToast());
        }

        private Companion() {
        }
    }

    public FlightsSearch(String str, AndroidFlightsResultsFlightsSearchQuery.PageTitle yVar, AndroidFlightsResultsFlightsSearchQuery.DisclaimerSubTitle gVar, AndroidFlightsResultsFlightsSearchQuery.CheapestListingInfo cVar, AndroidFlightsResultsFlightsSearchQuery.StepIndicator c0Var, AndroidFlightsResultsFlightsSearchQuery.ClientMetadata dVar, AndroidFlightsResultsFlightsSearchQuery.ListingResult pVar, AndroidFlightsResultsFlightsSearchQuery.UniversalSortAndFilterResult f0Var, AndroidFlightsResultsFlightsSearchQuery.FailedRequestMessaging iVar, AndroidFlightsResultsFlightsSearchQuery.NoListingMessaging qVar, List<AndroidFlightsResultsFlightsSearchQuery.Banner> list, AndroidFlightsResultsFlightsSearchQuery.ShoppingContext a0Var, List<AndroidFlightsResultsFlightsSearchQuery.FlightsSheet> list2, @NotNull SliceInfo sliceInfo, @NotNull FlightExtensions flightExtensions, List<AndroidFlightsResultsFlightsSearchQuery.FlightsSearchListingHeader> list3, AndroidFlightsResultsFlightsSearchQuery.Toast e0Var) {
        Intrinsics.checkNotNullParameter(sliceInfo, "sliceInfo");
        Intrinsics.checkNotNullParameter(flightExtensions, "flightExtensions");
        this.toolbarTitle = str;
        this.pageTitle = yVar;
        this.pageSubTitle = gVar;
        this.cheapestListingInfo = cVar;
        this.stepIndicator = c0Var;
        this.clientMetadata = dVar;
        this.listingResult = pVar;
        this.universalSortAndFilterResult = f0Var;
        this.failedRequestMessaging = iVar;
        this.noListingMessaging = qVar;
        this.banners = list;
        this.shoppingContext = a0Var;
        this.flightsSheetList = list2;
        this.sliceInfo = sliceInfo;
        this.flightExtensions = flightExtensions;
        this.flightsSearchListingHeader = list3;
        this.toast = e0Var;
    }

    public static /* synthetic */ FlightsSearch copy$default(FlightsSearch flightsSearch, String str, AndroidFlightsResultsFlightsSearchQuery.PageTitle yVar, AndroidFlightsResultsFlightsSearchQuery.DisclaimerSubTitle gVar, AndroidFlightsResultsFlightsSearchQuery.CheapestListingInfo cVar, AndroidFlightsResultsFlightsSearchQuery.StepIndicator c0Var, AndroidFlightsResultsFlightsSearchQuery.ClientMetadata dVar, AndroidFlightsResultsFlightsSearchQuery.ListingResult pVar, AndroidFlightsResultsFlightsSearchQuery.UniversalSortAndFilterResult f0Var, AndroidFlightsResultsFlightsSearchQuery.FailedRequestMessaging iVar, AndroidFlightsResultsFlightsSearchQuery.NoListingMessaging qVar, List list, AndroidFlightsResultsFlightsSearchQuery.ShoppingContext a0Var, List list2, SliceInfo sliceInfo, FlightExtensions flightExtensions, List list3, AndroidFlightsResultsFlightsSearchQuery.Toast e0Var, int i14, Object obj) {
        AndroidFlightsResultsFlightsSearchQuery.Toast e0Var2;
        List list4;
        String str2;
        FlightsSearch flightsSearch2;
        FlightExtensions flightExtensions2;
        AndroidFlightsResultsFlightsSearchQuery.PageTitle yVar2;
        AndroidFlightsResultsFlightsSearchQuery.DisclaimerSubTitle gVar2;
        AndroidFlightsResultsFlightsSearchQuery.CheapestListingInfo cVar2;
        AndroidFlightsResultsFlightsSearchQuery.StepIndicator c0Var2;
        AndroidFlightsResultsFlightsSearchQuery.ClientMetadata dVar2;
        AndroidFlightsResultsFlightsSearchQuery.ListingResult pVar2;
        AndroidFlightsResultsFlightsSearchQuery.UniversalSortAndFilterResult f0Var2;
        AndroidFlightsResultsFlightsSearchQuery.FailedRequestMessaging iVar2;
        AndroidFlightsResultsFlightsSearchQuery.NoListingMessaging qVar2;
        List list5;
        AndroidFlightsResultsFlightsSearchQuery.ShoppingContext a0Var2;
        List list6;
        SliceInfo sliceInfo2;
        String str3 = (i14 & 1) != 0 ? flightsSearch.toolbarTitle : str;
        AndroidFlightsResultsFlightsSearchQuery.PageTitle yVar3 = (i14 & 2) != 0 ? flightsSearch.pageTitle : yVar;
        AndroidFlightsResultsFlightsSearchQuery.DisclaimerSubTitle gVar3 = (i14 & 4) != 0 ? flightsSearch.pageSubTitle : gVar;
        AndroidFlightsResultsFlightsSearchQuery.CheapestListingInfo cVar3 = (i14 & 8) != 0 ? flightsSearch.cheapestListingInfo : cVar;
        AndroidFlightsResultsFlightsSearchQuery.StepIndicator c0Var3 = (i14 & 16) != 0 ? flightsSearch.stepIndicator : c0Var;
        AndroidFlightsResultsFlightsSearchQuery.ClientMetadata dVar3 = (i14 & 32) != 0 ? flightsSearch.clientMetadata : dVar;
        AndroidFlightsResultsFlightsSearchQuery.ListingResult pVar3 = (i14 & 64) != 0 ? flightsSearch.listingResult : pVar;
        AndroidFlightsResultsFlightsSearchQuery.UniversalSortAndFilterResult f0Var3 = (i14 & 128) != 0 ? flightsSearch.universalSortAndFilterResult : f0Var;
        AndroidFlightsResultsFlightsSearchQuery.FailedRequestMessaging iVar3 = (i14 & 256) != 0 ? flightsSearch.failedRequestMessaging : iVar;
        AndroidFlightsResultsFlightsSearchQuery.NoListingMessaging qVar3 = (i14 & 512) != 0 ? flightsSearch.noListingMessaging : qVar;
        List list7 = (i14 & 1024) != 0 ? flightsSearch.banners : list;
        AndroidFlightsResultsFlightsSearchQuery.ShoppingContext a0Var3 = (i14 & 2048) != 0 ? flightsSearch.shoppingContext : a0Var;
        List list8 = (i14 & 4096) != 0 ? flightsSearch.flightsSheetList : list2;
        SliceInfo sliceInfo3 = (i14 & Segment.SIZE) != 0 ? flightsSearch.sliceInfo : sliceInfo;
        String str4 = str3;
        FlightExtensions flightExtensions3 = (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? flightsSearch.flightExtensions : flightExtensions;
        List list9 = (i14 & 32768) != 0 ? flightsSearch.flightsSearchListingHeader : list3;
        if ((i14 & 65536) != 0) {
            list4 = list9;
            e0Var2 = flightsSearch.toast;
            flightExtensions2 = flightExtensions3;
            yVar2 = yVar3;
            gVar2 = gVar3;
            cVar2 = cVar3;
            c0Var2 = c0Var3;
            dVar2 = dVar3;
            pVar2 = pVar3;
            f0Var2 = f0Var3;
            iVar2 = iVar3;
            qVar2 = qVar3;
            list5 = list7;
            a0Var2 = a0Var3;
            list6 = list8;
            sliceInfo2 = sliceInfo3;
            str2 = str4;
            flightsSearch2 = flightsSearch;
        } else {
            e0Var2 = e0Var;
            list4 = list9;
            str2 = str4;
            flightsSearch2 = flightsSearch;
            flightExtensions2 = flightExtensions3;
            yVar2 = yVar3;
            gVar2 = gVar3;
            cVar2 = cVar3;
            c0Var2 = c0Var3;
            dVar2 = dVar3;
            pVar2 = pVar3;
            f0Var2 = f0Var3;
            iVar2 = iVar3;
            qVar2 = qVar3;
            list5 = list7;
            a0Var2 = a0Var3;
            list6 = list8;
            sliceInfo2 = sliceInfo3;
        }
        return flightsSearch2.copy(str2, yVar2, gVar2, cVar2, c0Var2, dVar2, pVar2, f0Var2, iVar2, qVar2, list5, a0Var2, list6, sliceInfo2, flightExtensions2, list4, e0Var2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getToolbarTitle() {
        return this.toolbarTitle;
    }

    /* renamed from: component10, reason: from getter */
    public final AndroidFlightsResultsFlightsSearchQuery.NoListingMessaging getNoListingMessaging() {
        return this.noListingMessaging;
    }

    public final List<AndroidFlightsResultsFlightsSearchQuery.Banner> component11() {
        return this.banners;
    }

    /* renamed from: component12, reason: from getter */
    public final AndroidFlightsResultsFlightsSearchQuery.ShoppingContext getShoppingContext() {
        return this.shoppingContext;
    }

    public final List<AndroidFlightsResultsFlightsSearchQuery.FlightsSheet> component13() {
        return this.flightsSheetList;
    }

    @NotNull
    /* renamed from: component14, reason: from getter */
    public final SliceInfo getSliceInfo() {
        return this.sliceInfo;
    }

    @NotNull
    /* renamed from: component15, reason: from getter */
    public final FlightExtensions getFlightExtensions() {
        return this.flightExtensions;
    }

    public final List<AndroidFlightsResultsFlightsSearchQuery.FlightsSearchListingHeader> component16() {
        return this.flightsSearchListingHeader;
    }

    /* renamed from: component17, reason: from getter */
    public final AndroidFlightsResultsFlightsSearchQuery.Toast getToast() {
        return this.toast;
    }

    /* renamed from: component2, reason: from getter */
    public final AndroidFlightsResultsFlightsSearchQuery.PageTitle getPageTitle() {
        return this.pageTitle;
    }

    /* renamed from: component3, reason: from getter */
    public final AndroidFlightsResultsFlightsSearchQuery.DisclaimerSubTitle getPageSubTitle() {
        return this.pageSubTitle;
    }

    /* renamed from: component4, reason: from getter */
    public final AndroidFlightsResultsFlightsSearchQuery.CheapestListingInfo getCheapestListingInfo() {
        return this.cheapestListingInfo;
    }

    /* renamed from: component5, reason: from getter */
    public final AndroidFlightsResultsFlightsSearchQuery.StepIndicator getStepIndicator() {
        return this.stepIndicator;
    }

    /* renamed from: component6, reason: from getter */
    public final AndroidFlightsResultsFlightsSearchQuery.ClientMetadata getClientMetadata() {
        return this.clientMetadata;
    }

    /* renamed from: component7, reason: from getter */
    public final AndroidFlightsResultsFlightsSearchQuery.ListingResult getListingResult() {
        return this.listingResult;
    }

    /* renamed from: component8, reason: from getter */
    public final AndroidFlightsResultsFlightsSearchQuery.UniversalSortAndFilterResult getUniversalSortAndFilterResult() {
        return this.universalSortAndFilterResult;
    }

    /* renamed from: component9, reason: from getter */
    public final AndroidFlightsResultsFlightsSearchQuery.FailedRequestMessaging getFailedRequestMessaging() {
        return this.failedRequestMessaging;
    }

    @NotNull
    public final FlightsSearch copy(String toolbarTitle, AndroidFlightsResultsFlightsSearchQuery.PageTitle pageTitle, AndroidFlightsResultsFlightsSearchQuery.DisclaimerSubTitle pageSubTitle, AndroidFlightsResultsFlightsSearchQuery.CheapestListingInfo cheapestListingInfo, AndroidFlightsResultsFlightsSearchQuery.StepIndicator stepIndicator, AndroidFlightsResultsFlightsSearchQuery.ClientMetadata clientMetadata, AndroidFlightsResultsFlightsSearchQuery.ListingResult listingResult, AndroidFlightsResultsFlightsSearchQuery.UniversalSortAndFilterResult universalSortAndFilterResult, AndroidFlightsResultsFlightsSearchQuery.FailedRequestMessaging failedRequestMessaging, AndroidFlightsResultsFlightsSearchQuery.NoListingMessaging noListingMessaging, List<AndroidFlightsResultsFlightsSearchQuery.Banner> banners, AndroidFlightsResultsFlightsSearchQuery.ShoppingContext shoppingContext, List<AndroidFlightsResultsFlightsSearchQuery.FlightsSheet> flightsSheetList, @NotNull SliceInfo sliceInfo, @NotNull FlightExtensions flightExtensions, List<AndroidFlightsResultsFlightsSearchQuery.FlightsSearchListingHeader> flightsSearchListingHeader, AndroidFlightsResultsFlightsSearchQuery.Toast toast) {
        Intrinsics.checkNotNullParameter(sliceInfo, "sliceInfo");
        Intrinsics.checkNotNullParameter(flightExtensions, "flightExtensions");
        return new FlightsSearch(toolbarTitle, pageTitle, pageSubTitle, cheapestListingInfo, stepIndicator, clientMetadata, listingResult, universalSortAndFilterResult, failedRequestMessaging, noListingMessaging, banners, shoppingContext, flightsSheetList, sliceInfo, flightExtensions, flightsSearchListingHeader, toast);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsSearch)) {
            return false;
        }
        FlightsSearch flightsSearch = (FlightsSearch) other;
        return Intrinsics.m123810e(this.toolbarTitle, flightsSearch.toolbarTitle) && Intrinsics.m123810e(this.pageTitle, flightsSearch.pageTitle) && Intrinsics.m123810e(this.pageSubTitle, flightsSearch.pageSubTitle) && Intrinsics.m123810e(this.cheapestListingInfo, flightsSearch.cheapestListingInfo) && Intrinsics.m123810e(this.stepIndicator, flightsSearch.stepIndicator) && Intrinsics.m123810e(this.clientMetadata, flightsSearch.clientMetadata) && Intrinsics.m123810e(this.listingResult, flightsSearch.listingResult) && Intrinsics.m123810e(this.universalSortAndFilterResult, flightsSearch.universalSortAndFilterResult) && Intrinsics.m123810e(this.failedRequestMessaging, flightsSearch.failedRequestMessaging) && Intrinsics.m123810e(this.noListingMessaging, flightsSearch.noListingMessaging) && Intrinsics.m123810e(this.banners, flightsSearch.banners) && Intrinsics.m123810e(this.shoppingContext, flightsSearch.shoppingContext) && Intrinsics.m123810e(this.flightsSheetList, flightsSearch.flightsSheetList) && Intrinsics.m123810e(this.sliceInfo, flightsSearch.sliceInfo) && Intrinsics.m123810e(this.flightExtensions, flightsSearch.flightExtensions) && Intrinsics.m123810e(this.flightsSearchListingHeader, flightsSearch.flightsSearchListingHeader) && Intrinsics.m123810e(this.toast, flightsSearch.toast);
    }

    public final List<AndroidFlightsResultsFlightsSearchQuery.Banner> getBanners() {
        return this.banners;
    }

    public final AndroidFlightsResultsFlightsSearchQuery.CheapestListingInfo getCheapestListingInfo() {
        return this.cheapestListingInfo;
    }

    public final AndroidFlightsResultsFlightsSearchQuery.ClientMetadata getClientMetadata() {
        return this.clientMetadata;
    }

    public final AndroidFlightsResultsFlightsSearchQuery.FailedRequestMessaging getFailedRequestMessaging() {
        return this.failedRequestMessaging;
    }

    @NotNull
    public final FlightExtensions getFlightExtensions() {
        return this.flightExtensions;
    }

    public final List<AndroidFlightsResultsFlightsSearchQuery.FlightsSearchListingHeader> getFlightsSearchListingHeader() {
        return this.flightsSearchListingHeader;
    }

    public final List<AndroidFlightsResultsFlightsSearchQuery.FlightsSheet> getFlightsSheetList() {
        return this.flightsSheetList;
    }

    public final AndroidFlightsResultsFlightsSearchQuery.ListingResult getListingResult() {
        return this.listingResult;
    }

    public final AndroidFlightsResultsFlightsSearchQuery.NoListingMessaging getNoListingMessaging() {
        return this.noListingMessaging;
    }

    public final AndroidFlightsResultsFlightsSearchQuery.DisclaimerSubTitle getPageSubTitle() {
        return this.pageSubTitle;
    }

    public final AndroidFlightsResultsFlightsSearchQuery.PageTitle getPageTitle() {
        return this.pageTitle;
    }

    public final AndroidFlightsResultsFlightsSearchQuery.ShoppingContext getShoppingContext() {
        return this.shoppingContext;
    }

    @NotNull
    public final SliceInfo getSliceInfo() {
        return this.sliceInfo;
    }

    public final AndroidFlightsResultsFlightsSearchQuery.StepIndicator getStepIndicator() {
        return this.stepIndicator;
    }

    public final AndroidFlightsResultsFlightsSearchQuery.Toast getToast() {
        return this.toast;
    }

    public final String getToolbarTitle() {
        return this.toolbarTitle;
    }

    public final AndroidFlightsResultsFlightsSearchQuery.UniversalSortAndFilterResult getUniversalSortAndFilterResult() {
        return this.universalSortAndFilterResult;
    }

    public int hashCode() {
        String str = this.toolbarTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        AndroidFlightsResultsFlightsSearchQuery.PageTitle yVar = this.pageTitle;
        int iHashCode2 = (iHashCode + (yVar == null ? 0 : yVar.hashCode())) * 31;
        AndroidFlightsResultsFlightsSearchQuery.DisclaimerSubTitle gVar = this.pageSubTitle;
        int iHashCode3 = (iHashCode2 + (gVar == null ? 0 : gVar.hashCode())) * 31;
        AndroidFlightsResultsFlightsSearchQuery.CheapestListingInfo cVar = this.cheapestListingInfo;
        int iHashCode4 = (iHashCode3 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        AndroidFlightsResultsFlightsSearchQuery.StepIndicator c0Var = this.stepIndicator;
        int iHashCode5 = (iHashCode4 + (c0Var == null ? 0 : c0Var.hashCode())) * 31;
        AndroidFlightsResultsFlightsSearchQuery.ClientMetadata dVar = this.clientMetadata;
        int iHashCode6 = (iHashCode5 + (dVar == null ? 0 : dVar.hashCode())) * 31;
        AndroidFlightsResultsFlightsSearchQuery.ListingResult pVar = this.listingResult;
        int iHashCode7 = (iHashCode6 + (pVar == null ? 0 : pVar.hashCode())) * 31;
        AndroidFlightsResultsFlightsSearchQuery.UniversalSortAndFilterResult f0Var = this.universalSortAndFilterResult;
        int iHashCode8 = (iHashCode7 + (f0Var == null ? 0 : f0Var.hashCode())) * 31;
        AndroidFlightsResultsFlightsSearchQuery.FailedRequestMessaging iVar = this.failedRequestMessaging;
        int iHashCode9 = (iHashCode8 + (iVar == null ? 0 : iVar.hashCode())) * 31;
        AndroidFlightsResultsFlightsSearchQuery.NoListingMessaging qVar = this.noListingMessaging;
        int iHashCode10 = (iHashCode9 + (qVar == null ? 0 : qVar.hashCode())) * 31;
        List<AndroidFlightsResultsFlightsSearchQuery.Banner> list = this.banners;
        int iHashCode11 = (iHashCode10 + (list == null ? 0 : list.hashCode())) * 31;
        AndroidFlightsResultsFlightsSearchQuery.ShoppingContext a0Var = this.shoppingContext;
        int iHashCode12 = (iHashCode11 + (a0Var == null ? 0 : a0Var.hashCode())) * 31;
        List<AndroidFlightsResultsFlightsSearchQuery.FlightsSheet> list2 = this.flightsSheetList;
        int iHashCode13 = (((((iHashCode12 + (list2 == null ? 0 : list2.hashCode())) * 31) + this.sliceInfo.hashCode()) * 31) + this.flightExtensions.hashCode()) * 31;
        List<AndroidFlightsResultsFlightsSearchQuery.FlightsSearchListingHeader> list3 = this.flightsSearchListingHeader;
        int iHashCode14 = (iHashCode13 + (list3 == null ? 0 : list3.hashCode())) * 31;
        AndroidFlightsResultsFlightsSearchQuery.Toast e0Var = this.toast;
        return iHashCode14 + (e0Var != null ? e0Var.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsSearch(toolbarTitle=" + this.toolbarTitle + ", pageTitle=" + this.pageTitle + ", pageSubTitle=" + this.pageSubTitle + ", cheapestListingInfo=" + this.cheapestListingInfo + ", stepIndicator=" + this.stepIndicator + ", clientMetadata=" + this.clientMetadata + ", listingResult=" + this.listingResult + ", universalSortAndFilterResult=" + this.universalSortAndFilterResult + ", failedRequestMessaging=" + this.failedRequestMessaging + ", noListingMessaging=" + this.noListingMessaging + ", banners=" + this.banners + ", shoppingContext=" + this.shoppingContext + ", flightsSheetList=" + this.flightsSheetList + ", sliceInfo=" + this.sliceInfo + ", flightExtensions=" + this.flightExtensions + ", flightsSearchListingHeader=" + this.flightsSearchListingHeader + ", toast=" + this.toast + ")";
    }

    public /* synthetic */ FlightsSearch(String str, AndroidFlightsResultsFlightsSearchQuery.PageTitle yVar, AndroidFlightsResultsFlightsSearchQuery.DisclaimerSubTitle gVar, AndroidFlightsResultsFlightsSearchQuery.CheapestListingInfo cVar, AndroidFlightsResultsFlightsSearchQuery.StepIndicator c0Var, AndroidFlightsResultsFlightsSearchQuery.ClientMetadata dVar, AndroidFlightsResultsFlightsSearchQuery.ListingResult pVar, AndroidFlightsResultsFlightsSearchQuery.UniversalSortAndFilterResult f0Var, AndroidFlightsResultsFlightsSearchQuery.FailedRequestMessaging iVar, AndroidFlightsResultsFlightsSearchQuery.NoListingMessaging qVar, List list, AndroidFlightsResultsFlightsSearchQuery.ShoppingContext a0Var, List list2, SliceInfo sliceInfo, FlightExtensions flightExtensions, List list3, AndroidFlightsResultsFlightsSearchQuery.Toast e0Var, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, yVar, gVar, cVar, c0Var, dVar, pVar, f0Var, iVar, qVar, list, a0Var, list2, sliceInfo, flightExtensions, list3, e0Var);
    }
}
