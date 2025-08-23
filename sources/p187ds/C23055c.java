package p187ds;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46464b0;
import ma.C46491p;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import ma.CompiledCondition;
import md0.a10;
import md0.bf1;
import md0.cb3;
import md0.d21;
import md0.ef1;
import md0.h61;
import md0.i21;
import md0.i81;
import md0.j81;
import md0.j91;
import md0.k61;
import md0.k81;
import md0.kw0;
import md0.l61;
import md0.l71;
import md0.l91;
import md0.n81;
import md0.nc1;
import md0.o53;
import md0.rz0;
import md0.s31;
import md0.s91;
import md0.t91;
import md0.ub1;
import md0.v33;
import md0.x91;
import md0.ye1;
import md0.ye3;
import md0.yz0;
import md0.zq0;
import mq.C52920b0;
import mq.C52985r1;
import mq.C52991t;
import mq.C52993t1;
import mq.C53005x0;
import org.jetbrains.annotations.NotNull;
import p016ak.C1192h0;
import p016ak.C1218q;
import p247fs.C27941c;
import p288he.C31910k2;
import p405le.C43643d;
import p750xr.C83617b0;
import p750xr.C83619b2;
import p750xr.C83629e0;
import p750xr.C83647i2;
import p750xr.C83654k1;
import p750xr.C83659l2;
import p750xr.C83665n0;

/* compiled from: AndroidFlightsResultsFlightsSearchQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\bB\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0007R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0007R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0007R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\u0007R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010\u0007R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010\u0007R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010\u0007R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010\u0007R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010\u0007R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010\u0007R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010\u0007R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010\u0007R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010\u0007R\u001d\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\bC\u0010\u0007\u001a\u0004\bD\u0010E¨\u0006G"}, m122960d2 = {"Lds/c;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__title", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__items", "d", "__disclaimerSubTitle", "e", "__pageTitle", PhoneLaunchActivity.TAG, "__cheapestListingInfo", "g", "__stepIndicator", "h", "__pageNameAnalytics", "i", "__responseMetrics", "j", "__evaluatedExperiments", "k", "__onFlightsPWAMetadata", "l", "__clientMetadata", "m", "__onFlightsOneKeyBannerListing", "n", "__onFlightsManagedBannerListing", "o", "__listings", "p", "__onViewedAnalytics", "q", "__bestSortDisplayedAnalytics", "r", "__sponsoredUpsellAvailableAnalytics", "s", "__flightsListingsAnalytics", "t", "__toasts", "u", "__onFlightsLoadedListingResult", Defaults.ABLY_VERSION_PARAM, "__listingResult", "w", "__universalSortAndFilterResult", "x", "__failedRequestMessaging", "y", "__noListingMessaging", "z", "__banners", "A", "__shoppingContext", "B", "__onFlightsSearchListingHeaderContent", "C", "__flightsSearchListingHeader", "D", "__flightsSheets", "E", "__flightsSearch", "F", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ds.c */
/* loaded from: classes14.dex */
public final class C23055c {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __shoppingContext;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onFlightsSearchListingHeaderContent;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsSearchListingHeader;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsSheets;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsSearch;

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: a */
    @NotNull
    public static final C23055c f79945a = new C23055c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __title;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __items;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __disclaimerSubTitle;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __pageTitle;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cheapestListingInfo;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __stepIndicator;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __pageNameAnalytics;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __responseMetrics;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __evaluatedExperiments;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onFlightsPWAMetadata;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clientMetadata;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onFlightsOneKeyBannerListing;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onFlightsManagedBannerListing;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __listings;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onViewedAnalytics;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __bestSortDisplayedAnalytics;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __sponsoredUpsellAvailableAnalytics;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsListingsAnalytics;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __toasts;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onFlightsLoadedListingResult;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __listingResult;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __universalSortAndFilterResult;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __failedRequestMessaging;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __noListingMessaging;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __banners;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("shortMessage", companion.m149368a()).m146484c());
        __title = listM123518e;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsPhrasePart", C41063f.m123530q("FlightsPhraseDialogNode", "FlightsPhraseLinkNode", "FlightsPhraseTextNode")).m146496c(C52985r1.f212347a.m166470a()).m146494a());
        __items = listM123530q;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("items", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(k81.INSTANCE.m152589a())))).m146486e(listM123530q).m146484c());
        __disclaimerSubTitle = listM123518e2;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("title", C46503v.m146498b(l91.INSTANCE.m153165a())).m146486e(listM123518e).m146484c(), new C46499t.a("disclaimerSubTitle", j81.INSTANCE.m152026a()).m146486e(listM123518e2).m146484c());
        __pageTitle = listM123530q2;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(new C46499t.a(AppsFlyerConstants.PRICE, C46503v.m146498b(companion.m149368a())).m146484c());
        __cheapestListingInfo = listM123518e3;
        List<AbstractC46511z> listM123518e4 = C41062e.m123518e(new C46499t.a("journeyContinuationId", C46503v.m146498b(companion.m149368a())).m146484c());
        __stepIndicator = listM123518e4;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("FlightsAnalytics", C41062e.m123518e("FlightsAnalytics"));
        C52920b0 c52920b0 = C52920b0.f212046a;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c52920b0.m166405a()).m146494a());
        __pageNameAnalytics = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("name", C46503v.m146498b(l71.INSTANCE.m153136a())).m146484c(), new C46499t.a("value", C46503v.m146498b(companion.m149368a())).m146484c());
        __responseMetrics = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("bucket", C46503v.m146498b(bf1.INSTANCE.m147782a())).m146484c(), new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c());
        __evaluatedExperiments = listM123530q5;
        C46499t c46499tM146484c2 = new C46499t.a("pageName", C46503v.m146498b(companion.m149368a())).m146484c();
        yz0.Companion companion2 = yz0.INSTANCE;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(c46499tM146484c2, new C46499t.a("pageNameAnalytics", C46503v.m146498b(companion2.m163129a())).m146486e(listM123530q3).m146484c(), new C46499t.a("responseTags", C46503v.m146497a(C46503v.m146498b(o53.INSTANCE.m154863a()))).m146484c(), new C46499t.a("responseMetrics", C46503v.m146497a(C46503v.m146498b(j91.INSTANCE.m152038a()))).m146486e(listM123530q4).m146484c(), new C46499t.a("evaluatedExperiments", C46503v.m146497a(C46503v.m146498b(kw0.INSTANCE.m152947a()))).m146486e(listM123530q5).m146484c());
        __onFlightsPWAMetadata = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsPWAMetadata", C41062e.m123518e("FlightsPWAMetadata")).m146496c(listM123530q6).m146494a());
        __clientMetadata = listM123530q7;
        ye1.Companion companion3 = ye1.INSTANCE;
        List<AbstractC46511z> listM123518e5 = C41062e.m123518e(new C46499t.a("_noop", companion3.m162790a()).m146484c());
        __onFlightsOneKeyBannerListing = listM123518e5;
        List<AbstractC46511z> listM123518e6 = C41062e.m123518e(new C46499t.a("_noop", companion3.m162790a()).m146484c());
        __onFlightsManagedBannerListing = listM123518e6;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsHeaderListing", C41062e.m123518e("FlightsHeaderListing")).m146496c(C53005x0.f212489a.m166490a()).m146494a(), new C46501u.a("FlightsBargainFareOffer", C41062e.m123518e("FlightsBargainFareOffer")).m146496c(C83617b0.f344790a.m263555a()).m146494a(), new C46501u.a("FlightsStandardOffer", C41062e.m123518e("FlightsStandardOffer")).m146496c(C83647i2.f344945a.m263585a()).m146494a(), new C46501u.a("FlightsListingMessagingCard", C41062e.m123518e("FlightsListingMessagingCard")).m146496c(C83654k1.f344988a.m263592a()).m146494a(), new C46501u.a("FlightsCarryOverFiltersCard", C41062e.m123518e("FlightsCarryOverFiltersCard")).m146495b(C41062e.m123518e(new CompiledCondition("includeCarryOverFilter", false))).m146496c(C83629e0.f344851a.m263567a()).m146494a(), new C46501u.a("InsurtechPrimingCardListing", C41062e.m123518e("InsurtechPrimingCardListing")).m146496c(C1218q.f6205a.m3763a()).m146494a(), new C46501u.a("FlightsOneKeyBannerListing", C41062e.m123518e("FlightsOneKeyBannerListing")).m146496c(listM123518e5).m146494a(), new C46501u.a("FlightsManagedBannerListing", C41062e.m123518e("FlightsManagedBannerListing")).m146496c(listM123518e6).m146494a(), new C46501u.a("FlightsSponsoredContentAdListing", C41062e.m123518e("FlightsSponsoredContentAdListing")).m146496c(C83619b2.f344809a.m263557a()).m146494a(), new C46501u.a("FlightsCrossSellMessage", C41062e.m123518e("FlightsCrossSellMessage")).m146496c(C83665n0.f345036a.m263603a()).m146494a());
        __listings = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsAnalytics", C41062e.m123518e("FlightsAnalytics")).m146496c(c52920b0.m166405a()).m146494a());
        __onViewedAnalytics = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsAnalytics", C41062e.m123518e("FlightsAnalytics")).m146496c(c52920b0.m166405a()).m146494a());
        __bestSortDisplayedAnalytics = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43643d.f174768a.m137079a()).m146494a());
        __sponsoredUpsellAvailableAnalytics = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("onViewedAnalytics", C46503v.m146498b(companion2.m163129a())).m146486e(listM123530q9).m146484c(), new C46499t.a("bestSortDisplayedAnalytics", companion2.m163129a()).m146486e(listM123530q10).m146484c(), new C46499t.a("sponsoredUpsellAvailableAnalytics", a10.INSTANCE.m147017a()).m146486e(listM123530q11).m146484c());
        __flightsListingsAnalytics = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSToast", C41062e.m123518e("EGDSToast")).m146496c(C31910k2.f119938a.m94597a()).m146494a());
        __toasts = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("accessibilityMessage", companion.m149368a()).m146484c(), new C46499t.a("appliedFilterAccessibility", companion.m149368a()).m146484c(), new C46499t.a("appliedSortingAccessibility", companion.m149368a()).m146484c(), new C46499t.a("pinnedListingUnavailableMessage", companion.m149368a()).m146484c(), new C46499t.a("listings", C46503v.m146497a(C46503v.m146498b(h61.INSTANCE.m150924a()))).m146486e(listM123530q8).m146484c(), new C46499t.a("flightsListingsAnalytics", C46503v.m146498b(l61.INSTANCE.m153121a())).m146486e(listM123530q12).m146484c(), new C46499t.a("toasts", C46503v.m146497a(C46503v.m146498b(zq0.INSTANCE.m163532a()))).m146486e(listM123530q13).m146484c());
        __onFlightsLoadedListingResult = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsLoadedListingResult", C41062e.m123518e("FlightsLoadedListingResult")).m146496c(listM123530q14).m146494a());
        __listingResult = listM123530q15;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingSortAndFilters", C41062e.m123518e("ShoppingSortAndFilters")).m146496c(C83659l2.f345013a.m263597a()).m146494a());
        __universalSortAndFilterResult = listM123530q16;
        C46499t c46499tM146484c3 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("FlightsErrorMessagingPresentation", C41063f.m123530q("FlightsActionableErrorMessaging", "FlightsCriticalErrorMessaging", "FlightsInfoMessagingPresentation", "FlightsNoFlightsFoundMessaging", "FlightsNoFlightsFoundWithFilterMessaging", "FlightsSmartNoFlightsFoundMessaging"));
        C52991t c52991t = C52991t.f212370a;
        List<AbstractC46511z> listM123530q17 = C41063f.m123530q(c46499tM146484c3, aVar2.m146496c(c52991t.m166476a()).m146494a());
        __failedRequestMessaging = listM123530q17;
        List<AbstractC46511z> listM123530q18 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsErrorMessagingPresentation", C41063f.m123530q("FlightsActionableErrorMessaging", "FlightsCriticalErrorMessaging", "FlightsInfoMessagingPresentation", "FlightsNoFlightsFoundMessaging", "FlightsNoFlightsFoundWithFilterMessaging", "FlightsSmartNoFlightsFoundMessaging")).m146496c(c52991t.m166476a()).m146494a());
        __noListingMessaging = listM123530q18;
        List<AbstractC46511z> listM123530q19 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsPlacard", C41063f.m123530q("FlightsBadgePlacard", "FlightsCollapsiblePlacard", "FlightsIconPlacard", "FlightsImagePlacard", "FlightsMarkPlacard", "FlightsTextPlacard")).m146496c(C52993t1.f212375a.m166478a()).m146494a());
        __banners = listM123530q19;
        List<AbstractC46511z> listM123530q20 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingContext", C41062e.m123518e("ShoppingContext")).m146496c(C1192h0.f6081a.m3737a()).m146494a());
        __shoppingContext = listM123530q20;
        List<AbstractC46511z> listM123530q21 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("type", C46503v.m146498b(t91.INSTANCE.m158479a())).m146484c());
        __onFlightsSearchListingHeaderContent = listM123530q21;
        List<AbstractC46511z> listM123530q22 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsSearchListingHeaderContent", C41062e.m123518e("FlightsSearchListingHeaderContent")).m146496c(listM123530q21).m146494a());
        __flightsSearchListingHeader = listM123530q22;
        List<AbstractC46511z> listM123530q23 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsSheetType", C41062e.m123518e("FlightsSheetType")).m146496c(C27941c.f103489a.m83255a()).m146494a());
        __flightsSheets = listM123530q23;
        C46499t c46499tM146484c4 = new C46499t.a("pageTitle", i81.INSTANCE.m151489a()).m146486e(listM123530q2).m146484c();
        C46499t c46499tM146484c5 = new C46499t.a("cheapestListingInfo", d21.INSTANCE.m148648a()).m146486e(listM123518e3).m146484c();
        C46499t c46499tM146484c6 = new C46499t.a("stepIndicator", nc1.INSTANCE.m154333a()).m146486e(listM123518e4).m146484c();
        C46499t c46499tM146484c7 = new C46499t.a("clientMetadata", i21.INSTANCE.m151397a()).m146486e(listM123530q7).m146484c();
        C46499t c46499tM146484c8 = new C46499t.a("listingResult", k61.INSTANCE.m152566a()).m146486e(listM123530q15).m146484c();
        C46499t.a aVar3 = new C46499t.a("universalSortAndFilterResult", ye3.INSTANCE.m162798a());
        x91.Companion companion4 = x91.INSTANCE;
        List<AbstractC46511z> listM123530q24 = C41063f.m123530q(c46499tM146484c4, c46499tM146484c5, c46499tM146484c6, c46499tM146484c7, c46499tM146484c8, aVar3.m146483b(C41062e.m123518e(new C46491p.a(companion4.m162186b()).m146463b("LOADED").m146462a())).m146486e(listM123530q16).m146484c(), new C46499t.a("failedRequestMessaging", rz0.INSTANCE.m157040a()).m146486e(listM123530q17).m146484c(), new C46499t.a("noListingMessaging", s31.INSTANCE.m157109a()).m146486e(listM123530q18).m146484c(), new C46499t.a("banners", C46503v.m146497a(C46503v.m146498b(n81.INSTANCE.m154283a()))).m146486e(listM123530q19).m146484c(), new C46499t.a(FlightsConstants.SHOPPING_CONTEXT, cb3.INSTANCE.m148242a()).m146486e(listM123530q20).m146484c(), new C46499t.a("flightsSearchListingHeader", C46503v.m146497a(C46503v.m146498b(s91.INSTANCE.m157191a()))).m146486e(listM123530q22).m146484c(), new C46499t.a("flightsSheets", C46503v.m146497a(C46503v.m146498b(ub1.INSTANCE.m159069a()))).m146486e(listM123530q23).m146484c());
        __flightsSearch = listM123530q24;
        C46499t.a aVar4 = new C46499t.a("flightsSearch", C46503v.m146498b(companion4.m162185a()));
        v33.Companion companion5 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar4.m146483b(C41063f.m123530q(new C46491p.a(companion5.m160402K3()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion5.m160416L3()).m146463b(new C46464b0("faresSeparationType")).m146462a(), new C46491p.a(companion5.m160430M3()).m146463b(new C46464b0("flightsDevicePermissionsInput")).m146462a(), new C46491p.a(companion5.m160444N3()).m146463b(new C46464b0("flightsListingsViewType")).m146462a(), new C46491p.a(companion5.m160458O3()).m146463b(new C46464b0("flightsSearchComponentCriteria")).m146462a(), new C46491p.a(companion5.m160472P3()).m146463b(new C46464b0("flightsSearchContext")).m146462a(), new C46491p.a(companion5.m160500R3()).m146463b(new C46464b0("insuranceCriteria")).m146462a(), new C46491p.a(companion5.m160514S3()).m146463b(new C46464b0("journeyCriteria")).m146462a(), new C46491p.a(companion5.m160528T3()).m146463b(new C46464b0("queryState")).m146462a(), new C46491p.a(companion5.m160542U3()).m146463b(new C46464b0("searchFiltersList")).m146462a(), new C46491p.a(companion5.m160556V3()).m146463b(new C46464b0("searchPagination")).m146462a(), new C46491p.a(companion5.m160570W3()).m146463b(new C46464b0("searchPreferences")).m146462a(), new C46491p.a(companion5.m160584X3()).m146463b(new C46464b0(FlightsConstants.SHOPPING_CONTEXT)).m146462a(), new C46491p.a(companion5.m160597Y3()).m146463b(new C46464b0("shoppingSearchCriteria")).m146462a(), new C46491p.a(companion5.m160624a4()).m146463b(new C46464b0("sortOption")).m146462a(), new C46491p.a(companion5.m160652c4()).m146463b(new C46464b0("travelerDetails")).m146462a())).m146486e(listM123530q24).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m67568a() {
        return __root;
    }
}
