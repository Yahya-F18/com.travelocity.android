package com.expedia.shopping.flights.search.p146vm;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.InterfaceC5595d0;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.error.CoroutineNetworkErrorHandler;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.data.BaseSearchParams;
import com.expedia.bookings.data.ChildTraveler;
import com.expedia.bookings.data.Codes;
import com.expedia.bookings.data.Location;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.flights.FlightMultiDestinationSearchParam;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.services.NonFatalLogger;
import com.expedia.cars.utils.Navigation;
import com.expedia.flights.search.FlightsSearchHandler;
import com.expedia.flights.search.params.FlightSearchTriggerSource;
import com.expedia.flights.search.params.FlightsMetaParams;
import com.expedia.flights.search.params.FlightsRateDetailsMetaParams;
import com.expedia.legacy.data.FlightSearchLeg;
import com.expedia.legacy.utils.FlightsDataUtil;
import com.expedia.performance.tracker.model.ScreenId;
import com.expedia.search.utils.SearchFormHelper;
import com.expedia.search.utils.SearchFormLogHelper;
import com.expedia.shopping.flights.search.FlightSearchFragmentDependencySource;
import com.expedia.shopping.flights.search.p146vm.FlightSearchEffect;
import com.expedia.shopping.flights.search.performance.FlightLaunchKeyComponents;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.InsuranceCriteriaInput;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import p573rf.FlightsDetailsJourneySearchCriteriaQuery;
import tj0.InterfaceC72640c0;
import tj0.ViewInit;
import ws3.AbstractC80849q;
import xv3.AbstractC84087k0;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zs3.InterfaceC88517g;

/* compiled from: FlightSearchFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001BK\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010#\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\u0004\u0018\u00010%*\u00020\u0014H\u0002¢\u0006\u0004\b&\u0010'J\u0015\u0010(\u001a\u0004\u0018\u00010%*\u00020\u0014H\u0002¢\u0006\u0004\b(\u0010'J\u0019\u0010+\u001a\u0004\u0018\u00010%2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J1\u00100\u001a\u00020\u00162\u0006\u0010-\u001a\u00020\u00142\u0006\u0010.\u001a\u00020)2\u0006\u0010/\u001a\u00020!2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b0\u00101J\r\u00103\u001a\u000202¢\u0006\u0004\b3\u00104J)\u00107\u001a\u00020\u00162\u0006\u0010-\u001a\u00020)2\b\u00105\u001a\u0004\u0018\u00010)2\b\u00106\u001a\u0004\u0018\u00010)¢\u0006\u0004\b7\u00108J+\u00109\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010/\u001a\u0004\u0018\u00010!2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0007¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u00020\u0016¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020\u0016¢\u0006\u0004\b=\u0010<J;\u0010A\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020@0?\u0012\u0004\u0012\u00020\u00160>2\u0006\u0010-\u001a\u00020\u00142\u0006\u0010/\u001a\u00020!2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0007¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u00020\u00162\u0006\u0010-\u001a\u00020\u0014H\u0007¢\u0006\u0004\bC\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010D\u001a\u0004\bE\u0010FR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010G\u001a\u0004\bH\u0010IR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010JR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010KR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010LR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010MR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010NR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010OR\u0014\u0010P\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u001b\u0010W\u001a\u00020R8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\"\u0010X\u001a\u0002028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u00104\"\u0004\b[\u0010\\R\u001b\u0010_\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b]\u0010T\u001a\u0004\b^\u00104¨\u0006`"}, m122960d2 = {"Lcom/expedia/shopping/flights/search/vm/FlightSearchFragmentViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/androidcommon/error/CoroutineNetworkErrorHandler;", "coroutineErrorHandler", "Lcom/expedia/shopping/flights/search/FlightSearchFragmentDependencySource;", "flightSearchFragmentDependencySource", "Lcom/expedia/search/utils/SearchFormHelper;", "searchFormHelper", "Lcom/expedia/search/utils/SearchFormLogHelper;", "searchFormLogHelper", "Ltj0/c0;", "rumTrackerProvider", "Lcom/expedia/shopping/flights/search/performance/FlightLaunchKeyComponents;", "flightLaunchKeyComponents", "Lxv3/k0;", "mainDispatcher", "Lcom/expedia/bookings/services/NonFatalLogger;", "nonFatalLogger", "<init>", "(Lcom/expedia/bookings/androidcommon/error/CoroutineNetworkErrorHandler;Lcom/expedia/shopping/flights/search/FlightSearchFragmentDependencySource;Lcom/expedia/search/utils/SearchFormHelper;Lcom/expedia/search/utils/SearchFormLogHelper;Ltj0/c0;Lcom/expedia/shopping/flights/search/performance/FlightLaunchKeyComponents;Lxv3/k0;Lcom/expedia/bookings/services/NonFatalLogger;)V", "Lcom/expedia/flights/search/params/FlightSearchParams;", "searchParams", "", "prepopulateSearchForm", "(Lcom/expedia/flights/search/params/FlightSearchParams;)V", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", "convertToFormParams", "(Lcom/expedia/flights/search/params/FlightSearchParams;)Lcom/expedia/bookings/data/flights/FlightSearchParams;", "formParams", "Lcom/expedia/flights/search/params/FlightsMetaParams;", "parsedSearchMetaParams", "startSearchAndNavigateToResults", "(Lcom/expedia/bookings/data/flights/FlightSearchParams;Lcom/expedia/flights/search/params/FlightsMetaParams;)V", "Lcom/expedia/flights/search/params/FlightsRateDetailsMetaParams;", "metaParams", "startSearchAndNavigateToRateDetails", "(Lcom/expedia/bookings/data/flights/FlightSearchParams;Lcom/expedia/flights/search/params/FlightsRateDetailsMetaParams;)V", "Lcom/expedia/bookings/data/SuggestionV4;", "getDepartureSuggestion", "(Lcom/expedia/flights/search/params/FlightSearchParams;)Lcom/expedia/bookings/data/SuggestionV4;", "getArrivalSuggestion", "", "airportCode", "airportCodeToSuggestion", "(Ljava/lang/String;)Lcom/expedia/bookings/data/SuggestionV4;", Navigation.CAR_SEARCH_PARAMS, "journeyContinuationId", "parsedRateDetailsMetaParams", "handlePathUsingJourneyContinuationId", "(Lcom/expedia/flights/search/params/FlightSearchParams;Ljava/lang/String;Lcom/expedia/flights/search/params/FlightsRateDetailsMetaParams;Lcom/expedia/flights/search/params/FlightsMetaParams;)V", "", "shouldShowFlightsInfoSiteExperience", "()Z", "rateDetailMetaParams", "searchMetaParams", "setSearchParams", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "processSearchParams", "(Lcom/expedia/flights/search/params/FlightSearchParams;Lcom/expedia/flights/search/params/FlightsRateDetailsMetaParams;Lcom/expedia/flights/search/params/FlightsMetaParams;)V", "startFlightPerformanceTracker", "()V", "onDestroy", "Lkotlin/Function1;", "", "Lrf/e$e;", "processFlightsRateDetailSearchContextFlightsDetailData", "(Lcom/expedia/flights/search/params/FlightSearchParams;Lcom/expedia/flights/search/params/FlightsRateDetailsMetaParams;Lcom/expedia/flights/search/params/FlightsMetaParams;)Lkotlin/jvm/functions/Function1;", "initMultiDestSearchMapper", "Lcom/expedia/bookings/androidcommon/error/CoroutineNetworkErrorHandler;", "getCoroutineErrorHandler", "()Lcom/expedia/bookings/androidcommon/error/CoroutineNetworkErrorHandler;", "Lcom/expedia/shopping/flights/search/FlightSearchFragmentDependencySource;", "getFlightSearchFragmentDependencySource", "()Lcom/expedia/shopping/flights/search/FlightSearchFragmentDependencySource;", "Lcom/expedia/search/utils/SearchFormHelper;", "Lcom/expedia/search/utils/SearchFormLogHelper;", "Ltj0/c0;", "Lcom/expedia/shopping/flights/search/performance/FlightLaunchKeyComponents;", "Lxv3/k0;", "Lcom/expedia/bookings/services/NonFatalLogger;", "TAG", "Ljava/lang/String;", "Lcom/expedia/shopping/flights/search/vm/FlightSearchViewModel;", "searchViewModel$delegate", "Lkotlin/Lazy;", "getSearchViewModel", "()Lcom/expedia/shopping/flights/search/vm/FlightSearchViewModel;", "searchViewModel", "shouldSkipSearchForm", "Z", "getShouldSkipSearchForm", "setShouldSkipSearchForm", "(Z)V", "shouldShowFlightsInfoSite$delegate", "getShouldShowFlightsInfoSite", "shouldShowFlightsInfoSite", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class FlightSearchFragmentViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final String TAG;

    @NotNull
    private final CoroutineNetworkErrorHandler coroutineErrorHandler;

    @NotNull
    private final FlightLaunchKeyComponents flightLaunchKeyComponents;

    @NotNull
    private final FlightSearchFragmentDependencySource flightSearchFragmentDependencySource;

    @NotNull
    private final AbstractC84087k0 mainDispatcher;

    @NotNull
    private final NonFatalLogger nonFatalLogger;

    @NotNull
    private final InterfaceC72640c0 rumTrackerProvider;

    @NotNull
    private final SearchFormHelper searchFormHelper;

    @NotNull
    private final SearchFormLogHelper searchFormLogHelper;

    /* renamed from: searchViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy searchViewModel;

    /* renamed from: shouldShowFlightsInfoSite$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy shouldShowFlightsInfoSite;
    private boolean shouldSkipSearchForm;

    /* compiled from: FlightSearchFragmentViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.shopping.flights.search.vm.FlightSearchFragmentViewModel$startSearchAndNavigateToRateDetails$1", m123675f = "FlightSearchFragmentViewModel.kt", m123676l = {PhoneLaunchActivity.RequestCodeConstants.LOYALTY_HISTORY_REQUEST_CODE}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.shopping.flights.search.vm.FlightSearchFragmentViewModel$startSearchAndNavigateToRateDetails$1 */
    public static final class C179451 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C179451(Continuation<? super C179451> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightSearchFragmentViewModel.this.new C179451(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0<FlightSearchEffect> effect = FlightSearchFragmentViewModel.this.getSearchViewModel().getEffect();
                FlightSearchEffect.NavigateToResultsFragment navigateToResultsFragment = new FlightSearchEffect.NavigateToResultsFragment(true);
                this.label = 1;
                if (effect.emit(navigateToResultsFragment, this) == objM68194g) {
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
            return ((C179451) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightSearchFragmentViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.shopping.flights.search.vm.FlightSearchFragmentViewModel$startSearchAndNavigateToResults$1", m123675f = "FlightSearchFragmentViewModel.kt", m123676l = {201}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.shopping.flights.search.vm.FlightSearchFragmentViewModel$startSearchAndNavigateToResults$1 */
    public static final class C179461 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C179461(Continuation<? super C179461> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightSearchFragmentViewModel.this.new C179461(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0<FlightSearchEffect> effect = FlightSearchFragmentViewModel.this.getSearchViewModel().getEffect();
                FlightSearchEffect.NavigateToResultsFragment navigateToResultsFragment = new FlightSearchEffect.NavigateToResultsFragment(false);
                this.label = 1;
                if (effect.emit(navigateToResultsFragment, this) == objM68194g) {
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
            return ((C179461) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public FlightSearchFragmentViewModel(@NotNull CoroutineNetworkErrorHandler coroutineErrorHandler, @NotNull FlightSearchFragmentDependencySource flightSearchFragmentDependencySource, @NotNull SearchFormHelper searchFormHelper, @NotNull SearchFormLogHelper searchFormLogHelper, @NotNull InterfaceC72640c0 rumTrackerProvider, @NotNull FlightLaunchKeyComponents flightLaunchKeyComponents, @NotNull AbstractC84087k0 mainDispatcher, @NotNull NonFatalLogger nonFatalLogger) {
        Intrinsics.checkNotNullParameter(coroutineErrorHandler, "coroutineErrorHandler");
        Intrinsics.checkNotNullParameter(flightSearchFragmentDependencySource, "flightSearchFragmentDependencySource");
        Intrinsics.checkNotNullParameter(searchFormHelper, "searchFormHelper");
        Intrinsics.checkNotNullParameter(searchFormLogHelper, "searchFormLogHelper");
        Intrinsics.checkNotNullParameter(rumTrackerProvider, "rumTrackerProvider");
        Intrinsics.checkNotNullParameter(flightLaunchKeyComponents, "flightLaunchKeyComponents");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(nonFatalLogger, "nonFatalLogger");
        this.coroutineErrorHandler = coroutineErrorHandler;
        this.flightSearchFragmentDependencySource = flightSearchFragmentDependencySource;
        this.searchFormHelper = searchFormHelper;
        this.searchFormLogHelper = searchFormLogHelper;
        this.rumTrackerProvider = rumTrackerProvider;
        this.flightLaunchKeyComponents = flightLaunchKeyComponents;
        this.mainDispatcher = mainDispatcher;
        this.nonFatalLogger = nonFatalLogger;
        this.TAG = "javaClass";
        this.searchViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.shopping.flights.search.vm.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightSearchFragmentViewModel.searchViewModel_delegate$lambda$0(this.f55032d);
            }
        });
        this.shouldShowFlightsInfoSite = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.shopping.flights.search.vm.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(FlightSearchFragmentViewModel.shouldShowFlightsInfoSite_delegate$lambda$1(this.f55033d));
            }
        });
        nonFatalLogger.log("Instance ID: FlightSearchFragmentViewModel - SharedViewModel: " + flightSearchFragmentDependencySource.getSharedViewModel().getClass().hashCode() + " & Search Handler: " + flightSearchFragmentDependencySource.getSharedViewModel().getSearchHandler().getClass().hashCode());
        flightSearchFragmentDependencySource.getFlightsSearchTracking().trackSearchPageLoad();
        flightSearchFragmentDependencySource.getFlightMapper().getFlightResultsMapper().clearClientSelectedFlightLegs();
    }

    private final SuggestionV4 airportCodeToSuggestion(String airportCode) {
        return FlightsDataUtil.INSTANCE.getSuggestionFromDeeplinkLocation(airportCode);
    }

    private final FlightSearchParams convertToFormParams(com.expedia.flights.search.params.FlightSearchParams searchParams) {
        FlightSearchParams.Builder builder = new FlightSearchParams.Builder(this.flightSearchFragmentDependencySource.getFetchResources().mo279873int(C9869R.integer.calendar_max_duration_range_flight), this.flightSearchFragmentDependencySource.getFetchResources().mo279873int(C9869R.integer.calendar_max_duration_range_flight));
        List<FlightSearchLeg> queryLegs = searchParams.getQueryLegs();
        Intrinsics.checkNotNullExpressionValue(queryLegs, "getQueryLegs(...)");
        ArrayList<FlightSearchLeg> arrayList = new ArrayList();
        for (Object obj : queryLegs) {
            FlightSearchLeg flightSearchLeg = (FlightSearchLeg) obj;
            if (flightSearchLeg.getArrivalLocation() != null && flightSearchLeg.getDepartureLocation() != null && flightSearchLeg.getDepartureDate() != null && flightSearchLeg.getArrivalLocation().getDestinationId() != null && flightSearchLeg.getDepartureLocation().getDestinationId() != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
        for (FlightSearchLeg flightSearchLeg2 : arrayList) {
            String destinationId = flightSearchLeg2.getArrivalLocation().getDestinationId();
            Intrinsics.checkNotNullExpressionValue(destinationId, "getDestinationId(...)");
            SuggestionV4 suggestionV4AirportCodeToSuggestion = airportCodeToSuggestion(destinationId);
            Intrinsics.m123812g(suggestionV4AirportCodeToSuggestion);
            String destinationId2 = flightSearchLeg2.getDepartureLocation().getDestinationId();
            Intrinsics.checkNotNullExpressionValue(destinationId2, "getDestinationId(...)");
            SuggestionV4 suggestionV4AirportCodeToSuggestion2 = airportCodeToSuggestion(destinationId2);
            Intrinsics.m123812g(suggestionV4AirportCodeToSuggestion2);
            LocalDate departureDate = flightSearchLeg2.getDepartureDate();
            Intrinsics.checkNotNullExpressionValue(departureDate, "getDepartureDate(...)");
            arrayList2.add(new FlightMultiDestinationSearchParam(suggestionV4AirportCodeToSuggestion, suggestionV4AirportCodeToSuggestion2, departureDate));
        }
        FlightSearchParams.Builder builderTrips = builder.trips(arrayList2);
        FlightSearchParams.TripType tripType = searchParams.getTripType();
        if (tripType == null) {
            tripType = (searchParams.getDepartureDate() == null || searchParams.getReturnDate() != null) ? FlightSearchParams.TripType.RETURN : FlightSearchParams.TripType.ONE_WAY;
        }
        BaseSearchParams.Builder builderAdults = builderTrips.tripType(tripType).flightCabinClass(searchParams.getFlightCabinClass()).infantSeatingInLap(searchParams.getInfantSeatingInLap()).startDate(searchParams.getDepartureDate()).endDate(searchParams.getReturnDate()).origin(getDepartureSuggestion(searchParams)).destination(getArrivalSuggestion(searchParams)).adults(searchParams.getNumAdults());
        List<ChildTraveler> children = searchParams.getChildren();
        Intrinsics.checkNotNullExpressionValue(children, "getChildren(...)");
        List<ChildTraveler> list = children;
        ArrayList arrayList3 = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList3.add(Integer.valueOf(((ChildTraveler) it.next()).getAge()));
        }
        BaseSearchParams.Builder builderChildren = builderAdults.children(CollectionsKt.m123352q1(arrayList3));
        if (!builderChildren.areRequiredParamsFilled() || !builderChildren.hasValidDateDuration()) {
            return null;
        }
        BaseSearchParams baseSearchParamsBuild = builderChildren.build();
        Intrinsics.m123813h(baseSearchParamsBuild, "null cannot be cast to non-null type com.expedia.bookings.data.flights.FlightSearchParams");
        return (FlightSearchParams) baseSearchParamsBuild;
    }

    private final SuggestionV4 getArrivalSuggestion(com.expedia.flights.search.params.FlightSearchParams flightSearchParams) {
        String destinationId;
        Location arrivalLocation = flightSearchParams.getArrivalLocation();
        if (arrivalLocation == null || (destinationId = arrivalLocation.getDestinationId()) == null) {
            return null;
        }
        return airportCodeToSuggestion(destinationId);
    }

    private final SuggestionV4 getDepartureSuggestion(com.expedia.flights.search.params.FlightSearchParams flightSearchParams) {
        String destinationId;
        Location departureLocation = flightSearchParams.getDepartureLocation();
        if (departureLocation == null || (destinationId = departureLocation.getDestinationId()) == null) {
            return null;
        }
        return airportCodeToSuggestion(destinationId);
    }

    private final boolean getShouldShowFlightsInfoSite() {
        return ((Boolean) this.shouldShowFlightsInfoSite.getValue()).booleanValue();
    }

    private final void handlePathUsingJourneyContinuationId(com.expedia.flights.search.params.FlightSearchParams params, String journeyContinuationId, FlightsRateDetailsMetaParams parsedRateDetailsMetaParams, FlightsMetaParams parsedSearchMetaParams) {
        AbstractC80849q<List<FlightsDetailsJourneySearchCriteriaQuery.FlightsSelectedJourneyDetail>> flightsSelectedJourneyDetails = this.flightSearchFragmentDependencySource.getFlightsJourneyContinuationIdGraphqlRepo().getFlightsSelectedJourneyDetails(journeyContinuationId);
        final Function1<List<FlightsDetailsJourneySearchCriteriaQuery.FlightsSelectedJourneyDetail>, Unit> function1ProcessFlightsRateDetailSearchContextFlightsDetailData = processFlightsRateDetailSearchContextFlightsDetailData(params, parsedRateDetailsMetaParams, parsedSearchMetaParams);
        flightsSelectedJourneyDetails.subscribe(new InterfaceC88517g(function1ProcessFlightsRateDetailSearchContextFlightsDetailData) { // from class: com.expedia.shopping.flights.search.vm.FlightSearchFragmentViewModel$sam$io_reactivex_rxjava3_functions_Consumer$0
            private final /* synthetic */ Function1 function;

            {
                Intrinsics.checkNotNullParameter(function1ProcessFlightsRateDetailSearchContextFlightsDetailData, "function");
                this.function = function1ProcessFlightsRateDetailSearchContextFlightsDetailData;
            }

            @Override // zs3.InterfaceC88517g
            public final /* synthetic */ void accept(Object obj) {
                this.function.invoke(obj);
            }
        }, new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.vm.FlightSearchFragmentViewModel.handlePathUsingJourneyContinuationId.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Log.m40556e(FlightSearchFragmentViewModel.this.TAG, "Error with journeyContinuationIdGraphqlService" + it.getMessage());
            }
        });
    }

    private final void prepopulateSearchForm(com.expedia.flights.search.params.FlightSearchParams searchParams) {
        getSearchViewModel().datesUpdated(searchParams.getDepartureDate(), searchParams.getReturnDate());
        getSearchViewModel().getCalendarViewModel().getDateSetObservable().onNext(Unit.f159932a);
        SuggestionV4 departureSuggestion = getDepartureSuggestion(searchParams);
        if (departureSuggestion != null) {
            getSearchViewModel().getOriginLocationObserver().onNext(departureSuggestion);
        }
        SuggestionV4 arrivalSuggestion = getArrivalSuggestion(searchParams);
        if (arrivalSuggestion != null) {
            getSearchViewModel().getDestinationLocationObserver().onNext(arrivalSuggestion);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit processFlightsRateDetailSearchContextFlightsDetailData$lambda$14(FlightSearchFragmentViewModel flightSearchFragmentViewModel, com.expedia.flights.search.params.FlightSearchParams flightSearchParams, FlightsRateDetailsMetaParams flightsRateDetailsMetaParams, FlightsMetaParams flightsMetaParams, List it) throws Throwable {
        Intrinsics.checkNotNullParameter(it, "it");
        com.expedia.flights.search.params.FlightSearchParams flightSearchParamsForDeepLink = flightSearchFragmentViewModel.flightSearchFragmentDependencySource.getFlightSearchFragmentJourneyHelper().getFlightSearchParamsForDeepLink(flightSearchParams, it);
        if (flightSearchParamsForDeepLink.getTripType() == FlightSearchParams.TripType.MULTI_DEST) {
            flightSearchFragmentViewModel.initMultiDestSearchMapper(flightSearchParamsForDeepLink);
        }
        flightSearchFragmentViewModel.processSearchParams(flightSearchParamsForDeepLink, flightsRateDetailsMetaParams, flightsMetaParams);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FlightSearchViewModel searchViewModel_delegate$lambda$0(FlightSearchFragmentViewModel flightSearchFragmentViewModel) {
        InterfaceC84103o0 interfaceC84103o0M18680a = C4089e1.m18680a(flightSearchFragmentViewModel);
        CoroutineNetworkErrorHandler coroutineNetworkErrorHandler = flightSearchFragmentViewModel.coroutineErrorHandler;
        FlightSearchFragmentDependencySource flightSearchFragmentDependencySource = flightSearchFragmentViewModel.flightSearchFragmentDependencySource;
        FlightSearchViewModel flightSearchViewModel = new FlightSearchViewModel(interfaceC84103o0M18680a, coroutineNetworkErrorHandler, flightSearchFragmentDependencySource, flightSearchFragmentDependencySource.getSharedViewModel().getSearchHandler().getTnLEvaluator(), flightSearchFragmentViewModel.mainDispatcher);
        flightSearchViewModel.setSearchFormHelper(flightSearchFragmentViewModel.searchFormHelper);
        flightSearchViewModel.setSearchFormLogHelper(flightSearchFragmentViewModel.searchFormLogHelper);
        flightSearchViewModel.isReadyForInteractionTracking().onNext(Unit.f159932a);
        return flightSearchViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean shouldShowFlightsInfoSite_delegate$lambda$1(FlightSearchFragmentViewModel flightSearchFragmentViewModel) {
        return flightSearchFragmentViewModel.getSearchViewModel().getTnLEvaluator().isVariant(TnLMVTValue.FLIGHTS_FIS_STEPPED_EXPERIENCE_FEATURE_GATE, true) && flightSearchFragmentViewModel.getSearchViewModel().getTnLEvaluator().isVariant(TnLMVTValue.FLIGHTS_FIS_STEPPED_EXPERIENCE_TEST, true);
    }

    private final void startSearchAndNavigateToRateDetails(FlightSearchParams formParams, FlightsRateDetailsMetaParams metaParams) {
        this.flightSearchFragmentDependencySource.getFlightMapper().getFlightResultsMapper().getFlightSearchMapper().getClientSearchParams().onNext(formParams);
        this.flightSearchFragmentDependencySource.getFlightMapper().getFlightResultsMapper().getFlightSearchMapper().setFirstVisit(false);
        this.flightSearchFragmentDependencySource.getSharedViewModel().getFlightsRateDetailsFragmentDataHandler().setFlightsSearchParams(formParams, metaParams);
        this.flightSearchFragmentDependencySource.getSharedViewModel().getSearchHandler().setParsedSearchParams(formParams);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C179451(null), 3, null);
    }

    private final void startSearchAndNavigateToResults(FlightSearchParams formParams, FlightsMetaParams parsedSearchMetaParams) throws Throwable {
        this.flightSearchFragmentDependencySource.getFlightMapper().getFlightResultsMapper().getFlightSearchMapper().getClientSearchParams().onNext(formParams);
        this.flightSearchFragmentDependencySource.getFlightMapper().getFlightResultsMapper().getFlightSearchMapper().setFirstVisit(false);
        FlightsSearchHandler.doFlightSearch$default(this.flightSearchFragmentDependencySource.getSharedViewModel().getSearchHandler(), 0, formParams, FlightSearchTriggerSource.INITIAL_SEARCH, false, parsedSearchMetaParams, (InsuranceCriteriaInput) null, (String) null, false, 224, (Object) null);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C179461(null), 3, null);
    }

    @NotNull
    public final CoroutineNetworkErrorHandler getCoroutineErrorHandler() {
        return this.coroutineErrorHandler;
    }

    @NotNull
    public final FlightSearchFragmentDependencySource getFlightSearchFragmentDependencySource() {
        return this.flightSearchFragmentDependencySource;
    }

    @NotNull
    public final FlightSearchViewModel getSearchViewModel() {
        return (FlightSearchViewModel) this.searchViewModel.getValue();
    }

    public final boolean getShouldSkipSearchForm() {
        return this.shouldSkipSearchForm;
    }

    public final void initMultiDestSearchMapper(@NotNull com.expedia.flights.search.params.FlightSearchParams params) {
        String destinationId;
        String destinationId2;
        Intrinsics.checkNotNullParameter(params, "params");
        List<FlightSearchLeg> queryLegs = params.getQueryLegs();
        Intrinsics.checkNotNullExpressionValue(queryLegs, "getQueryLegs(...)");
        Iterator<T> it = queryLegs.iterator();
        int i14 = 0;
        while (true) {
            suggestionV4AirportCodeToSuggestion = null;
            SuggestionV4 suggestionV4AirportCodeToSuggestion = null;
            if (!it.hasNext()) {
                break;
            }
            FlightSearchLeg flightSearchLeg = (FlightSearchLeg) it.next();
            SuggestionV4[] arrayOfDestinations = this.flightSearchFragmentDependencySource.getMultiDestSearchMapper().getArrayOfDestinations();
            Location arrivalLocation = flightSearchLeg.getArrivalLocation();
            SuggestionV4 suggestionV4AirportCodeToSuggestion2 = (arrivalLocation == null || (destinationId2 = arrivalLocation.getDestinationId()) == null) ? null : airportCodeToSuggestion(destinationId2);
            Intrinsics.m123812g(suggestionV4AirportCodeToSuggestion2);
            arrayOfDestinations[i14] = suggestionV4AirportCodeToSuggestion2;
            this.flightSearchFragmentDependencySource.getMultiDestSearchMapper().getArrayOfLocalDates()[i14] = flightSearchLeg.getDepartureDate();
            SuggestionV4[] arrayOfOrigins = this.flightSearchFragmentDependencySource.getMultiDestSearchMapper().getArrayOfOrigins();
            Location departureLocation = flightSearchLeg.getDepartureLocation();
            if (departureLocation != null && (destinationId = departureLocation.getDestinationId()) != null) {
                suggestionV4AirportCodeToSuggestion = airportCodeToSuggestion(destinationId);
            }
            Intrinsics.m123812g(suggestionV4AirportCodeToSuggestion);
            arrayOfOrigins[i14] = suggestionV4AirportCodeToSuggestion;
            i14++;
        }
        List<FlightSearchLeg> queryLegs2 = params.getQueryLegs();
        Intrinsics.m123812g(queryLegs2);
        List<FlightSearchLeg> list = queryLegs2.isEmpty() ? null : queryLegs2;
        if (list != null) {
            this.flightSearchFragmentDependencySource.getMultiDestSearchMapper().getCountOfOriginDestinationCards().onNext(Integer.valueOf(list.size()));
        }
    }

    public final void onDestroy() {
        getSearchViewModel().onDestroy();
    }

    @NotNull
    public final Function1<List<FlightsDetailsJourneySearchCriteriaQuery.FlightsSelectedJourneyDetail>, Unit> processFlightsRateDetailSearchContextFlightsDetailData(@NotNull final com.expedia.flights.search.params.FlightSearchParams params, @NotNull final FlightsRateDetailsMetaParams parsedRateDetailsMetaParams, final FlightsMetaParams parsedSearchMetaParams) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(parsedRateDetailsMetaParams, "parsedRateDetailsMetaParams");
        return new Function1() { // from class: com.expedia.shopping.flights.search.vm.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightSearchFragmentViewModel.processFlightsRateDetailSearchContextFlightsDetailData$lambda$14(this.f55034d, params, parsedRateDetailsMetaParams, parsedSearchMetaParams, (List) obj);
            }
        };
    }

    public final void processSearchParams(@NotNull com.expedia.flights.search.params.FlightSearchParams searchParams, FlightsRateDetailsMetaParams parsedRateDetailsMetaParams, FlightsMetaParams parsedSearchMetaParams) throws Throwable {
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        FlightSearchParams flightSearchParamsConvertToFormParams = convertToFormParams(searchParams);
        if (flightSearchParamsConvertToFormParams != null) {
            if (parsedRateDetailsMetaParams != null) {
                startSearchAndNavigateToRateDetails(flightSearchParamsConvertToFormParams, parsedRateDetailsMetaParams);
            } else {
                startSearchAndNavigateToResults(flightSearchParamsConvertToFormParams, parsedSearchMetaParams);
            }
        }
    }

    public final void setSearchParams(@NotNull String params, String rateDetailMetaParams, String searchMetaParams) throws Throwable {
        String journeyIdentifier;
        List<Pair<String, String>> queryParams;
        Intrinsics.checkNotNullParameter(params, "params");
        FlightsDataUtil.Companion companion = FlightsDataUtil.INSTANCE;
        com.expedia.flights.search.params.FlightSearchParams flightSearchParamsFromJSON = companion.getFlightSearchParamsFromJSON(params);
        if (flightSearchParamsFromJSON != null) {
            prepopulateSearchForm(flightSearchParamsFromJSON);
            FlightsRateDetailsMetaParams flightRateDetailMetaParamsFromJSON = companion.getFlightRateDetailMetaParamsFromJSON(rateDetailMetaParams);
            FlightsMetaParams flightSearchMetaParamsFromJSON = companion.getFlightSearchMetaParamsFromJSON(searchMetaParams);
            Object obj = null;
            if (flightSearchMetaParamsFromJSON != null && (queryParams = flightSearchMetaParamsFromJSON.getQueryParams()) != null) {
                Iterator<T> it = queryParams.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    Pair pair = (Pair) next;
                    if (Intrinsics.m123810e(pair.m122970e(), Codes.SEARCH_FORM_UNDERLAY) && Intrinsics.m123810e(pair.m122971f(), "false")) {
                        obj = next;
                        break;
                    }
                }
                obj = (Pair) obj;
            }
            this.shouldSkipSearchForm = obj != null;
            if (flightRateDetailMetaParamsFromJSON != null && (journeyIdentifier = flightRateDetailMetaParamsFromJSON.getJourneyIdentifier()) != null) {
                handlePathUsingJourneyContinuationId(flightSearchParamsFromJSON, journeyIdentifier, flightRateDetailMetaParamsFromJSON, flightSearchMetaParamsFromJSON);
                return;
            }
            if (flightSearchParamsFromJSON.getTripType() == FlightSearchParams.TripType.MULTI_DEST) {
                initMultiDestSearchMapper(flightSearchParamsFromJSON);
            }
            processSearchParams(flightSearchParamsFromJSON, flightRateDetailMetaParamsFromJSON, flightSearchMetaParamsFromJSON);
        }
    }

    public final void setShouldSkipSearchForm(boolean z14) {
        this.shouldSkipSearchForm = z14;
    }

    public final boolean shouldShowFlightsInfoSiteExperience() {
        return getShouldShowFlightsInfoSite();
    }

    public final void startFlightPerformanceTracker() {
        InterfaceC72640c0 interfaceC72640c0 = this.rumTrackerProvider;
        ScreenId screenId = ScreenId.FLIGHT_LAUNCH;
        interfaceC72640c0.trackEvent(new ViewInit(screenId.getId(), screenId.getId(), this.flightLaunchKeyComponents.getKeyComponentsIds(), null, 8, null));
    }
}
