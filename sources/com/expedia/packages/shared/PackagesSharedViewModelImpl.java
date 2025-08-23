package com.expedia.packages.shared;

import com.expedia.bookings.androidcommon.commerce.action.ResultsTemplateActions;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookings.data.packages.CarSearchCriteria;
import com.expedia.bookings.data.packages.MultiItemSearchContext;
import com.expedia.bookings.data.packages.MultiItemSessionData;
import com.expedia.bookings.data.packages.MultiItemSessionInfo;
import com.expedia.bookings.data.packages.PackageSearchParams;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.details.FlightsDetailsFragmentDataHandler;
import com.expedia.flights.search.FlightsSearchHandler;
import com.expedia.flights.search.NearbyAirportSuggestionAction;
import com.expedia.flights.search.params.FlightSearchTriggerSource;
import com.expedia.flights.shared.PkgLoadingScreen;
import com.expedia.packages.details.PackagesDetailsDataHandler;
import com.expedia.packages.network.primers.PackagesPrimersRepository;
import com.expedia.packages.network.selectProducts.PackagesSelectProductsRepository;
import com.expedia.packages.search.PackagesSearchHandler;
import com.expedia.packages.shared.data.SelectedProducts;
import com.expedia.packages.shared.data.ShoppingPathPrimers;
import com.expedia.packages.statemanagers.PackagesErrorDetails;
import com.expedia.search.utils.PackagesSearchUtilsKt;
import com.expedia.util.Optional;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import md0.InsuranceCriteriaInput;
import md0.ak2;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsBoundNavigationAction;
import vt3.C78332b;
import ws3.AbstractC80849q;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88525o;

/* compiled from: PackagesSharedViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0017\u0018\u00002\u00020\u0001BI\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0018\u001a\u00020\u00172\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u0011\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b%\u0010&J'\u0010-\u001a\u00020\u00172\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J\u0019\u0010/\u001a\u0004\u0018\u00010'2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b/\u00100J\u0019\u00101\u001a\u0004\u0018\u00010'2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b1\u00100J\u000f\u00102\u001a\u00020\u0017H\u0014¢\u0006\u0004\b2\u0010\u001bJ=\u00108\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u00140\u001c2\b\u00104\u001a\u0004\u0018\u0001032\u0006\u00105\u001a\u0002032\u0006\u00106\u001a\u0002032\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\b8\u00109J\u001f\u0010:\u001a\u00020\u00172\u0006\u00105\u001a\u0002032\u0006\u00106\u001a\u000203H\u0016¢\u0006\u0004\b:\u0010;J#\u0010>\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u000203\u0012\u0006\u0012\u0004\u0018\u0001030=0<H\u0016¢\u0006\u0004\b>\u0010?J\u001b\u0010@\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u001cH\u0016¢\u0006\u0004\b@\u0010 J\u000f\u0010B\u001a\u00020AH\u0016¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u0017H\u0016¢\u0006\u0004\bD\u0010\u001bJ\u001f\u0010I\u001a\u00020\u00172\u0006\u0010F\u001a\u00020E2\u0006\u0010H\u001a\u00020GH\u0016¢\u0006\u0004\bI\u0010JJ\u0017\u0010M\u001a\u00020\u00172\u0006\u0010L\u001a\u00020KH\u0016¢\u0006\u0004\bM\u0010NJ\u0011\u0010P\u001a\u0004\u0018\u00010OH\u0016¢\u0006\u0004\bP\u0010QR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010R\u001a\u0004\bS\u0010TR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010U\u001a\u0004\bV\u0010WR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010X\u001a\u0004\bY\u0010ZR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010[\u001a\u0004\b\\\u0010]R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010^R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010_R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010`R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010aR(\u0010b\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u000203\u0012\u0006\u0012\u0004\u0018\u0001030=0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR.\u0010e\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0015 d*\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00140\u00140<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010cR\"\u0010f\u001a\u00020+8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR$\u0010l\u001a\u0004\u0018\u0001038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR$\u0010s\u001a\u0004\u0018\u00010r8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bs\u0010t\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR$\u0010y\u001a\u0004\u0018\u00010'8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\by\u0010z\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~R&\u0010\u007f\u001a\u0004\u0018\u00010'8\u0016@\u0016X\u0096\u000e¢\u0006\u0014\n\u0004\b\u007f\u0010z\u001a\u0005\b\u0080\u0001\u0010|\"\u0005\b\u0081\u0001\u0010~R*\u0010\u0083\u0001\u001a\u00030\u0082\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001R&\u0010\u0089\u0001\u001a\u00020+8\u0016@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0089\u0001\u0010g\u001a\u0005\b\u008a\u0001\u0010i\"\u0005\b\u008b\u0001\u0010kR*\u0010\u008d\u0001\u001a\u00030\u008c\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0006\b\u0091\u0001\u0010\u0092\u0001R\u001b\u0010\u0093\u0001\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u001d\u0010\u0095\u0001\u001a\u00020+8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u0095\u0001\u0010g\u001a\u0005\b\u0095\u0001\u0010iR\u001f\u0010\u0098\u0001\u001a\u00020+8VX\u0096\u0084\u0002¢\u0006\u000f\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0005\b\u0098\u0001\u0010iR\u001f\u0010\u009a\u0001\u001a\u00020+8VX\u0096\u0084\u0002¢\u0006\u000f\n\u0006\b\u0099\u0001\u0010\u0097\u0001\u001a\u0005\b\u009a\u0001\u0010iR\u001f\u0010\u009c\u0001\u001a\u00020+8VX\u0096\u0084\u0002¢\u0006\u000f\n\u0006\b\u009b\u0001\u0010\u0097\u0001\u001a\u0005\b\u009c\u0001\u0010iR\u001f\u0010\u009e\u0001\u001a\u00020+8VX\u0096\u0084\u0002¢\u0006\u000f\n\u0006\b\u009d\u0001\u0010\u0097\u0001\u001a\u0005\b\u009e\u0001\u0010i¨\u0006\u009f\u0001"}, m122960d2 = {"Lcom/expedia/packages/shared/PackagesSharedViewModelImpl;", "Lcom/expedia/packages/shared/PackagesSharedViewModel;", "Lcom/expedia/flights/details/FlightsDetailsFragmentDataHandler;", "flightsDetailsFragmentDataHandler", "Lcom/expedia/packages/details/PackagesDetailsDataHandler;", "flightsRateDetailsFragmentDataHandler", "Lcom/expedia/packages/statemanagers/PackagesErrorDetails;", "packageErrorDetails", "Lcom/expedia/packages/search/PackagesSearchHandler;", "searchHandler", "Lcom/expedia/packages/shared/PackagesSharedSessionInfoHandler;", "pkgSharedSessionInfoHandler", "Lcom/expedia/packages/network/selectProducts/PackagesSelectProductsRepository;", "packagesSelectProductsRepository", "Lcom/expedia/packages/network/primers/PackagesPrimersRepository;", "packagesPrimersRepository", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lcom/expedia/flights/details/FlightsDetailsFragmentDataHandler;Lcom/expedia/packages/details/PackagesDetailsDataHandler;Lcom/expedia/packages/statemanagers/PackagesErrorDetails;Lcom/expedia/packages/search/PackagesSearchHandler;Lcom/expedia/packages/shared/PackagesSharedSessionInfoHandler;Lcom/expedia/packages/network/selectProducts/PackagesSelectProductsRepository;Lcom/expedia/packages/network/primers/PackagesPrimersRepository;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers;", "shoppingPath", "", "updatePrimersResponse", "(Lcom/expedia/bookings/platformfeatures/result/EGResult;)V", "resetNearbyAirportSuggestionState", "()V", "Lws3/q;", "Lcom/expedia/util/Optional;", "Lcom/expedia/bookings/data/packages/MultiItemSessionData;", "getInitiateSessionResultSubscription", "()Lws3/q;", "Lcom/expedia/bookings/data/packages/PackageSearchParams;", "getPackageSearchParams", "()Lcom/expedia/bookings/data/packages/PackageSearchParams;", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", "getSearchParams", "()Lcom/expedia/bookings/data/flights/FlightSearchParams;", "Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "session", "Lcom/expedia/packages/shared/PkgScreen;", "pkgScreen", "", "setNextScreen", "setSession", "(Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;Lcom/expedia/packages/shared/PkgScreen;Z)V", "getSession", "(Lcom/expedia/packages/shared/PkgScreen;)Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "getOrSetSessionFromMisID", "onCleared", "", "dealMarker", "sessionId", "priceToken", "Lcom/expedia/packages/shared/data/SelectedProducts;", "selectProducts", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/packages/shared/data/SelectedProducts;)Lws3/q;", "primers", "(Ljava/lang/String;Ljava/lang/String;)V", "Lvt3/b;", "Lkotlin/Pair;", "getSessionIDAndPriceTokenSubscription", "()Lvt3/b;", "getPrimersResponseSubject", "Lmd0/ak2;", "getPackageType", "()Lmd0/ak2;", "initFlightSearch", "Lwr/h4;", "flightsAction", "", "currentLegNumber", "triggerGreedySearchForNextLeg", "(Lwr/h4;I)V", "Lcom/expedia/bookings/data/packages/MultiItemSearchContext;", "searchContext", "setSearchContext", "(Lcom/expedia/bookings/data/packages/MultiItemSearchContext;)V", "Lcom/expedia/bookings/data/packages/CarSearchCriteria;", "getCarSearchContext", "()Lcom/expedia/bookings/data/packages/CarSearchCriteria;", "Lcom/expedia/flights/details/FlightsDetailsFragmentDataHandler;", "getFlightsDetailsFragmentDataHandler", "()Lcom/expedia/flights/details/FlightsDetailsFragmentDataHandler;", "Lcom/expedia/packages/details/PackagesDetailsDataHandler;", "getFlightsRateDetailsFragmentDataHandler", "()Lcom/expedia/packages/details/PackagesDetailsDataHandler;", "Lcom/expedia/packages/statemanagers/PackagesErrorDetails;", "getPackageErrorDetails", "()Lcom/expedia/packages/statemanagers/PackagesErrorDetails;", "Lcom/expedia/packages/search/PackagesSearchHandler;", "getSearchHandler", "()Lcom/expedia/packages/search/PackagesSearchHandler;", "Lcom/expedia/packages/shared/PackagesSharedSessionInfoHandler;", "Lcom/expedia/packages/network/selectProducts/PackagesSelectProductsRepository;", "Lcom/expedia/packages/network/primers/PackagesPrimersRepository;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "sessionIDAndPriceTokenSubject", "Lvt3/b;", "kotlin.jvm.PlatformType", "primersResponseSubject", "alreadyShownChangeFlightPopUp", "Z", "getAlreadyShownChangeFlightPopUp", "()Z", "setAlreadyShownChangeFlightPopUp", "(Z)V", "tripId", "Ljava/lang/String;", "getTripId", "()Ljava/lang/String;", "setTripId", "(Ljava/lang/String;)V", "Lcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions$PackagesStepIndicatorItemAction;", "changeFlightAction", "Lcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions$PackagesStepIndicatorItemAction;", "getChangeFlightAction", "()Lcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions$PackagesStepIndicatorItemAction;", "setChangeFlightAction", "(Lcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions$PackagesStepIndicatorItemAction;)V", "changeHotelSessionInfo", "Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "getChangeHotelSessionInfo", "()Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "setChangeHotelSessionInfo", "(Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;)V", "primersCallSessionInfo", "getPrimersCallSessionInfo", "setPrimersCallSessionInfo", "Lcom/expedia/flights/shared/PkgLoadingScreen;", "packageLoadingScreenTracker", "Lcom/expedia/flights/shared/PkgLoadingScreen;", "getPackageLoadingScreenTracker", "()Lcom/expedia/flights/shared/PkgLoadingScreen;", "setPackageLoadingScreenTracker", "(Lcom/expedia/flights/shared/PkgLoadingScreen;)V", "navigateFromFlightsToHotels", "getNavigateFromFlightsToHotels", "setNavigateFromFlightsToHotels", "Lcom/expedia/packages/shared/PackageMultiItemSessionInitializer;", "multiItemSessionInitializer", "Lcom/expedia/packages/shared/PackageMultiItemSessionInitializer;", "getMultiItemSessionInitializer", "()Lcom/expedia/packages/shared/PackageMultiItemSessionInitializer;", "setMultiItemSessionInitializer", "(Lcom/expedia/packages/shared/PackageMultiItemSessionInitializer;)V", "multiItemSearchContext", "Lcom/expedia/bookings/data/packages/MultiItemSearchContext;", "isPackageUDPBackButtonEnabled", "isAppShellMotionEnabled$delegate", "Lkotlin/Lazy;", "isAppShellMotionEnabled", "isPackagesNativeDeepLinkEnabled$delegate", "isPackagesNativeDeepLinkEnabled", "isPackagesFlightDetailsLinkTnlEnabled$delegate", "isPackagesFlightDetailsLinkTnlEnabled", "isSharedUIUdpEnabled$delegate", "isSharedUIUdpEnabled", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public class PackagesSharedViewModelImpl extends PackagesSharedViewModel {
    public static final int $stable = 8;
    private boolean alreadyShownChangeFlightPopUp;
    private ResultsTemplateActions.PackagesStepIndicatorItemAction changeFlightAction;
    private MultiItemSessionInfo changeHotelSessionInfo;

    @NotNull
    private final FlightsDetailsFragmentDataHandler flightsDetailsFragmentDataHandler;

    @NotNull
    private final PackagesDetailsDataHandler flightsRateDetailsFragmentDataHandler;

    /* renamed from: isAppShellMotionEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isAppShellMotionEnabled;
    private final boolean isPackageUDPBackButtonEnabled;

    /* renamed from: isPackagesFlightDetailsLinkTnlEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isPackagesFlightDetailsLinkTnlEnabled;

    /* renamed from: isPackagesNativeDeepLinkEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isPackagesNativeDeepLinkEnabled;

    /* renamed from: isSharedUIUdpEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isSharedUIUdpEnabled;
    private MultiItemSearchContext multiItemSearchContext;

    @NotNull
    private PackageMultiItemSessionInitializer multiItemSessionInitializer;
    private boolean navigateFromFlightsToHotels;

    @NotNull
    private final PackagesErrorDetails packageErrorDetails;

    @NotNull
    private PkgLoadingScreen packageLoadingScreenTracker;

    @NotNull
    private final PackagesPrimersRepository packagesPrimersRepository;

    @NotNull
    private final PackagesSelectProductsRepository packagesSelectProductsRepository;

    @NotNull
    private final PackagesSharedSessionInfoHandler pkgSharedSessionInfoHandler;
    private MultiItemSessionInfo primersCallSessionInfo;

    @NotNull
    private final C78332b<EGResult<ShoppingPathPrimers>> primersResponseSubject;

    @NotNull
    private final PackagesSearchHandler searchHandler;

    @NotNull
    private final C78332b<Pair<String, String>> sessionIDAndPriceTokenSubject;

    @NotNull
    private final TnLEvaluator tnLEvaluator;
    private String tripId;

    public PackagesSharedViewModelImpl(@NotNull FlightsDetailsFragmentDataHandler flightsDetailsFragmentDataHandler, @NotNull PackagesDetailsDataHandler flightsRateDetailsFragmentDataHandler, @NotNull PackagesErrorDetails packageErrorDetails, @NotNull PackagesSearchHandler searchHandler, @NotNull PackagesSharedSessionInfoHandler pkgSharedSessionInfoHandler, @NotNull PackagesSelectProductsRepository packagesSelectProductsRepository, @NotNull PackagesPrimersRepository packagesPrimersRepository, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(flightsDetailsFragmentDataHandler, "flightsDetailsFragmentDataHandler");
        Intrinsics.checkNotNullParameter(flightsRateDetailsFragmentDataHandler, "flightsRateDetailsFragmentDataHandler");
        Intrinsics.checkNotNullParameter(packageErrorDetails, "packageErrorDetails");
        Intrinsics.checkNotNullParameter(searchHandler, "searchHandler");
        Intrinsics.checkNotNullParameter(pkgSharedSessionInfoHandler, "pkgSharedSessionInfoHandler");
        Intrinsics.checkNotNullParameter(packagesSelectProductsRepository, "packagesSelectProductsRepository");
        Intrinsics.checkNotNullParameter(packagesPrimersRepository, "packagesPrimersRepository");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.flightsDetailsFragmentDataHandler = flightsDetailsFragmentDataHandler;
        this.flightsRateDetailsFragmentDataHandler = flightsRateDetailsFragmentDataHandler;
        this.packageErrorDetails = packageErrorDetails;
        this.searchHandler = searchHandler;
        this.pkgSharedSessionInfoHandler = pkgSharedSessionInfoHandler;
        this.packagesSelectProductsRepository = packagesSelectProductsRepository;
        this.packagesPrimersRepository = packagesPrimersRepository;
        this.tnLEvaluator = tnLEvaluator;
        C78332b<Pair<String, String>> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.sessionIDAndPriceTokenSubject = c78332bM246056c;
        C78332b<EGResult<ShoppingPathPrimers>> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.primersResponseSubject = c78332bM246056c2;
        this.packageLoadingScreenTracker = PkgLoadingScreen.SEARCH;
        this.multiItemSessionInitializer = new PackageMultiItemSessionInitializer(searchHandler);
        this.isPackageUDPBackButtonEnabled = searchHandler.isUdpBackButtonEnabled();
        this.isAppShellMotionEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.packages.shared.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(PackagesSharedViewModelImpl.isAppShellMotionEnabled_delegate$lambda$0(this.f53887d));
            }
        });
        this.isPackagesNativeDeepLinkEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.packages.shared.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(PackagesSharedViewModelImpl.isPackagesNativeDeepLinkEnabled_delegate$lambda$1(this.f53888d));
            }
        });
        this.isPackagesFlightDetailsLinkTnlEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.packages.shared.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(PackagesSharedViewModelImpl.isPackagesFlightDetailsLinkTnlEnabled_delegate$lambda$2(this.f53889d));
            }
        });
        this.isSharedUIUdpEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.packages.shared.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(PackagesSharedViewModelImpl.isSharedUIUdpEnabled_delegate$lambda$3(this.f53890d));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isAppShellMotionEnabled_delegate$lambda$0(PackagesSharedViewModelImpl packagesSharedViewModelImpl) {
        return packagesSharedViewModelImpl.tnLEvaluator.isVariantOne(TnLMVTValue.PACKAGES_NATIVE_UDP_APP_SHELL_MOTION, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isPackagesFlightDetailsLinkTnlEnabled_delegate$lambda$2(PackagesSharedViewModelImpl packagesSharedViewModelImpl) {
        return TnLEvaluator.DefaultImpls.isVariant$default(packagesSharedViewModelImpl.tnLEvaluator, TnLMVTValue.PACKAGES_NEW_FLIGHTS_DETAILS_CARD_TEST, false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isPackagesNativeDeepLinkEnabled_delegate$lambda$1(PackagesSharedViewModelImpl packagesSharedViewModelImpl) {
        return TnLEvaluator.DefaultImpls.isVariantOne$default(packagesSharedViewModelImpl.tnLEvaluator, TnLMVTValue.PACKAGES_NATIVE_DEEPLINKING_FOR_FSR, false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isSharedUIUdpEnabled_delegate$lambda$3(PackagesSharedViewModelImpl packagesSharedViewModelImpl) {
        return TnLEvaluator.DefaultImpls.isVariantOne$default(packagesSharedViewModelImpl.tnLEvaluator, TnLMVTValue.PACKAGES_UDP_SHARED_UI_MIGRATION, false, 2, null);
    }

    private final void resetNearbyAirportSuggestionState() {
        FlightsSearchHandler.handleNearbyAirportSuggestionsAction$default(this.searchHandler, NearbyAirportSuggestionAction.RESET_PARAMS_TO_DEFAULT, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updatePrimersResponse(EGResult<ShoppingPathPrimers> shoppingPath) {
        this.primersResponseSubject.onNext(shoppingPath);
    }

    @Override // com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel
    public boolean getAlreadyShownChangeFlightPopUp() {
        return this.alreadyShownChangeFlightPopUp;
    }

    @Override // com.expedia.packages.shared.PackagesSharedViewModel
    public CarSearchCriteria getCarSearchContext() {
        MultiItemSearchContext multiItemSearchContext = this.multiItemSearchContext;
        if (multiItemSearchContext != null) {
            return multiItemSearchContext.getCarSearchCriteria();
        }
        return null;
    }

    @Override // com.expedia.packages.shared.PackagesSharedViewModel
    public ResultsTemplateActions.PackagesStepIndicatorItemAction getChangeFlightAction() {
        return this.changeFlightAction;
    }

    @Override // com.expedia.packages.shared.PackagesSharedViewModel
    public MultiItemSessionInfo getChangeHotelSessionInfo() {
        return this.changeHotelSessionInfo;
    }

    @Override // com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel
    @NotNull
    public FlightsDetailsFragmentDataHandler getFlightsDetailsFragmentDataHandler() {
        return this.flightsDetailsFragmentDataHandler;
    }

    @Override // com.expedia.packages.shared.PackagesSharedViewModel
    @NotNull
    public AbstractC80849q<Optional<MultiItemSessionData>> getInitiateSessionResultSubscription() {
        return this.searchHandler.getSessionIdResponseSubject();
    }

    @Override // com.expedia.packages.shared.PackagesSharedViewModel
    @NotNull
    public PackageMultiItemSessionInitializer getMultiItemSessionInitializer() {
        return this.multiItemSessionInitializer;
    }

    @Override // com.expedia.packages.shared.PackagesSharedViewModel
    public boolean getNavigateFromFlightsToHotels() {
        return this.navigateFromFlightsToHotels;
    }

    @Override // com.expedia.packages.shared.PackagesSharedViewModel
    public MultiItemSessionInfo getOrSetSessionFromMisID(@NotNull PkgScreen pkgScreen) {
        Intrinsics.checkNotNullParameter(pkgScreen, "pkgScreen");
        MultiItemSessionInfo sessionInfo = this.pkgSharedSessionInfoHandler.getSessionInfo(pkgScreen);
        if (sessionInfo != null) {
            return sessionInfo;
        }
        PackageSearchParams packageSearchParams = getPackageSearchParams();
        String misID = packageSearchParams.getMisID();
        if (misID != null) {
            setSession(new MultiItemSessionInfo(misID, packageSearchParams.getPackageType().toString()), PkgScreen.HIS, true);
        }
        return this.pkgSharedSessionInfoHandler.getSessionInfo(pkgScreen);
    }

    @Override // com.expedia.packages.shared.PackagesSharedViewModel
    @NotNull
    public PackagesErrorDetails getPackageErrorDetails() {
        return this.packageErrorDetails;
    }

    @Override // com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel
    @NotNull
    public PkgLoadingScreen getPackageLoadingScreenTracker() {
        return this.packageLoadingScreenTracker;
    }

    @Override // com.expedia.packages.shared.PackagesSharedViewModel
    @NotNull
    public PackageSearchParams getPackageSearchParams() {
        return this.searchHandler.getPackageSearchParams();
    }

    @Override // com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel
    @NotNull
    public ak2 getPackageType() {
        return PackagesSearchUtilsKt.toGraphQlPackageType(getPackageSearchParams().getPackageType());
    }

    @Override // com.expedia.packages.shared.PackagesSharedViewModel
    public MultiItemSessionInfo getPrimersCallSessionInfo() {
        return this.primersCallSessionInfo;
    }

    @Override // com.expedia.packages.shared.PackagesSharedViewModel
    @NotNull
    public AbstractC80849q<EGResult<ShoppingPathPrimers>> getPrimersResponseSubject() {
        return this.primersResponseSubject;
    }

    @Override // com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel
    public /* bridge */ /* synthetic */ FlightsSearchHandler getSearchHandler() {
        return this.searchHandler;
    }

    @Override // com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel
    public FlightSearchParams getSearchParams() {
        return this.searchHandler.getPackageSearchParams().convertToFlightSearchParams();
    }

    @Override // com.expedia.packages.shared.PackagesSharedViewModel
    public MultiItemSessionInfo getSession(@NotNull PkgScreen pkgScreen) {
        Intrinsics.checkNotNullParameter(pkgScreen, "pkgScreen");
        return this.pkgSharedSessionInfoHandler.getSessionInfo(pkgScreen);
    }

    @Override // com.expedia.packages.shared.PackagesSharedViewModel
    @NotNull
    public C78332b<Pair<String, String>> getSessionIDAndPriceTokenSubscription() {
        return this.sessionIDAndPriceTokenSubject;
    }

    @Override // com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel
    public String getTripId() {
        return this.tripId;
    }

    @Override // com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel
    public void initFlightSearch() throws Throwable {
        ResultsTemplateActions.PackagesStepIndicatorItemAction changeFlightAction = getChangeFlightAction();
        if (changeFlightAction != null) {
            String sessionId = changeFlightAction.getSessionId();
            if (sessionId != null) {
                setSession(new MultiItemSessionInfo(sessionId, getPackageType().name()), changeFlightAction.getLegNumber() == 0 ? PkgScreen.FSR1 : PkgScreen.FSR2, true);
            }
            resetNearbyAirportSuggestionState();
            FlightsSearchHandler.doFlightSearch$default(this.searchHandler, changeFlightAction.getLegNumber(), changeFlightAction.getStepIndicatorJCID(), changeFlightAction.getStepIndicatorJCID(), (List) null, FlightSearchTriggerSource.INITIAL_SEARCH, changeFlightAction.getPriceToken(), (InsuranceCriteriaInput) null, (String) null, 192, (Object) null);
            this.searchHandler.makeStepIndicatorCall(changeFlightAction.getLegNumber());
            this.searchHandler.setStepIndicatorJCID(changeFlightAction.getLegNumber(), changeFlightAction.getStepIndicatorJCID());
            setChangeFlightAction(null);
        }
    }

    @Override // com.expedia.packages.shared.PackagesSharedViewModel
    public boolean isAppShellMotionEnabled() {
        return ((Boolean) this.isAppShellMotionEnabled.getValue()).booleanValue();
    }

    @Override // com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel
    /* renamed from: isPackageUDPBackButtonEnabled, reason: from getter */
    public boolean getIsPackageUDPBackButtonEnabled() {
        return this.isPackageUDPBackButtonEnabled;
    }

    @Override // com.expedia.packages.shared.PackagesSharedViewModel
    public boolean isPackagesFlightDetailsLinkTnlEnabled() {
        return ((Boolean) this.isPackagesFlightDetailsLinkTnlEnabled.getValue()).booleanValue();
    }

    @Override // com.expedia.packages.shared.PackagesSharedViewModel
    public boolean isPackagesNativeDeepLinkEnabled() {
        return ((Boolean) this.isPackagesNativeDeepLinkEnabled.getValue()).booleanValue();
    }

    @Override // com.expedia.packages.shared.PackagesSharedViewModel
    public boolean isSharedUIUdpEnabled() {
        return ((Boolean) this.isSharedUIUdpEnabled.getValue()).booleanValue();
    }

    @Override // androidx.view.AbstractC4086d1
    public void onCleared() {
        super.onCleared();
        this.searchHandler.dispose();
        getMultiItemSessionInitializer().getCompositeDisposable().m264282e();
    }

    @Override // com.expedia.packages.shared.PackagesSharedViewModel
    public void primers(@NotNull String sessionId, @NotNull String priceToken) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(priceToken, "priceToken");
        this.primersResponseSubject.onNext(new EGResult.Loading(null));
        this.packagesPrimersRepository.primers(sessionId, priceToken).subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.shared.PackagesSharedViewModelImpl.primers.1
            @Override // zs3.InterfaceC88517g
            public final void accept(EGResult<ShoppingPathPrimers> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                PackagesSharedViewModelImpl.this.updatePrimersResponse(it);
            }
        });
    }

    @Override // com.expedia.packages.shared.PackagesSharedViewModel
    @NotNull
    public AbstractC80849q<EGResult<MultiItemSessionData>> selectProducts(String dealMarker, @NotNull String sessionId, @NotNull final String priceToken, @NotNull SelectedProducts selectProducts) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(priceToken, "priceToken");
        Intrinsics.checkNotNullParameter(selectProducts, "selectProducts");
        AbstractC80849q map = this.packagesSelectProductsRepository.selectProducts(dealMarker, sessionId, priceToken, selectProducts).map(new InterfaceC88525o() { // from class: com.expedia.packages.shared.PackagesSharedViewModelImpl.selectProducts.1
            @Override // zs3.InterfaceC88525o
            public final EGResult<MultiItemSessionData> apply(EGResult<MultiItemSessionData> it) {
                MultiItemSessionData data;
                MultiItemSessionInfo sessionInfo;
                Intrinsics.checkNotNullParameter(it, "it");
                if (it.getData() != null) {
                    MultiItemSessionData data2 = it.getData();
                    if ((data2 != null ? data2.getSessionInfo() : null) != null) {
                        MultiItemSessionData data3 = it.getData();
                        if ((data3 != null ? data3.getErrorData() : null) == null && (data = it.getData()) != null && (sessionInfo = data.getSessionInfo()) != null) {
                            PackagesSharedViewModelImpl packagesSharedViewModelImpl = PackagesSharedViewModelImpl.this;
                            packagesSharedViewModelImpl.primers(sessionInfo.getSessionId(), priceToken);
                            packagesSharedViewModelImpl.setPrimersCallSessionInfo(sessionInfo);
                        }
                    }
                }
                return it;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel
    public void setAlreadyShownChangeFlightPopUp(boolean z14) {
        this.alreadyShownChangeFlightPopUp = z14;
    }

    @Override // com.expedia.packages.shared.PackagesSharedViewModel
    public void setChangeFlightAction(ResultsTemplateActions.PackagesStepIndicatorItemAction packagesStepIndicatorItemAction) {
        this.changeFlightAction = packagesStepIndicatorItemAction;
    }

    @Override // com.expedia.packages.shared.PackagesSharedViewModel
    public void setChangeHotelSessionInfo(MultiItemSessionInfo multiItemSessionInfo) {
        this.changeHotelSessionInfo = multiItemSessionInfo;
    }

    @Override // com.expedia.packages.shared.PackagesSharedViewModel
    public void setMultiItemSessionInitializer(@NotNull PackageMultiItemSessionInitializer packageMultiItemSessionInitializer) {
        Intrinsics.checkNotNullParameter(packageMultiItemSessionInitializer, "<set-?>");
        this.multiItemSessionInitializer = packageMultiItemSessionInitializer;
    }

    @Override // com.expedia.packages.shared.PackagesSharedViewModel
    public void setNavigateFromFlightsToHotels(boolean z14) {
        this.navigateFromFlightsToHotels = z14;
    }

    @Override // com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel
    public void setPackageLoadingScreenTracker(@NotNull PkgLoadingScreen pkgLoadingScreen) {
        Intrinsics.checkNotNullParameter(pkgLoadingScreen, "<set-?>");
        this.packageLoadingScreenTracker = pkgLoadingScreen;
    }

    @Override // com.expedia.packages.shared.PackagesSharedViewModel
    public void setPrimersCallSessionInfo(MultiItemSessionInfo multiItemSessionInfo) {
        this.primersCallSessionInfo = multiItemSessionInfo;
    }

    @Override // com.expedia.packages.shared.PackagesSharedViewModel
    public void setSearchContext(@NotNull MultiItemSearchContext searchContext) {
        Intrinsics.checkNotNullParameter(searchContext, "searchContext");
        this.multiItemSearchContext = searchContext;
    }

    @Override // com.expedia.packages.shared.PackagesSharedViewModel
    public void setSession(@NotNull MultiItemSessionInfo session, @NotNull PkgScreen pkgScreen, boolean setNextScreen) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(pkgScreen, "pkgScreen");
        if (setNextScreen) {
            this.pkgSharedSessionInfoHandler.setSessionInfoForCurrentAndNextScreen(session, pkgScreen, getIsPackageUDPBackButtonEnabled());
        } else {
            this.pkgSharedSessionInfoHandler.setSessionInfo(session, pkgScreen, getIsPackageUDPBackButtonEnabled());
        }
    }

    @Override // com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel
    public void setTripId(String str) {
        this.tripId = str;
    }

    @Override // com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel
    public void triggerGreedySearchForNextLeg(@NotNull FlightsBoundNavigationAction flightsAction, int currentLegNumber) throws Throwable {
        Intrinsics.checkNotNullParameter(flightsAction, "flightsAction");
        FlightsSearchHandler.doFlightSearch$default(this.searchHandler, currentLegNumber + 1, flightsAction.getFlightsBoundNavigationJcid(), flightsAction.getStepIndicatorJcid(), (List) null, FlightSearchTriggerSource.INITIAL_SEARCH, flightsAction.getMipt(), (InsuranceCriteriaInput) null, this.searchHandler.getObid(), 64, (Object) null);
    }

    @Override // com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel
    @NotNull
    public PackagesDetailsDataHandler getFlightsRateDetailsFragmentDataHandler() {
        return this.flightsRateDetailsFragmentDataHandler;
    }

    @Override // com.expedia.packages.shared.PackagesSharedViewModel, com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel
    @NotNull
    public final PackagesSearchHandler getSearchHandler() {
        return this.searchHandler;
    }
}
