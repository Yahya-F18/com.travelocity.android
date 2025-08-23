package com.expedia.flights.rateDetails;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.android.design.component.dialog.helper.UDSDialogHelper;
import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.androidcommon.utils.chromestab.ChromeTabsHelper;
import com.expedia.bookings.androidcommon.utils.fetchresource.FetchResources;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.survey.QualtricsSurvey;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.rateDetails.brandPolicies.BrandPoliciesData;
import com.expedia.flights.rateDetails.cutomerNotificationBanner.CustomerNotificationBannerVM;
import com.expedia.flights.rateDetails.detailsView.ChangeFlightManager;
import com.expedia.flights.rateDetails.messagingcard.FlightsRateDetailsMessagingCardsVM;
import com.expedia.flights.rateDetails.messagingcard.tracking.FlightsMessagingCardTracking;
import com.expedia.flights.rateDetails.performance.FlightRateDetailsKeyComponents;
import com.expedia.flights.rateDetails.priceSummary.FlightsRateDetailsBottomPriceSummaryManager;
import com.expedia.flights.rateDetails.tracking.FlightRateDetailsStepIndicatorTracking;
import com.expedia.flights.rateDetails.tracking.FlightsRateDetailsTracking;
import com.expedia.flights.shared.accessibility.AccessibilityProvider;
import com.expedia.flights.shared.customerNotifications.tracking.CustomerNotificationTracking;
import com.expedia.flights.shared.dialogState.FlightsDialogStateProvider;
import com.expedia.flights.shared.navigation.FlightsNavigationSourceProviderFactory;
import com.expedia.flights.shared.viewModel.FlightViewModelFactory;
import e52.InterfaceC24057e1;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import mr3.InterfaceC53110b;
import p415lq.FlightsPlacard;
import tj0.InterfaceC72640c0;
import vt3.C78332b;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class FlightsRateDetailsFragment_MembersInjector implements InterfaceC53110b<FlightsRateDetailsFragment> {
    private final InterfaceC83974a<AccessibilityProvider> accessibilityProvider;
    private final InterfaceC83974a<BrandNameSource> brandNameSourceProvider;
    private final InterfaceC83974a<C78332b<BrandPoliciesData>> brandPoliciesDataSubjectProvider;
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<ChangeFlightManager> changeFlightManagerProvider;
    private final InterfaceC83974a<Function1<String, ChromeTabsHelper>> chromeTabsHelperProvider;
    private final InterfaceC83974a<CustomerNotificationBannerVM> customerNotificationBannerVMProvider;
    private final InterfaceC83974a<CustomerNotificationTracking> customerNotificationTrackingProvider;
    private final InterfaceC83974a<FlightsDialogStateProvider> dialogStateProvider;
    private final InterfaceC83974a<FetchResources> fetchResourcesProvider;
    private final InterfaceC83974a<FlightRateDetailsKeyComponents> flightRateDetailsKeyComponentsProvider;
    private final InterfaceC83974a<C78332b<List<FlightsPlacard>>> flightsBannerSubjectProvider;
    private final InterfaceC83974a<InterfaceC24057e1> flightsLinkLauncherImplProvider;
    private final InterfaceC83974a<FlightsNavigationSourceProviderFactory> flightsNavigationSourceProviderFactoryProvider;
    private final InterfaceC83974a<FlightsRateDetailsBottomPriceSummaryManager> flightsRateDetailsBottomPriceSummaryManagerProvider;
    private final InterfaceC83974a<C78332b<FlightsPlacard>> freeCancellationCardSubjectProvider;
    private final InterfaceC83974a<GrowthShareViewModel> growthShareViewModelProvider;
    private final InterfaceC83974a<FlightsMessagingCardTracking> messagingCardTrackingProvider;
    private final InterfaceC83974a<FlightsRateDetailsMessagingCardsVM> messagingCardsVMProvider;
    private final InterfaceC83974a<NamedDrawableFinder> namedDrawableFinderProvider;
    private final InterfaceC83974a<RemoteLogger> p0Provider;
    private final InterfaceC83974a<UISPrimeData.PageIdentity> pageIdentityProvider;
    private final InterfaceC83974a<PageUsableData> pageUsableDataProvider;
    private final InterfaceC83974a<QualtricsSurvey> qualtricsSurveyProvider;
    private final InterfaceC83974a<FlightsRateDetailsTracking> rateDetailsTrackingProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackerProvider;
    private final InterfaceC83974a<SignInLauncher> signInLauncherProvider;
    private final InterfaceC83974a<C78332b<Pair<String, String>>> splitTicketMessagingCardDataSubjectProvider;
    private final InterfaceC83974a<FlightRateDetailsStepIndicatorTracking> stepIndicatorTrackingProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<UDSDialogHelper> udsDialogHelperProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;
    private final InterfaceC83974a<UserState> userStateProvider;
    private final InterfaceC83974a<FlightViewModelFactory> viewModelFactoryProvider;

    public FlightsRateDetailsFragment_MembersInjector(InterfaceC83974a<PageUsableData> interfaceC83974a, InterfaceC83974a<QualtricsSurvey> interfaceC83974a2, InterfaceC83974a<BuildConfigProvider> interfaceC83974a3, InterfaceC83974a<UserState> interfaceC83974a4, InterfaceC83974a<FlightsRateDetailsTracking> interfaceC83974a5, InterfaceC83974a<FlightRateDetailsStepIndicatorTracking> interfaceC83974a6, InterfaceC83974a<NamedDrawableFinder> interfaceC83974a7, InterfaceC83974a<FetchResources> interfaceC83974a8, InterfaceC83974a<InterfaceC24057e1> interfaceC83974a9, InterfaceC83974a<FlightsDialogStateProvider> interfaceC83974a10, InterfaceC83974a<BrandNameSource> interfaceC83974a11, InterfaceC83974a<GrowthShareViewModel> interfaceC83974a12, InterfaceC83974a<C78332b<List<FlightsPlacard>>> interfaceC83974a13, InterfaceC83974a<SignInLauncher> interfaceC83974a14, InterfaceC83974a<FlightsRateDetailsMessagingCardsVM> interfaceC83974a15, InterfaceC83974a<FlightsMessagingCardTracking> interfaceC83974a16, InterfaceC83974a<FlightViewModelFactory> interfaceC83974a17, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a18, InterfaceC83974a<TnLEvaluator> interfaceC83974a19, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a20, InterfaceC83974a<FlightRateDetailsKeyComponents> interfaceC83974a21, InterfaceC83974a<FlightsNavigationSourceProviderFactory> interfaceC83974a22, InterfaceC83974a<CustomerNotificationBannerVM> interfaceC83974a23, InterfaceC83974a<Function1<String, ChromeTabsHelper>> interfaceC83974a24, InterfaceC83974a<CustomerNotificationTracking> interfaceC83974a25, InterfaceC83974a<UISPrimeData.PageIdentity> interfaceC83974a26, InterfaceC83974a<C78332b<FlightsPlacard>> interfaceC83974a27, InterfaceC83974a<FlightsRateDetailsBottomPriceSummaryManager> interfaceC83974a28, InterfaceC83974a<AccessibilityProvider> interfaceC83974a29, InterfaceC83974a<C78332b<BrandPoliciesData>> interfaceC83974a30, InterfaceC83974a<C78332b<Pair<String, String>>> interfaceC83974a31, InterfaceC83974a<ChangeFlightManager> interfaceC83974a32, InterfaceC83974a<UDSDialogHelper> interfaceC83974a33, InterfaceC83974a<RemoteLogger> interfaceC83974a34) {
        this.pageUsableDataProvider = interfaceC83974a;
        this.qualtricsSurveyProvider = interfaceC83974a2;
        this.buildConfigProvider = interfaceC83974a3;
        this.userStateProvider = interfaceC83974a4;
        this.rateDetailsTrackingProvider = interfaceC83974a5;
        this.stepIndicatorTrackingProvider = interfaceC83974a6;
        this.namedDrawableFinderProvider = interfaceC83974a7;
        this.fetchResourcesProvider = interfaceC83974a8;
        this.flightsLinkLauncherImplProvider = interfaceC83974a9;
        this.dialogStateProvider = interfaceC83974a10;
        this.brandNameSourceProvider = interfaceC83974a11;
        this.growthShareViewModelProvider = interfaceC83974a12;
        this.flightsBannerSubjectProvider = interfaceC83974a13;
        this.signInLauncherProvider = interfaceC83974a14;
        this.messagingCardsVMProvider = interfaceC83974a15;
        this.messagingCardTrackingProvider = interfaceC83974a16;
        this.viewModelFactoryProvider = interfaceC83974a17;
        this.rumTrackerProvider = interfaceC83974a18;
        this.tnLEvaluatorProvider = interfaceC83974a19;
        this.userLoginStateChangeListenerProvider = interfaceC83974a20;
        this.flightRateDetailsKeyComponentsProvider = interfaceC83974a21;
        this.flightsNavigationSourceProviderFactoryProvider = interfaceC83974a22;
        this.customerNotificationBannerVMProvider = interfaceC83974a23;
        this.chromeTabsHelperProvider = interfaceC83974a24;
        this.customerNotificationTrackingProvider = interfaceC83974a25;
        this.pageIdentityProvider = interfaceC83974a26;
        this.freeCancellationCardSubjectProvider = interfaceC83974a27;
        this.flightsRateDetailsBottomPriceSummaryManagerProvider = interfaceC83974a28;
        this.accessibilityProvider = interfaceC83974a29;
        this.brandPoliciesDataSubjectProvider = interfaceC83974a30;
        this.splitTicketMessagingCardDataSubjectProvider = interfaceC83974a31;
        this.changeFlightManagerProvider = interfaceC83974a32;
        this.udsDialogHelperProvider = interfaceC83974a33;
        this.p0Provider = interfaceC83974a34;
    }

    public static InterfaceC53110b<FlightsRateDetailsFragment> create(InterfaceC83974a<PageUsableData> interfaceC83974a, InterfaceC83974a<QualtricsSurvey> interfaceC83974a2, InterfaceC83974a<BuildConfigProvider> interfaceC83974a3, InterfaceC83974a<UserState> interfaceC83974a4, InterfaceC83974a<FlightsRateDetailsTracking> interfaceC83974a5, InterfaceC83974a<FlightRateDetailsStepIndicatorTracking> interfaceC83974a6, InterfaceC83974a<NamedDrawableFinder> interfaceC83974a7, InterfaceC83974a<FetchResources> interfaceC83974a8, InterfaceC83974a<InterfaceC24057e1> interfaceC83974a9, InterfaceC83974a<FlightsDialogStateProvider> interfaceC83974a10, InterfaceC83974a<BrandNameSource> interfaceC83974a11, InterfaceC83974a<GrowthShareViewModel> interfaceC83974a12, InterfaceC83974a<C78332b<List<FlightsPlacard>>> interfaceC83974a13, InterfaceC83974a<SignInLauncher> interfaceC83974a14, InterfaceC83974a<FlightsRateDetailsMessagingCardsVM> interfaceC83974a15, InterfaceC83974a<FlightsMessagingCardTracking> interfaceC83974a16, InterfaceC83974a<FlightViewModelFactory> interfaceC83974a17, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a18, InterfaceC83974a<TnLEvaluator> interfaceC83974a19, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a20, InterfaceC83974a<FlightRateDetailsKeyComponents> interfaceC83974a21, InterfaceC83974a<FlightsNavigationSourceProviderFactory> interfaceC83974a22, InterfaceC83974a<CustomerNotificationBannerVM> interfaceC83974a23, InterfaceC83974a<Function1<String, ChromeTabsHelper>> interfaceC83974a24, InterfaceC83974a<CustomerNotificationTracking> interfaceC83974a25, InterfaceC83974a<UISPrimeData.PageIdentity> interfaceC83974a26, InterfaceC83974a<C78332b<FlightsPlacard>> interfaceC83974a27, InterfaceC83974a<FlightsRateDetailsBottomPriceSummaryManager> interfaceC83974a28, InterfaceC83974a<AccessibilityProvider> interfaceC83974a29, InterfaceC83974a<C78332b<BrandPoliciesData>> interfaceC83974a30, InterfaceC83974a<C78332b<Pair<String, String>>> interfaceC83974a31, InterfaceC83974a<ChangeFlightManager> interfaceC83974a32, InterfaceC83974a<UDSDialogHelper> interfaceC83974a33, InterfaceC83974a<RemoteLogger> interfaceC83974a34) {
        return new FlightsRateDetailsFragment_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16, interfaceC83974a17, interfaceC83974a18, interfaceC83974a19, interfaceC83974a20, interfaceC83974a21, interfaceC83974a22, interfaceC83974a23, interfaceC83974a24, interfaceC83974a25, interfaceC83974a26, interfaceC83974a27, interfaceC83974a28, interfaceC83974a29, interfaceC83974a30, interfaceC83974a31, interfaceC83974a32, interfaceC83974a33, interfaceC83974a34);
    }

    public static void injectAccessibilityProvider(FlightsRateDetailsFragment flightsRateDetailsFragment, AccessibilityProvider accessibilityProvider) {
        flightsRateDetailsFragment.accessibilityProvider = accessibilityProvider;
    }

    public static void injectBrandNameSource(FlightsRateDetailsFragment flightsRateDetailsFragment, BrandNameSource brandNameSource) {
        flightsRateDetailsFragment.brandNameSource = brandNameSource;
    }

    public static void injectBrandPoliciesDataSubject(FlightsRateDetailsFragment flightsRateDetailsFragment, C78332b<BrandPoliciesData> c78332b) {
        flightsRateDetailsFragment.brandPoliciesDataSubject = c78332b;
    }

    public static void injectBuildConfigProvider(FlightsRateDetailsFragment flightsRateDetailsFragment, BuildConfigProvider buildConfigProvider) {
        flightsRateDetailsFragment.buildConfigProvider = buildConfigProvider;
    }

    public static void injectChangeFlightManager(FlightsRateDetailsFragment flightsRateDetailsFragment, ChangeFlightManager changeFlightManager) {
        flightsRateDetailsFragment.changeFlightManager = changeFlightManager;
    }

    public static void injectChromeTabsHelper(FlightsRateDetailsFragment flightsRateDetailsFragment, Function1<String, ChromeTabsHelper> function1) {
        flightsRateDetailsFragment.chromeTabsHelper = function1;
    }

    public static void injectCustomerNotificationBannerVM(FlightsRateDetailsFragment flightsRateDetailsFragment, CustomerNotificationBannerVM customerNotificationBannerVM) {
        flightsRateDetailsFragment.customerNotificationBannerVM = customerNotificationBannerVM;
    }

    public static void injectCustomerNotificationTracking(FlightsRateDetailsFragment flightsRateDetailsFragment, CustomerNotificationTracking customerNotificationTracking) {
        flightsRateDetailsFragment.customerNotificationTracking = customerNotificationTracking;
    }

    public static void injectDialogStateProvider(FlightsRateDetailsFragment flightsRateDetailsFragment, FlightsDialogStateProvider flightsDialogStateProvider) {
        flightsRateDetailsFragment.dialogStateProvider = flightsDialogStateProvider;
    }

    public static void injectFetchResources(FlightsRateDetailsFragment flightsRateDetailsFragment, FetchResources fetchResources) {
        flightsRateDetailsFragment.fetchResources = fetchResources;
    }

    public static void injectFlightRateDetailsKeyComponents(FlightsRateDetailsFragment flightsRateDetailsFragment, FlightRateDetailsKeyComponents flightRateDetailsKeyComponents) {
        flightsRateDetailsFragment.flightRateDetailsKeyComponents = flightRateDetailsKeyComponents;
    }

    public static void injectFlightsBannerSubject(FlightsRateDetailsFragment flightsRateDetailsFragment, C78332b<List<FlightsPlacard>> c78332b) {
        flightsRateDetailsFragment.flightsBannerSubject = c78332b;
    }

    public static void injectFlightsLinkLauncherImpl(FlightsRateDetailsFragment flightsRateDetailsFragment, InterfaceC24057e1 interfaceC24057e1) {
        flightsRateDetailsFragment.flightsLinkLauncherImpl = interfaceC24057e1;
    }

    public static void injectFlightsNavigationSourceProviderFactory(FlightsRateDetailsFragment flightsRateDetailsFragment, FlightsNavigationSourceProviderFactory flightsNavigationSourceProviderFactory) {
        flightsRateDetailsFragment.flightsNavigationSourceProviderFactory = flightsNavigationSourceProviderFactory;
    }

    public static void injectFlightsRateDetailsBottomPriceSummaryManager(FlightsRateDetailsFragment flightsRateDetailsFragment, FlightsRateDetailsBottomPriceSummaryManager flightsRateDetailsBottomPriceSummaryManager) {
        flightsRateDetailsFragment.flightsRateDetailsBottomPriceSummaryManager = flightsRateDetailsBottomPriceSummaryManager;
    }

    public static void injectFreeCancellationCardSubject(FlightsRateDetailsFragment flightsRateDetailsFragment, C78332b<FlightsPlacard> c78332b) {
        flightsRateDetailsFragment.freeCancellationCardSubject = c78332b;
    }

    public static void injectGrowthShareViewModel(FlightsRateDetailsFragment flightsRateDetailsFragment, GrowthShareViewModel growthShareViewModel) {
        flightsRateDetailsFragment.growthShareViewModel = growthShareViewModel;
    }

    public static void injectMessagingCardTracking(FlightsRateDetailsFragment flightsRateDetailsFragment, FlightsMessagingCardTracking flightsMessagingCardTracking) {
        flightsRateDetailsFragment.messagingCardTracking = flightsMessagingCardTracking;
    }

    public static void injectMessagingCardsVM(FlightsRateDetailsFragment flightsRateDetailsFragment, FlightsRateDetailsMessagingCardsVM flightsRateDetailsMessagingCardsVM) {
        flightsRateDetailsFragment.messagingCardsVM = flightsRateDetailsMessagingCardsVM;
    }

    public static void injectNamedDrawableFinder(FlightsRateDetailsFragment flightsRateDetailsFragment, NamedDrawableFinder namedDrawableFinder) {
        flightsRateDetailsFragment.namedDrawableFinder = namedDrawableFinder;
    }

    public static void injectPageIdentity(FlightsRateDetailsFragment flightsRateDetailsFragment, UISPrimeData.PageIdentity pageIdentity) {
        flightsRateDetailsFragment.pageIdentity = pageIdentity;
    }

    public static void injectPageUsableData(FlightsRateDetailsFragment flightsRateDetailsFragment, PageUsableData pageUsableData) {
        flightsRateDetailsFragment.pageUsableData = pageUsableData;
    }

    public static void injectQualtricsSurvey(FlightsRateDetailsFragment flightsRateDetailsFragment, QualtricsSurvey qualtricsSurvey) {
        flightsRateDetailsFragment.qualtricsSurvey = qualtricsSurvey;
    }

    public static void injectRateDetailsTracking(FlightsRateDetailsFragment flightsRateDetailsFragment, FlightsRateDetailsTracking flightsRateDetailsTracking) {
        flightsRateDetailsFragment.rateDetailsTracking = flightsRateDetailsTracking;
    }

    public static void injectRumTrackerProvider(FlightsRateDetailsFragment flightsRateDetailsFragment, InterfaceC72640c0 interfaceC72640c0) {
        flightsRateDetailsFragment.rumTrackerProvider = interfaceC72640c0;
    }

    public static void injectSetRemoteLogger(FlightsRateDetailsFragment flightsRateDetailsFragment, RemoteLogger remoteLogger) {
        flightsRateDetailsFragment.setRemoteLogger(remoteLogger);
    }

    public static void injectSignInLauncher(FlightsRateDetailsFragment flightsRateDetailsFragment, SignInLauncher signInLauncher) {
        flightsRateDetailsFragment.signInLauncher = signInLauncher;
    }

    public static void injectSplitTicketMessagingCardDataSubject(FlightsRateDetailsFragment flightsRateDetailsFragment, C78332b<Pair<String, String>> c78332b) {
        flightsRateDetailsFragment.splitTicketMessagingCardDataSubject = c78332b;
    }

    public static void injectStepIndicatorTracking(FlightsRateDetailsFragment flightsRateDetailsFragment, FlightRateDetailsStepIndicatorTracking flightRateDetailsStepIndicatorTracking) {
        flightsRateDetailsFragment.stepIndicatorTracking = flightRateDetailsStepIndicatorTracking;
    }

    public static void injectTnLEvaluator(FlightsRateDetailsFragment flightsRateDetailsFragment, TnLEvaluator tnLEvaluator) {
        flightsRateDetailsFragment.tnLEvaluator = tnLEvaluator;
    }

    public static void injectUdsDialogHelper(FlightsRateDetailsFragment flightsRateDetailsFragment, UDSDialogHelper uDSDialogHelper) {
        flightsRateDetailsFragment.udsDialogHelper = uDSDialogHelper;
    }

    public static void injectUserLoginStateChangeListener(FlightsRateDetailsFragment flightsRateDetailsFragment, UserLoginStateChangeListener userLoginStateChangeListener) {
        flightsRateDetailsFragment.userLoginStateChangeListener = userLoginStateChangeListener;
    }

    public static void injectUserState(FlightsRateDetailsFragment flightsRateDetailsFragment, UserState userState) {
        flightsRateDetailsFragment.userState = userState;
    }

    public static void injectViewModelFactory(FlightsRateDetailsFragment flightsRateDetailsFragment, FlightViewModelFactory flightViewModelFactory) {
        flightsRateDetailsFragment.viewModelFactory = flightViewModelFactory;
    }

    public void injectMembers(FlightsRateDetailsFragment flightsRateDetailsFragment) {
        injectPageUsableData(flightsRateDetailsFragment, this.pageUsableDataProvider.get());
        injectQualtricsSurvey(flightsRateDetailsFragment, this.qualtricsSurveyProvider.get());
        injectBuildConfigProvider(flightsRateDetailsFragment, this.buildConfigProvider.get());
        injectUserState(flightsRateDetailsFragment, this.userStateProvider.get());
        injectRateDetailsTracking(flightsRateDetailsFragment, this.rateDetailsTrackingProvider.get());
        injectStepIndicatorTracking(flightsRateDetailsFragment, this.stepIndicatorTrackingProvider.get());
        injectNamedDrawableFinder(flightsRateDetailsFragment, this.namedDrawableFinderProvider.get());
        injectFetchResources(flightsRateDetailsFragment, this.fetchResourcesProvider.get());
        injectFlightsLinkLauncherImpl(flightsRateDetailsFragment, this.flightsLinkLauncherImplProvider.get());
        injectDialogStateProvider(flightsRateDetailsFragment, this.dialogStateProvider.get());
        injectBrandNameSource(flightsRateDetailsFragment, this.brandNameSourceProvider.get());
        injectGrowthShareViewModel(flightsRateDetailsFragment, this.growthShareViewModelProvider.get());
        injectFlightsBannerSubject(flightsRateDetailsFragment, this.flightsBannerSubjectProvider.get());
        injectSignInLauncher(flightsRateDetailsFragment, this.signInLauncherProvider.get());
        injectMessagingCardsVM(flightsRateDetailsFragment, this.messagingCardsVMProvider.get());
        injectMessagingCardTracking(flightsRateDetailsFragment, this.messagingCardTrackingProvider.get());
        injectViewModelFactory(flightsRateDetailsFragment, this.viewModelFactoryProvider.get());
        injectRumTrackerProvider(flightsRateDetailsFragment, this.rumTrackerProvider.get());
        injectTnLEvaluator(flightsRateDetailsFragment, this.tnLEvaluatorProvider.get());
        injectUserLoginStateChangeListener(flightsRateDetailsFragment, this.userLoginStateChangeListenerProvider.get());
        injectFlightRateDetailsKeyComponents(flightsRateDetailsFragment, this.flightRateDetailsKeyComponentsProvider.get());
        injectFlightsNavigationSourceProviderFactory(flightsRateDetailsFragment, this.flightsNavigationSourceProviderFactoryProvider.get());
        injectCustomerNotificationBannerVM(flightsRateDetailsFragment, this.customerNotificationBannerVMProvider.get());
        injectChromeTabsHelper(flightsRateDetailsFragment, this.chromeTabsHelperProvider.get());
        injectCustomerNotificationTracking(flightsRateDetailsFragment, this.customerNotificationTrackingProvider.get());
        injectPageIdentity(flightsRateDetailsFragment, this.pageIdentityProvider.get());
        injectFreeCancellationCardSubject(flightsRateDetailsFragment, this.freeCancellationCardSubjectProvider.get());
        injectFlightsRateDetailsBottomPriceSummaryManager(flightsRateDetailsFragment, this.flightsRateDetailsBottomPriceSummaryManagerProvider.get());
        injectAccessibilityProvider(flightsRateDetailsFragment, this.accessibilityProvider.get());
        injectBrandPoliciesDataSubject(flightsRateDetailsFragment, this.brandPoliciesDataSubjectProvider.get());
        injectSplitTicketMessagingCardDataSubject(flightsRateDetailsFragment, this.splitTicketMessagingCardDataSubjectProvider.get());
        injectChangeFlightManager(flightsRateDetailsFragment, this.changeFlightManagerProvider.get());
        injectUdsDialogHelper(flightsRateDetailsFragment, this.udsDialogHelperProvider.get());
        injectSetRemoteLogger(flightsRateDetailsFragment, this.p0Provider.get());
    }
}
