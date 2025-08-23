package com.expedia.flights.results;

import com.expedia.bookings.androidcommon.navigation.TripsNavigationEventProducer;
import com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel;
import com.expedia.bookings.androidcommon.socialshare.NewGrowthViewModel;
import com.expedia.bookings.androidcommon.trips.TripsNavUtils;
import com.expedia.bookings.androidcommon.trips.TripsViewDataHandler;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.services.NonFatalLogger;
import com.expedia.bookings.survey.QualtricsSurvey;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.results.common.ListingActionFlowProvider;
import com.expedia.flights.results.flexSearch.domain.FlexSearchQueryProvider;
import com.expedia.flights.results.recyclerView.FlightsResultsAdapter;
import com.expedia.flights.results.sponsoredContent.FlightsSponsoredFlowProvider;
import com.expedia.flights.results.tracking.FlightsResultsTrackingProvider;
import com.expedia.flights.shared.dialogState.FlightsDialogStateProvider;
import com.expedia.flights.shared.navigation.FlightsNavigationSourceProviderFactory;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import com.expedia.flights.shared.viewModel.FlightViewModelFactory;
import e52.InterfaceC24057e1;
import k23.C38631d;
import mr3.InterfaceC53110b;
import p026ap.FlightsFlexibleDiscoverySearchQuery;
import tj0.InterfaceC72640c0;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class FlightResultsFragment_MembersInjector implements InterfaceC53110b<FlightResultsFragment> {
    private final InterfaceC83974a<ABTestEvaluator> abTestEvaluatorProvider;
    private final InterfaceC83974a<FlightsResultsAdapter> adapterProvider;
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<FlightsDialogStateProvider> dialogStateProvider;
    private final InterfaceC83974a<FlexSearchQueryProvider<FlightsFlexibleDiscoverySearchQuery>> flexSearchQueryProvider;
    private final InterfaceC83974a<InterfaceC24057e1> flightsLinkLauncherProvider;
    private final InterfaceC83974a<FlightsNavigationSourceProviderFactory> flightsNavigationSourceProviderFactoryProvider;
    private final InterfaceC83974a<FlightsResultsTrackingProvider> flightsResultsTrackingProvider;
    private final InterfaceC83974a<FlightsSponsoredFlowProvider> flightsSponsoredFlowProvider;
    private final InterfaceC83974a<GrowthShareViewModel> growthShareViewModelProvider;
    private final InterfaceC83974a<ListingActionFlowProvider> listingClickedSharedFlowProvider;
    private final InterfaceC83974a<NewGrowthViewModel> newGrowthViewModelProvider;
    private final InterfaceC83974a<NonFatalLogger> nonFatalLoggerProvider;
    private final InterfaceC83974a<C38631d> progressBarAnimatorProvider;
    private final InterfaceC83974a<QualtricsSurvey> qualtricsSurveyProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackerProvider;
    private final InterfaceC83974a<FlightsSharedViewModel> sharedViewModelProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<TripsNavUtils> tripsNavUtilsProvider;
    private final InterfaceC83974a<TripsNavigationEventProducer> tripsNavigationEventProducerProvider;
    private final InterfaceC83974a<TripsViewDataHandler> tripsViewDataHandlerProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;
    private final InterfaceC83974a<FlightViewModelFactory> viewModelFactoryProvider;

    public FlightResultsFragment_MembersInjector(InterfaceC83974a<FlightViewModelFactory> interfaceC83974a, InterfaceC83974a<FlightsResultsAdapter> interfaceC83974a2, InterfaceC83974a<C38631d> interfaceC83974a3, InterfaceC83974a<ABTestEvaluator> interfaceC83974a4, InterfaceC83974a<TnLEvaluator> interfaceC83974a5, InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a6, InterfaceC83974a<TripsViewDataHandler> interfaceC83974a7, InterfaceC83974a<TripsNavigationEventProducer> interfaceC83974a8, InterfaceC83974a<TripsNavUtils> interfaceC83974a9, InterfaceC83974a<FlightsDialogStateProvider> interfaceC83974a10, InterfaceC83974a<InterfaceC24057e1> interfaceC83974a11, InterfaceC83974a<FlightsResultsTrackingProvider> interfaceC83974a12, InterfaceC83974a<ListingActionFlowProvider> interfaceC83974a13, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a14, InterfaceC83974a<GrowthShareViewModel> interfaceC83974a15, InterfaceC83974a<NewGrowthViewModel> interfaceC83974a16, InterfaceC83974a<QualtricsSurvey> interfaceC83974a17, InterfaceC83974a<BuildConfigProvider> interfaceC83974a18, InterfaceC83974a<FlightsSponsoredFlowProvider> interfaceC83974a19, InterfaceC83974a<FlexSearchQueryProvider<FlightsFlexibleDiscoverySearchQuery>> interfaceC83974a20, InterfaceC83974a<NonFatalLogger> interfaceC83974a21, InterfaceC83974a<FlightsNavigationSourceProviderFactory> interfaceC83974a22, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a23) {
        this.viewModelFactoryProvider = interfaceC83974a;
        this.adapterProvider = interfaceC83974a2;
        this.progressBarAnimatorProvider = interfaceC83974a3;
        this.abTestEvaluatorProvider = interfaceC83974a4;
        this.tnLEvaluatorProvider = interfaceC83974a5;
        this.sharedViewModelProvider = interfaceC83974a6;
        this.tripsViewDataHandlerProvider = interfaceC83974a7;
        this.tripsNavigationEventProducerProvider = interfaceC83974a8;
        this.tripsNavUtilsProvider = interfaceC83974a9;
        this.dialogStateProvider = interfaceC83974a10;
        this.flightsLinkLauncherProvider = interfaceC83974a11;
        this.flightsResultsTrackingProvider = interfaceC83974a12;
        this.listingClickedSharedFlowProvider = interfaceC83974a13;
        this.userLoginStateChangeListenerProvider = interfaceC83974a14;
        this.growthShareViewModelProvider = interfaceC83974a15;
        this.newGrowthViewModelProvider = interfaceC83974a16;
        this.qualtricsSurveyProvider = interfaceC83974a17;
        this.buildConfigProvider = interfaceC83974a18;
        this.flightsSponsoredFlowProvider = interfaceC83974a19;
        this.flexSearchQueryProvider = interfaceC83974a20;
        this.nonFatalLoggerProvider = interfaceC83974a21;
        this.flightsNavigationSourceProviderFactoryProvider = interfaceC83974a22;
        this.rumTrackerProvider = interfaceC83974a23;
    }

    public static InterfaceC53110b<FlightResultsFragment> create(InterfaceC83974a<FlightViewModelFactory> interfaceC83974a, InterfaceC83974a<FlightsResultsAdapter> interfaceC83974a2, InterfaceC83974a<C38631d> interfaceC83974a3, InterfaceC83974a<ABTestEvaluator> interfaceC83974a4, InterfaceC83974a<TnLEvaluator> interfaceC83974a5, InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a6, InterfaceC83974a<TripsViewDataHandler> interfaceC83974a7, InterfaceC83974a<TripsNavigationEventProducer> interfaceC83974a8, InterfaceC83974a<TripsNavUtils> interfaceC83974a9, InterfaceC83974a<FlightsDialogStateProvider> interfaceC83974a10, InterfaceC83974a<InterfaceC24057e1> interfaceC83974a11, InterfaceC83974a<FlightsResultsTrackingProvider> interfaceC83974a12, InterfaceC83974a<ListingActionFlowProvider> interfaceC83974a13, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a14, InterfaceC83974a<GrowthShareViewModel> interfaceC83974a15, InterfaceC83974a<NewGrowthViewModel> interfaceC83974a16, InterfaceC83974a<QualtricsSurvey> interfaceC83974a17, InterfaceC83974a<BuildConfigProvider> interfaceC83974a18, InterfaceC83974a<FlightsSponsoredFlowProvider> interfaceC83974a19, InterfaceC83974a<FlexSearchQueryProvider<FlightsFlexibleDiscoverySearchQuery>> interfaceC83974a20, InterfaceC83974a<NonFatalLogger> interfaceC83974a21, InterfaceC83974a<FlightsNavigationSourceProviderFactory> interfaceC83974a22, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a23) {
        return new FlightResultsFragment_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16, interfaceC83974a17, interfaceC83974a18, interfaceC83974a19, interfaceC83974a20, interfaceC83974a21, interfaceC83974a22, interfaceC83974a23);
    }

    public static void injectAbTestEvaluator(FlightResultsFragment flightResultsFragment, ABTestEvaluator aBTestEvaluator) {
        flightResultsFragment.abTestEvaluator = aBTestEvaluator;
    }

    public static void injectAdapter(FlightResultsFragment flightResultsFragment, FlightsResultsAdapter flightsResultsAdapter) {
        flightResultsFragment.adapter = flightsResultsAdapter;
    }

    public static void injectBuildConfigProvider(FlightResultsFragment flightResultsFragment, BuildConfigProvider buildConfigProvider) {
        flightResultsFragment.buildConfigProvider = buildConfigProvider;
    }

    public static void injectDialogStateProvider(FlightResultsFragment flightResultsFragment, FlightsDialogStateProvider flightsDialogStateProvider) {
        flightResultsFragment.dialogStateProvider = flightsDialogStateProvider;
    }

    public static void injectFlexSearchQueryProvider(FlightResultsFragment flightResultsFragment, FlexSearchQueryProvider<FlightsFlexibleDiscoverySearchQuery> flexSearchQueryProvider) {
        flightResultsFragment.flexSearchQueryProvider = flexSearchQueryProvider;
    }

    public static void injectFlightsLinkLauncher(FlightResultsFragment flightResultsFragment, InterfaceC24057e1 interfaceC24057e1) {
        flightResultsFragment.flightsLinkLauncher = interfaceC24057e1;
    }

    public static void injectFlightsNavigationSourceProviderFactory(FlightResultsFragment flightResultsFragment, FlightsNavigationSourceProviderFactory flightsNavigationSourceProviderFactory) {
        flightResultsFragment.flightsNavigationSourceProviderFactory = flightsNavigationSourceProviderFactory;
    }

    public static void injectFlightsResultsTrackingProvider(FlightResultsFragment flightResultsFragment, FlightsResultsTrackingProvider flightsResultsTrackingProvider) {
        flightResultsFragment.flightsResultsTrackingProvider = flightsResultsTrackingProvider;
    }

    public static void injectFlightsSponsoredFlowProvider(FlightResultsFragment flightResultsFragment, FlightsSponsoredFlowProvider flightsSponsoredFlowProvider) {
        flightResultsFragment.flightsSponsoredFlowProvider = flightsSponsoredFlowProvider;
    }

    public static void injectGrowthShareViewModel(FlightResultsFragment flightResultsFragment, GrowthShareViewModel growthShareViewModel) {
        flightResultsFragment.growthShareViewModel = growthShareViewModel;
    }

    public static void injectListingClickedSharedFlow(FlightResultsFragment flightResultsFragment, ListingActionFlowProvider listingActionFlowProvider) {
        flightResultsFragment.listingClickedSharedFlow = listingActionFlowProvider;
    }

    public static void injectNewGrowthViewModel(FlightResultsFragment flightResultsFragment, NewGrowthViewModel newGrowthViewModel) {
        flightResultsFragment.newGrowthViewModel = newGrowthViewModel;
    }

    public static void injectNonFatalLogger(FlightResultsFragment flightResultsFragment, NonFatalLogger nonFatalLogger) {
        flightResultsFragment.nonFatalLogger = nonFatalLogger;
    }

    public static void injectProgressBarAnimator(FlightResultsFragment flightResultsFragment, C38631d c38631d) {
        flightResultsFragment.progressBarAnimator = c38631d;
    }

    public static void injectQualtricsSurvey(FlightResultsFragment flightResultsFragment, QualtricsSurvey qualtricsSurvey) {
        flightResultsFragment.qualtricsSurvey = qualtricsSurvey;
    }

    public static void injectRumTrackerProvider(FlightResultsFragment flightResultsFragment, InterfaceC72640c0 interfaceC72640c0) {
        flightResultsFragment.rumTrackerProvider = interfaceC72640c0;
    }

    public static void injectSharedViewModel(FlightResultsFragment flightResultsFragment, FlightsSharedViewModel flightsSharedViewModel) {
        flightResultsFragment.sharedViewModel = flightsSharedViewModel;
    }

    public static void injectTnLEvaluator(FlightResultsFragment flightResultsFragment, TnLEvaluator tnLEvaluator) {
        flightResultsFragment.tnLEvaluator = tnLEvaluator;
    }

    public static void injectTripsNavUtils(FlightResultsFragment flightResultsFragment, TripsNavUtils tripsNavUtils) {
        flightResultsFragment.tripsNavUtils = tripsNavUtils;
    }

    public static void injectTripsNavigationEventProducer(FlightResultsFragment flightResultsFragment, TripsNavigationEventProducer tripsNavigationEventProducer) {
        flightResultsFragment.tripsNavigationEventProducer = tripsNavigationEventProducer;
    }

    public static void injectTripsViewDataHandler(FlightResultsFragment flightResultsFragment, TripsViewDataHandler tripsViewDataHandler) {
        flightResultsFragment.tripsViewDataHandler = tripsViewDataHandler;
    }

    public static void injectUserLoginStateChangeListener(FlightResultsFragment flightResultsFragment, UserLoginStateChangeListener userLoginStateChangeListener) {
        flightResultsFragment.userLoginStateChangeListener = userLoginStateChangeListener;
    }

    public static void injectViewModelFactory(FlightResultsFragment flightResultsFragment, FlightViewModelFactory flightViewModelFactory) {
        flightResultsFragment.viewModelFactory = flightViewModelFactory;
    }

    public void injectMembers(FlightResultsFragment flightResultsFragment) {
        injectViewModelFactory(flightResultsFragment, this.viewModelFactoryProvider.get());
        injectAdapter(flightResultsFragment, this.adapterProvider.get());
        injectProgressBarAnimator(flightResultsFragment, this.progressBarAnimatorProvider.get());
        injectAbTestEvaluator(flightResultsFragment, this.abTestEvaluatorProvider.get());
        injectTnLEvaluator(flightResultsFragment, this.tnLEvaluatorProvider.get());
        injectSharedViewModel(flightResultsFragment, this.sharedViewModelProvider.get());
        injectTripsViewDataHandler(flightResultsFragment, this.tripsViewDataHandlerProvider.get());
        injectTripsNavigationEventProducer(flightResultsFragment, this.tripsNavigationEventProducerProvider.get());
        injectTripsNavUtils(flightResultsFragment, this.tripsNavUtilsProvider.get());
        injectDialogStateProvider(flightResultsFragment, this.dialogStateProvider.get());
        injectFlightsLinkLauncher(flightResultsFragment, this.flightsLinkLauncherProvider.get());
        injectFlightsResultsTrackingProvider(flightResultsFragment, this.flightsResultsTrackingProvider.get());
        injectListingClickedSharedFlow(flightResultsFragment, this.listingClickedSharedFlowProvider.get());
        injectUserLoginStateChangeListener(flightResultsFragment, this.userLoginStateChangeListenerProvider.get());
        injectGrowthShareViewModel(flightResultsFragment, this.growthShareViewModelProvider.get());
        injectNewGrowthViewModel(flightResultsFragment, this.newGrowthViewModelProvider.get());
        injectQualtricsSurvey(flightResultsFragment, this.qualtricsSurveyProvider.get());
        injectBuildConfigProvider(flightResultsFragment, this.buildConfigProvider.get());
        injectFlightsSponsoredFlowProvider(flightResultsFragment, this.flightsSponsoredFlowProvider.get());
        injectFlexSearchQueryProvider(flightResultsFragment, this.flexSearchQueryProvider.get());
        injectNonFatalLogger(flightResultsFragment, this.nonFatalLoggerProvider.get());
        injectFlightsNavigationSourceProviderFactory(flightResultsFragment, this.flightsNavigationSourceProviderFactoryProvider.get());
        injectRumTrackerProvider(flightResultsFragment, this.rumTrackerProvider.get());
    }
}
