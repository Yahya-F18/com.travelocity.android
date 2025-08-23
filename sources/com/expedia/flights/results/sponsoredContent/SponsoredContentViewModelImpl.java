package com.expedia.flights.results.sponsoredContent;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.android.foundation.remotelogger.model.KeyValue;
import com.expedia.android.foundation.remotelogger.model.KeyValuePropertiesKt;
import com.expedia.android.foundation.remotelogger.model.Log;
import com.expedia.bookings.androidcommon.sponsoredcontent.MeSoRumUtilsKt;
import com.expedia.bookings.androidcommon.sponsoredcontent.MesoEventCollectorDataSource;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.tnl.EvaluationDataExtensionsKt;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.cars.utils.CarConstants;
import com.expedia.cars.utils.CarsBrandResultListing;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.flights.data.FlightsBRLResultState;
import com.expedia.flights.results.sponsoredContent.domain.FlightsBRLResultsUseCase;
import com.expedia.flights.results.sponsoredContent.tracking.InterstitialAdTracking;
import com.expedia.flights.results.tracking.FlightsResultsTracking;
import com.expedia.flights.results.tracking.FlightsResultsTrackingProvider;
import com.expedia.flights.search.params.FlightSCIndexMapper;
import com.expedia.flights.search.params.FlightSearchQueryParams;
import com.expedia.flights.search.params.FlightsSponsoredContentType;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.tracking.PageNameProvider;
import com.expedia.performance.tracker.model.ScreenId;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import js2.C37955c;
import ke.ClientSideAnalytics;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.SponsoredContentContextInput;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsSponsoredContentAd;
import tj0.ComponentFailed;
import tj0.ComponentReadyForInteraction;
import tj0.ComponentStart;
import tj0.InterfaceC72640c0;
import uz2.AbstractC76863d;
import w12.EnumC78671a;
import x20.BrandResultsListingFlightsAdQuery;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import z20.BrandResultsListingFlightsAdFragment;
import z20.SponsoredContentPlacement;

/* compiled from: SponsoredContentViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u000e\n\u0002\u0010\u0004\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0017\u0018\u0000 \u0092\u00012\u00020\u00012\u00020\u0002:\u0002\u0092\u0001BY\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001d\u001a\u00020\u001c2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010%\u001a\u0004\u0018\u00010\u001a2\u0006\u0010 \u001a\u00020\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u0019\u0010)\u001a\u00020\u001c2\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\u001c2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J!\u00103\u001a\u0004\u0018\u0001022\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020+H\u0016¢\u0006\u0004\b3\u00104J\u0019\u00106\u001a\u00020\u001c2\b\u00105\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b6\u00107J\u001d\u00109\u001a\u00020\u001c2\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0016¢\u0006\u0004\b9\u0010\u001eJ\u001b\u0010;\u001a\u00020\u001c2\n\u0010 \u001a\u00060\u001fj\u0002`:H\u0016¢\u0006\u0004\b;\u0010<J!\u0010@\u001a\u00020\u001c2\b\u0010>\u001a\u0004\u0018\u00010=2\u0006\u0010?\u001a\u00020\u001fH\u0016¢\u0006\u0004\b@\u0010AJ\r\u0010B\u001a\u00020\u001c¢\u0006\u0004\bB\u0010CJ\u0015\u0010F\u001a\u00020\u001c2\u0006\u0010E\u001a\u00020D¢\u0006\u0004\bF\u0010GJ7\u0010M\u001a\u00020\u001c2\b\u0010>\u001a\u0004\u0018\u00010H2\u0006\u0010J\u001a\u00020I2\n\b\u0002\u0010K\u001a\u0004\u0018\u00010+2\n\b\u0002\u0010L\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\bM\u0010NJ\u0017\u0010Q\u001a\u00020\u001c2\u0006\u0010P\u001a\u00020OH\u0016¢\u0006\u0004\bQ\u0010RJ\u0017\u0010T\u001a\u00020\u001c2\u0006\u0010S\u001a\u00020\u001fH\u0016¢\u0006\u0004\bT\u0010<J\u000f\u0010U\u001a\u00020\u001cH\u0016¢\u0006\u0004\bU\u0010CJ\u001d\u0010X\u001a\u00020\u001c2\f\u0010W\u001a\b\u0012\u0004\u0012\u00020O0VH\u0016¢\u0006\u0004\bX\u0010YJ\u000f\u0010Z\u001a\u00020\u001cH\u0016¢\u0006\u0004\bZ\u0010CR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010[R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\\R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010]R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010^R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010_R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010`R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010aR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010bR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010cR\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010dR\u0016\u0010f\u001a\u00020e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bf\u0010gR\u001f\u0010 \u001a\u00060\u001fj\u0002`:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bh\u0010i\u001a\u0004\bj\u0010kR\u0018\u0010(\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010lR!\u0010q\u001a\u00020\u001a8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\bm\u0010i\u0012\u0004\bp\u0010C\u001a\u0004\bn\u0010oR\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010rR\u001b\u0010w\u001a\u00020s8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bt\u0010i\u001a\u0004\bu\u0010vR \u0010y\u001a\b\u0012\u0004\u0012\u00020O0x8\u0016X\u0096\u0004¢\u0006\f\n\u0004\by\u0010z\u001a\u0004\b{\u0010|R\u001b\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020~0}8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R0\u0010\u0082\u0001\u001a\t\u0012\u0004\u0012\u00020~0\u0081\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u0006\b\u0086\u0001\u0010\u0087\u0001R*\u0010\u0088\u0001\u001a\u0004\u0018\u00010D8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0005\b\u008c\u0001\u0010GR\u001c\u0010\u008d\u0001\u001a\b\u0012\u0004\u0012\u00020\u001a0x8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u008d\u0001\u0010zR,\u0010\u008e\u0001\u001a\b\u0012\u0004\u0012\u00020\u001f0}8\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\b\u008e\u0001\u0010\u0080\u0001\u0012\u0005\b\u0091\u0001\u0010C\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001¨\u0006\u0093\u0001"}, m122960d2 = {"Lcom/expedia/flights/results/sponsoredContent/SponsoredContentViewModelImpl;", "Landroidx/lifecycle/d1;", "Lcom/expedia/flights/results/sponsoredContent/SponsoredContentViewModel;", "Lcom/expedia/flights/results/sponsoredContent/SponsoredContentContextMapper;", "sponsoredContentContextMapper", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "buildConfigProvider", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/MesoEventCollectorDataSource;", "mesoEventCollectorDataSource", "Lcom/expedia/flights/shared/tracking/PageNameProvider;", "pageNameProvider", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "remoteLogger", "Lcom/expedia/flights/results/sponsoredContent/tracking/InterstitialAdTracking;", "interstitialAdTracking", "Lcom/expedia/flights/results/sponsoredContent/domain/FlightsBRLResultsUseCase;", "flightsBRLResultsUseCase", "Lcom/expedia/flights/results/tracking/FlightsResultsTrackingProvider;", "resultsTrackingProvider", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Ltj0/c0;", "rumTrackable", "<init>", "(Lcom/expedia/flights/results/sponsoredContent/SponsoredContentContextMapper;Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;Lcom/expedia/bookings/androidcommon/sponsoredcontent/MesoEventCollectorDataSource;Lcom/expedia/flights/shared/tracking/PageNameProvider;Lcom/expedia/android/foundation/remotelogger/RemoteLogger;Lcom/expedia/flights/results/sponsoredContent/tracking/InterstitialAdTracking;Lcom/expedia/flights/results/sponsoredContent/domain/FlightsBRLResultsUseCase;Lcom/expedia/flights/results/tracking/FlightsResultsTrackingProvider;Lcom/expedia/bookings/tnl/TnLEvaluator;Ltj0/c0;)V", "", "", "impressionBeacons", "", "trackAdImpressionEvent", "(Ljava/util/List;)V", "", FlightsConstants.LEG_NUMBER, "Lcom/expedia/bookings/data/flights/FlightSearchParams$TripType;", "tripType", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", CarConstants.KEY_LINE_OF_BUSINESS, "getPageName", "(ILcom/expedia/bookings/data/flights/FlightSearchParams$TripType;Lcom/expedia/bookings/platformfeatures/LineOfBusiness;)Ljava/lang/String;", "Lcom/expedia/performance/tracker/model/ScreenId;", "screenId", "setScreenId", "(Lcom/expedia/performance/tracker/model/ScreenId;)V", "", "isFromPackage", "setIsFromPackage", "(Z)V", "Lcom/expedia/flights/search/params/FlightSearchQueryParams;", "flightSearchQueryParams", "isPackages", "Lmd0/sl3;", "getSponsoredContentContext", "(Lcom/expedia/flights/search/params/FlightSearchQueryParams;Z)Lmd0/sl3;", "beaconUrl", "fireRenderBeacon", "(Ljava/lang/String;)V", "beaconUrls", "fireFSLBeacons", "Lcom/expedia/flights/results/LegNumber;", "setLegNumber", "(I)V", "Lwr/md$a;", "data", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "fetchFlightsBRLData", "(Lwr/md$a;I)V", "trackInterstitialAdImpression", "()V", "Lke/l;", "analytics", "setClientSideAnalyticsData", "(Lke/l;)V", "Lx20/c$c;", "Lxv3/o0;", "coroutineScope", "isBRLLoading", ReqResponseLog.KEY_TRACE_ID, "updateFlightsBRLState", "(Lx20/c$c;Lxv3/o0;Ljava/lang/Boolean;Ljava/lang/String;)V", "Lcom/expedia/flights/search/params/FlightSCIndexMapper;", "result", "updateBRLPlacement", "(Lcom/expedia/flights/search/params/FlightSCIndexMapper;)V", "lastVisibleItemPosition", "updateLastVisibleIndex", "observeSponsoredContentEligibleForLazyFetch", "", "eligibleSponsoredContent", "lazyFetchSponsoredContent", "(Ljava/util/Set;)V", "resetLazyFetchData", "Lcom/expedia/flights/results/sponsoredContent/SponsoredContentContextMapper;", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/MesoEventCollectorDataSource;", "Lcom/expedia/flights/shared/tracking/PageNameProvider;", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "Lcom/expedia/flights/results/sponsoredContent/tracking/InterstitialAdTracking;", "Lcom/expedia/flights/results/sponsoredContent/domain/FlightsBRLResultsUseCase;", "Lcom/expedia/flights/results/tracking/FlightsResultsTrackingProvider;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Ltj0/c0;", "", "legNumberSetter", "Ljava/lang/Number;", "legNumber$delegate", "Lkotlin/Lazy;", "getLegNumber", "()I", "Lcom/expedia/performance/tracker/model/ScreenId;", "viewId$delegate", "getViewId", "()Ljava/lang/String;", "getViewId$annotations", "viewId", "Z", "Lcom/expedia/flights/results/tracking/FlightsResultsTracking;", "resultsTracking$delegate", "getResultsTracking", "()Lcom/expedia/flights/results/tracking/FlightsResultsTracking;", "resultsTracking", "", "flightSCIndexMapper", "Ljava/util/Set;", "getFlightSCIndexMapper", "()Ljava/util/Set;", "Law3/e0;", "Lcom/expedia/flights/data/FlightsBRLResultState;", "_flightsBRLResultState", "Law3/e0;", "Law3/s0;", "flightsBRLResultDataState", "Law3/s0;", "getFlightsBRLResultDataState", "()Law3/s0;", "setFlightsBRLResultDataState", "(Law3/s0;)V", "clientSideAnalytics", "Lke/l;", "getClientSideAnalytics", "()Lke/l;", "setClientSideAnalytics", "trackedAdBeacons", "lastVisibleIndex", "getLastVisibleIndex", "()Law3/e0;", "getLastVisibleIndex$annotations", "Companion", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public class SponsoredContentViewModelImpl extends AbstractC4086d1 implements SponsoredContentViewModel {

    @NotNull
    public static final String OVERRIDED_ONE_WAY_PAGENAME = "App.Flight.Search.Oneway";

    @NotNull
    private final InterfaceC5597e0<FlightsBRLResultState> _flightsBRLResultState;

    @NotNull
    private final BuildConfigProvider buildConfigProvider;
    private ClientSideAnalytics clientSideAnalytics;

    @NotNull
    private final Set<FlightSCIndexMapper> flightSCIndexMapper;

    @NotNull
    private InterfaceC5625s0<FlightsBRLResultState> flightsBRLResultDataState;

    @NotNull
    private final FlightsBRLResultsUseCase flightsBRLResultsUseCase;

    @NotNull
    private final InterstitialAdTracking interstitialAdTracking;
    private boolean isFromPackage;

    @NotNull
    private final InterfaceC5597e0<Integer> lastVisibleIndex;

    /* renamed from: legNumber$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy legNumber;
    private Number legNumberSetter;

    @NotNull
    private final MesoEventCollectorDataSource mesoEventCollectorDataSource;

    @NotNull
    private final PageNameProvider pageNameProvider;

    @NotNull
    private final RemoteLogger remoteLogger;

    /* renamed from: resultsTracking$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy resultsTracking;

    @NotNull
    private final FlightsResultsTrackingProvider resultsTrackingProvider;

    @NotNull
    private final InterfaceC72640c0 rumTrackable;
    private ScreenId screenId;

    @NotNull
    private final SponsoredContentContextMapper sponsoredContentContextMapper;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final Set<String> trackedAdBeacons;

    /* renamed from: viewId$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewId;
    public static final int $stable = 8;

    /* compiled from: SponsoredContentViewModelImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[LineOfBusiness.values().length];
            try {
                iArr[LineOfBusiness.FLIGHTS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LineOfBusiness.PACKAGES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[FlightsSponsoredContentType.values().length];
            try {
                iArr2[FlightsSponsoredContentType.BRL.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* compiled from: SponsoredContentViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.results.sponsoredContent.SponsoredContentViewModelImpl$fetchFlightsBRLData$1", m123675f = "SponsoredContentViewModelImpl.kt", m123676l = {171}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.results.sponsoredContent.SponsoredContentViewModelImpl$fetchFlightsBRLData$1 */
    public static final class C150581 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $componentId;
        final /* synthetic */ InterfaceC84103o0 $coroutineScope;
        final /* synthetic */ FlightsSponsoredContentAd.SponsoredContentPlacement $data;
        final /* synthetic */ InterfaceC5604i<AbstractC76863d<BrandResultsListingFlightsAdQuery.Data>> $flightsBRLFlow;
        int label;
        final /* synthetic */ SponsoredContentViewModelImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C150581(InterfaceC5604i<? extends AbstractC76863d<BrandResultsListingFlightsAdQuery.Data>> interfaceC5604i, SponsoredContentViewModelImpl sponsoredContentViewModelImpl, InterfaceC84103o0 interfaceC84103o0, String str, FlightsSponsoredContentAd.SponsoredContentPlacement sponsoredContentPlacement, Continuation<? super C150581> continuation) {
            super(2, continuation);
            this.$flightsBRLFlow = interfaceC5604i;
            this.this$0 = sponsoredContentViewModelImpl;
            this.$coroutineScope = interfaceC84103o0;
            this.$componentId = str;
            this.$data = sponsoredContentPlacement;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C150581(this.$flightsBRLFlow, this.this$0, this.$coroutineScope, this.$componentId, this.$data, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i<AbstractC76863d<BrandResultsListingFlightsAdQuery.Data>> interfaceC5604i = this.$flightsBRLFlow;
                final SponsoredContentViewModelImpl sponsoredContentViewModelImpl = this.this$0;
                final InterfaceC84103o0 interfaceC84103o0 = this.$coroutineScope;
                final String str = this.$componentId;
                final FlightsSponsoredContentAd.SponsoredContentPlacement sponsoredContentPlacement = this.$data;
                InterfaceC5606j<? super AbstractC76863d<BrandResultsListingFlightsAdQuery.Data>> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.flights.results.sponsoredContent.SponsoredContentViewModelImpl.fetchFlightsBRLData.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((AbstractC76863d<BrandResultsListingFlightsAdQuery.Data>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(AbstractC76863d<BrandResultsListingFlightsAdQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                        BrandResultsListingFlightsAdQuery.SponsoredContent sponsoredContent;
                        BrandResultsListingFlightsAdQuery.BrandResultListingFlights brandResultListingFlights;
                        if (abstractC76863d instanceof AbstractC76863d.Loading) {
                            SponsoredContentViewModelImpl.updateFlightsBRLState$default(sponsoredContentViewModelImpl, null, interfaceC84103o0, Boxing.m123669a(true), null, 8, null);
                        } else if (abstractC76863d instanceof AbstractC76863d.Success) {
                            AbstractC76863d.Success success = (AbstractC76863d.Success) abstractC76863d;
                            sponsoredContentViewModelImpl.updateFlightsBRLState((BrandResultsListingFlightsAdQuery.Data) success.mo240752a(), interfaceC84103o0, Boxing.m123669a(false), C37955c.m113770a(success.mo240753b()));
                            BrandResultsListingFlightsAdQuery.Data data = (BrandResultsListingFlightsAdQuery.Data) success.mo240752a();
                            if (data != null && (sponsoredContent = data.getSponsoredContent()) != null && (brandResultListingFlights = sponsoredContent.getBrandResultListingFlights()) != null && brandResultListingFlights.getBrandResultsListingFlightsAdFragment() != null) {
                                SponsoredContentViewModelImpl sponsoredContentViewModelImpl2 = sponsoredContentViewModelImpl;
                                sponsoredContentViewModelImpl2.rumTrackable.trackEvent(new ComponentReadyForInteraction(sponsoredContentViewModelImpl2.getViewId(), str, 0, null, 12, null));
                            }
                        } else if (abstractC76863d instanceof AbstractC76863d.Error) {
                            SponsoredContentViewModelImpl.updateFlightsBRLState$default(sponsoredContentViewModelImpl, null, interfaceC84103o0, Boxing.m123669a(false), null, 8, null);
                            AbstractC76863d.Error error = (AbstractC76863d.Error) abstractC76863d;
                            sponsoredContentViewModelImpl.rumTrackable.trackEvent(new ComponentFailed(sponsoredContentViewModelImpl.getViewId(), str, 0, error.getThrowable(), null, 20, null));
                            RemoteLogger remoteLogger = sponsoredContentViewModelImpl.remoteLogger;
                            Log.Level level = Log.Level.ERROR;
                            String message = error.getThrowable().getMessage();
                            if (message == null) {
                                message = "";
                            }
                            remoteLogger.log(level, "Error fetching FlightsBRL data", KeyValuePropertiesKt.m37429kv(CarsBrandResultListing.KEY_ERROR, message), KeyValuePropertiesKt.m37429kv("page_name", sponsoredContentPlacement.getSponsoredContentPlacement().getSponsoredContentContext().getPageName()));
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (interfaceC5604i.collect(interfaceC5606j, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C150581) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SponsoredContentViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.results.sponsoredContent.SponsoredContentViewModelImpl$lazyFetchSponsoredContent$1", m123675f = "SponsoredContentViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.flights.results.sponsoredContent.SponsoredContentViewModelImpl$lazyFetchSponsoredContent$1 */
    public static final class C150591 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Set<FlightSCIndexMapper> $eligibleSponsoredContent;
        int label;
        final /* synthetic */ SponsoredContentViewModelImpl this$0;

        /* compiled from: SponsoredContentViewModelImpl.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: com.expedia.flights.results.sponsoredContent.SponsoredContentViewModelImpl$lazyFetchSponsoredContent$1$WhenMappings */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[FlightsSponsoredContentType.values().length];
                try {
                    iArr[FlightsSponsoredContentType.BRL.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C150591(Set<FlightSCIndexMapper> set, SponsoredContentViewModelImpl sponsoredContentViewModelImpl, Continuation<? super C150591> continuation) {
            super(2, continuation);
            this.$eligibleSponsoredContent = set;
            this.this$0 = sponsoredContentViewModelImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C150591(this.$eligibleSponsoredContent, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            Set<FlightSCIndexMapper> set = this.$eligibleSponsoredContent;
            SponsoredContentViewModelImpl sponsoredContentViewModelImpl = this.this$0;
            for (FlightSCIndexMapper flightSCIndexMapper : set) {
                if (WhenMappings.$EnumSwitchMapping$0[flightSCIndexMapper.getSponsoredContentType().ordinal()] != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                sponsoredContentViewModelImpl.fetchFlightsBRLData(flightSCIndexMapper.getSponsoredContentPlacement(), flightSCIndexMapper.getSponsoredContentIndex());
            }
            this.this$0.getFlightSCIndexMapper().removeAll(this.$eligibleSponsoredContent);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C150591) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SponsoredContentViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.results.sponsoredContent.SponsoredContentViewModelImpl$observeSponsoredContentEligibleForLazyFetch$1", m123675f = "SponsoredContentViewModelImpl.kt", m123676l = {308}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.results.sponsoredContent.SponsoredContentViewModelImpl$observeSponsoredContentEligibleForLazyFetch$1 */
    public static final class C150601 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: SponsoredContentViewModelImpl.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m122960d2 = {"<anonymous>", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "com.expedia.flights.results.sponsoredContent.SponsoredContentViewModelImpl$observeSponsoredContentEligibleForLazyFetch$1$1", m123675f = "SponsoredContentViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: com.expedia.flights.results.sponsoredContent.SponsoredContentViewModelImpl$observeSponsoredContentEligibleForLazyFetch$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {
            /* synthetic */ int I$0;
            int label;
            final /* synthetic */ SponsoredContentViewModelImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(SponsoredContentViewModelImpl sponsoredContentViewModelImpl, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = sponsoredContentViewModelImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.I$0 = ((Number) obj).intValue();
                return anonymousClass1;
            }

            public final Object invoke(int i14, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(Integer.valueOf(i14), continuation)).invokeSuspend(Unit.f159932a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                int i14 = this.I$0;
                Set<FlightSCIndexMapper> flightSCIndexMapper = this.this$0.getFlightSCIndexMapper();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : flightSCIndexMapper) {
                    if (((FlightSCIndexMapper) obj2).getSponsoredContentIndex() <= i14) {
                        arrayList.add(obj2);
                    }
                }
                Set<FlightSCIndexMapper> setV1 = CollectionsKt.m123362v1(arrayList);
                if (!setV1.isEmpty()) {
                    this.this$0.lazyFetchSponsoredContent(setV1);
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Integer num, Continuation<? super Unit> continuation) {
                return invoke(num.intValue(), continuation);
            }
        }

        public C150601(Continuation<? super C150601> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SponsoredContentViewModelImpl.this.new C150601(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5597e0<Integer> lastVisibleIndex = SponsoredContentViewModelImpl.this.getLastVisibleIndex();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(SponsoredContentViewModelImpl.this, null);
                this.label = 1;
                if (C5608k.m25696k(lastVisibleIndex, anonymousClass1, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C150601) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SponsoredContentViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.results.sponsoredContent.SponsoredContentViewModelImpl$updateFlightsBRLState$1", m123675f = "SponsoredContentViewModelImpl.kt", m123676l = {285}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.flights.results.sponsoredContent.SponsoredContentViewModelImpl$updateFlightsBRLState$1 */
    public static final class C150611 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ BrandResultsListingFlightsAdQuery.Data $data;
        final /* synthetic */ Boolean $isBRLLoading;
        final /* synthetic */ String $traceId;
        int label;
        final /* synthetic */ SponsoredContentViewModelImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C150611(BrandResultsListingFlightsAdQuery.Data data, Boolean bool, String str, SponsoredContentViewModelImpl sponsoredContentViewModelImpl, Continuation<? super C150611> continuation) {
            super(2, continuation);
            this.$data = data;
            this.$isBRLLoading = bool;
            this.$traceId = str;
            this.this$0 = sponsoredContentViewModelImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C150611(this.$data, this.$isBRLLoading, this.$traceId, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            BrandResultsListingFlightsAdQuery.BrandResultListingFlights brandResultListingFlights;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                BrandResultsListingFlightsAdQuery.Data data = this.$data;
                BrandResultsListingFlightsAdFragment brandResultsListingFlightsAdFragment = null;
                if (data != null && (brandResultListingFlights = data.getSponsoredContent().getBrandResultListingFlights()) != null) {
                    brandResultsListingFlightsAdFragment = brandResultListingFlights.getBrandResultsListingFlightsAdFragment();
                }
                FlightsBRLResultState flightsBRLResultState = new FlightsBRLResultState(brandResultsListingFlightsAdFragment, this.$isBRLLoading, this.$traceId);
                InterfaceC5597e0 interfaceC5597e0 = this.this$0._flightsBRLResultState;
                this.label = 1;
                if (interfaceC5597e0.emit(flightsBRLResultState, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C150611) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public SponsoredContentViewModelImpl(@NotNull SponsoredContentContextMapper sponsoredContentContextMapper, @NotNull BuildConfigProvider buildConfigProvider, @NotNull MesoEventCollectorDataSource mesoEventCollectorDataSource, @NotNull PageNameProvider pageNameProvider, @NotNull RemoteLogger remoteLogger, @NotNull InterstitialAdTracking interstitialAdTracking, @NotNull FlightsBRLResultsUseCase flightsBRLResultsUseCase, @NotNull FlightsResultsTrackingProvider resultsTrackingProvider, @NotNull TnLEvaluator tnLEvaluator, @NotNull InterfaceC72640c0 rumTrackable) {
        Intrinsics.checkNotNullParameter(sponsoredContentContextMapper, "sponsoredContentContextMapper");
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        Intrinsics.checkNotNullParameter(mesoEventCollectorDataSource, "mesoEventCollectorDataSource");
        Intrinsics.checkNotNullParameter(pageNameProvider, "pageNameProvider");
        Intrinsics.checkNotNullParameter(remoteLogger, "remoteLogger");
        Intrinsics.checkNotNullParameter(interstitialAdTracking, "interstitialAdTracking");
        Intrinsics.checkNotNullParameter(flightsBRLResultsUseCase, "flightsBRLResultsUseCase");
        Intrinsics.checkNotNullParameter(resultsTrackingProvider, "resultsTrackingProvider");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(rumTrackable, "rumTrackable");
        this.sponsoredContentContextMapper = sponsoredContentContextMapper;
        this.buildConfigProvider = buildConfigProvider;
        this.mesoEventCollectorDataSource = mesoEventCollectorDataSource;
        this.pageNameProvider = pageNameProvider;
        this.remoteLogger = remoteLogger;
        this.interstitialAdTracking = interstitialAdTracking;
        this.flightsBRLResultsUseCase = flightsBRLResultsUseCase;
        this.resultsTrackingProvider = resultsTrackingProvider;
        this.tnLEvaluator = tnLEvaluator;
        this.rumTrackable = rumTrackable;
        this.legNumber = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.results.sponsoredContent.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(SponsoredContentViewModelImpl.legNumber_delegate$lambda$0(this.f52348d));
            }
        });
        this.viewId = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.results.sponsoredContent.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SponsoredContentViewModelImpl.viewId_delegate$lambda$1(this.f52349d);
            }
        });
        this.resultsTracking = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.results.sponsoredContent.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SponsoredContentViewModelImpl.resultsTracking_delegate$lambda$2(this.f52350d);
            }
        });
        this.flightSCIndexMapper = new LinkedHashSet();
        InterfaceC5597e0<FlightsBRLResultState> interfaceC5597e0M25784a = C5629u0.m25784a(new FlightsBRLResultState(null, null, null, 7, null));
        this._flightsBRLResultState = interfaceC5597e0M25784a;
        this.flightsBRLResultDataState = interfaceC5597e0M25784a;
        this.trackedAdBeacons = new LinkedHashSet();
        this.lastVisibleIndex = C5629u0.m25784a(-1);
    }

    private final int getLegNumber() {
        return ((Number) this.legNumber.getValue()).intValue();
    }

    private final String getPageName(int legNumber, FlightSearchParams.TripType tripType, LineOfBusiness lineOfBusiness) {
        int i14 = WhenMappings.$EnumSwitchMapping$0[lineOfBusiness.ordinal()];
        if (i14 != 1) {
            if (i14 != 2) {
                return null;
            }
            return legNumber == 0 ? "App.Packages.FH.Flight.Search.Roundtrip.Out" : "App.Packages.FH.Flight.Search.Roundtrip.In";
        }
        if (tripType != null) {
            return Intrinsics.m123810e(tripType.getTripType().name(), "ONE_WAY") ? OVERRIDED_ONE_WAY_PAGENAME : this.pageNameProvider.getFlightResultsPageName(legNumber, tripType, true);
        }
        return null;
    }

    private final FlightsResultsTracking getResultsTracking() {
        return (FlightsResultsTracking) this.resultsTracking.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int legNumber_delegate$lambda$0(SponsoredContentViewModelImpl sponsoredContentViewModelImpl) {
        Number number = sponsoredContentViewModelImpl.legNumberSetter;
        if (number == null) {
            Intrinsics.m123828w("legNumberSetter");
            number = null;
        }
        return number.intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FlightsResultsTracking resultsTracking_delegate$lambda$2(SponsoredContentViewModelImpl sponsoredContentViewModelImpl) {
        return sponsoredContentViewModelImpl.resultsTrackingProvider.provide(sponsoredContentViewModelImpl.getLegNumber());
    }

    private final void trackAdImpressionEvent(List<String> impressionBeacons) {
        for (String str : impressionBeacons) {
            if (!this.trackedAdBeacons.contains(str)) {
                this.trackedAdBeacons.add(str);
                getResultsTracking().track(str);
            }
        }
    }

    public static /* synthetic */ void updateFlightsBRLState$default(SponsoredContentViewModelImpl sponsoredContentViewModelImpl, BrandResultsListingFlightsAdQuery.Data data, InterfaceC84103o0 interfaceC84103o0, Boolean bool, String str, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateFlightsBRLState");
        }
        if ((i14 & 4) != 0) {
            bool = null;
        }
        if ((i14 & 8) != 0) {
            str = null;
        }
        sponsoredContentViewModelImpl.updateFlightsBRLState(data, interfaceC84103o0, bool, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String viewId_delegate$lambda$1(SponsoredContentViewModelImpl sponsoredContentViewModelImpl) {
        if (!EvaluationDataExtensionsKt.isControl(sponsoredContentViewModelImpl.tnLEvaluator.evaluate(Long.parseLong(EnumC78671a.f322494a4.getId())))) {
            return "";
        }
        ScreenId screenId = sponsoredContentViewModelImpl.screenId;
        String id4 = screenId != null ? screenId.getId() : null;
        return id4 == null ? "" : id4;
    }

    @Override // com.expedia.flights.results.sponsoredContent.SponsoredContentViewModel
    public void fetchFlightsBRLData(FlightsSponsoredContentAd.SponsoredContentPlacement data, int index) {
        InterfaceC84103o0 interfaceC84103o0M18680a = C4089e1.m18680a(this);
        if (data == null) {
            updateFlightsBRLState$default(this, null, interfaceC84103o0M18680a, null, null, 12, null);
            return;
        }
        String flightsSrpBrlComponentId = MeSoRumUtilsKt.getFlightsSrpBrlComponentId(this.isFromPackage, index);
        this.rumTrackable.trackEvent(new ComponentStart(getViewId(), flightsSrpBrlComponentId, null, 4, null));
        SponsoredContentPlacement.SponsoredContentContext sponsoredContentContext = data.getSponsoredContentPlacement().getSponsoredContentContext();
        AbstractC46506w0 sponsoredContentTargeting = SponsoredContentViewModelImplKt.getSponsoredContentTargeting(sponsoredContentContext);
        FlightsBRLResultsUseCase flightsBRLResultsUseCase = this.flightsBRLResultsUseCase;
        String pageName = sponsoredContentContext.getPageName();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        String variant = sponsoredContentContext.getVariant();
        if (variant == null) {
            variant = "";
        }
        C84086k.m264625d(interfaceC84103o0M18680a, C84060e1.m264495b(), null, new C150581(flightsBRLResultsUseCase.invoke(new FlightsBRLResultsUseCase.FlightsBRLRequest(new SponsoredContentContextInput(pageName, sponsoredContentContext.getSponsoredContentId(), sponsoredContentTargeting, companion.m146518b(variant)))), this, interfaceC84103o0M18680a, flightsSrpBrlComponentId, data, null), 2, null);
    }

    @Override // com.expedia.flights.results.sponsoredContent.SponsoredContentViewModel
    public void fireFSLBeacons(@NotNull List<String> beaconUrls) {
        Intrinsics.checkNotNullParameter(beaconUrls, "beaconUrls");
        if (this.buildConfigProvider.getIsDebug() || beaconUrls.isEmpty()) {
            this.remoteLogger.log(Log.Level.WARN, "Beacon url is either null or user in debug mode", new KeyValue[0]);
        } else {
            trackAdImpressionEvent(beaconUrls);
        }
    }

    @Override // com.expedia.flights.results.sponsoredContent.SponsoredContentViewModel
    public void fireRenderBeacon(String beaconUrl) {
        this.mesoEventCollectorDataSource.fireBeacon(beaconUrl);
    }

    public final ClientSideAnalytics getClientSideAnalytics() {
        return this.clientSideAnalytics;
    }

    @Override // com.expedia.flights.results.sponsoredContent.SponsoredContentViewModel
    @NotNull
    public Set<FlightSCIndexMapper> getFlightSCIndexMapper() {
        return this.flightSCIndexMapper;
    }

    @Override // com.expedia.flights.results.sponsoredContent.SponsoredContentViewModel
    @NotNull
    public InterfaceC5625s0<FlightsBRLResultState> getFlightsBRLResultDataState() {
        return this.flightsBRLResultDataState;
    }

    @NotNull
    public final InterfaceC5597e0<Integer> getLastVisibleIndex() {
        return this.lastVisibleIndex;
    }

    @Override // com.expedia.flights.results.sponsoredContent.SponsoredContentViewModel
    public SponsoredContentContextInput getSponsoredContentContext(@NotNull FlightSearchQueryParams flightSearchQueryParams, boolean isPackages) {
        Intrinsics.checkNotNullParameter(flightSearchQueryParams, "flightSearchQueryParams");
        return this.sponsoredContentContextMapper.toSponsoredContentContext(flightSearchQueryParams.getSearchParams(), flightSearchQueryParams.getLegNumber(), getPageName(flightSearchQueryParams.getLegNumber(), flightSearchQueryParams.getSearchParams().getTripType(), isPackages ? LineOfBusiness.PACKAGES : LineOfBusiness.FLIGHTS), "INT");
    }

    @NotNull
    public final String getViewId() {
        return (String) this.viewId.getValue();
    }

    @Override // com.expedia.flights.results.sponsoredContent.SponsoredContentViewModel
    public void lazyFetchSponsoredContent(@NotNull Set<FlightSCIndexMapper> eligibleSponsoredContent) {
        Intrinsics.checkNotNullParameter(eligibleSponsoredContent, "eligibleSponsoredContent");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C150591(eligibleSponsoredContent, this, null), 3, null);
    }

    @Override // com.expedia.flights.results.sponsoredContent.SponsoredContentViewModel
    public void observeSponsoredContentEligibleForLazyFetch() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C150601(null), 3, null);
    }

    @Override // com.expedia.flights.results.sponsoredContent.SponsoredContentViewModel
    public void resetLazyFetchData() {
        getFlightSCIndexMapper().clear();
        updateLastVisibleIndex(-1);
    }

    public final void setClientSideAnalytics(ClientSideAnalytics clientSideAnalytics) {
        this.clientSideAnalytics = clientSideAnalytics;
    }

    public final void setClientSideAnalyticsData(@NotNull ClientSideAnalytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.clientSideAnalytics = analytics;
    }

    public void setFlightsBRLResultDataState(@NotNull InterfaceC5625s0<FlightsBRLResultState> interfaceC5625s0) {
        Intrinsics.checkNotNullParameter(interfaceC5625s0, "<set-?>");
        this.flightsBRLResultDataState = interfaceC5625s0;
    }

    @Override // com.expedia.flights.results.sponsoredContent.SponsoredContentViewModel
    public void setIsFromPackage(boolean isFromPackage) {
        this.isFromPackage = isFromPackage;
    }

    @Override // com.expedia.flights.results.sponsoredContent.SponsoredContentViewModel
    public void setLegNumber(int legNumber) {
        this.legNumberSetter = Integer.valueOf(legNumber);
    }

    @Override // com.expedia.flights.results.sponsoredContent.SponsoredContentViewModel
    public void setScreenId(ScreenId screenId) {
        this.screenId = screenId;
    }

    public final void trackInterstitialAdImpression() {
        ClientSideAnalytics clientSideAnalytics = this.clientSideAnalytics;
        if (clientSideAnalytics != null) {
            this.interstitialAdTracking.trackImpression(clientSideAnalytics);
        }
    }

    @Override // com.expedia.flights.results.sponsoredContent.SponsoredContentViewModel
    public void updateBRLPlacement(@NotNull FlightSCIndexMapper result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (WhenMappings.$EnumSwitchMapping$1[result.getSponsoredContentType().ordinal()] != 1) {
            throw new NoWhenBranchMatchedException();
        }
        getFlightSCIndexMapper().add(FlightSCIndexMapper.copy$default(result, result.getSponsoredContentIndex() - 5, null, null, 6, null));
    }

    public final void updateFlightsBRLState(BrandResultsListingFlightsAdQuery.Data data, @NotNull InterfaceC84103o0 coroutineScope, Boolean isBRLLoading, String traceId) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        C84086k.m264625d(coroutineScope, null, null, new C150611(data, isBRLLoading, traceId, this, null), 3, null);
    }

    @Override // com.expedia.flights.results.sponsoredContent.SponsoredContentViewModel
    public void updateLastVisibleIndex(int lastVisibleItemPosition) {
        if (this.lastVisibleIndex.getValue().intValue() != lastVisibleItemPosition) {
            this.lastVisibleIndex.setValue(Integer.valueOf(lastVisibleItemPosition));
        }
    }

    public static /* synthetic */ void getLastVisibleIndex$annotations() {
    }

    public static /* synthetic */ void getViewId$annotations() {
    }
}
