package com.expedia.packages.udp;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.android.design.component.dialog.helper.UDSDialogHelper;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.bookings.androidcommon.utils.chromestab.ChromeTabsHelper;
import com.expedia.bookings.androidcommon.viewmodel.ViewModelFactory;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.survey.QualtricsSurvey;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.rateDetails.cutomerNotificationBanner.CustomerNotificationBannerVM;
import com.expedia.flights.rateDetails.messagingcard.FlightsRateDetailsMessagingCardsVM;
import com.expedia.flights.rateDetails.messagingcard.tracking.FlightsMessagingCardTracking;
import com.expedia.flights.shared.customerNotifications.tracking.CustomerNotificationTracking;
import com.expedia.packages.common.udp.handler.flight.FlightCardInterInteractionHandler;
import com.expedia.packages.shared.PackagesNavigationSource;
import com.expedia.packages.shared.PackagesSharedViewModel;
import com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewModel;
import e52.InterfaceC24057e1;
import gi1.C30152b;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import mi1.C52283k;
import mr3.InterfaceC53109a;
import mr3.InterfaceC53110b;
import oh1.C57500h;
import p415lq.FlightsPlacard;
import vh1.C77779b;
import vi1.C77827b;
import vt3.C78332b;
import xt3.InterfaceC83974a;
import yr3.C86006b;
import zh1.C87361s;
import zi1.C87473u;

/* loaded from: classes6.dex */
public final class PackagesUDPFragment_MembersInjector implements InterfaceC53110b<PackagesUDPFragment> {
    private final InterfaceC83974a<ABTestEvaluator> abTestEvaluatorProvider;
    private final InterfaceC83974a<PackagesUDPBottomPriceSummaryWidgetViewModel> bottomPriceSummaryWidgetViewModelProvider;
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<Function1<String, ChromeTabsHelper>> chromeTabsHelperProvider;
    private final InterfaceC83974a<PackageUDPContainerViewModel> containerViewModelProvider;
    private final InterfaceC83974a<CustomerNotificationBannerVM> customerNotificationBannerVMProvider;
    private final InterfaceC83974a<CustomerNotificationTracking> customerNotificationTrackingProvider;
    private final InterfaceC83974a<C77779b> faqVMFactoryProvider;
    private final InterfaceC83974a<FlightCardInterInteractionHandler> flightCardInterInteractionHandlerProvider;
    private final InterfaceC83974a<InterfaceC24057e1> flightsLinkLauncherImplProvider;
    private final InterfaceC83974a<C78332b<FlightsPlacard>> freeCancellationCardSubjectProvider;
    private final InterfaceC83974a<C57500h> lxCarouselViewModelFactoryProvider;
    private final InterfaceC83974a<C87361s> lxGalleryVMFactoryProvider;
    private final InterfaceC83974a<C30152b> lxOfferViewModelFactoryProvider;
    private final InterfaceC83974a<C52283k> lxOverviewVMFactoryProvider;
    private final InterfaceC83974a<C77827b> lxReviewsVMFactoryProvider;
    private final InterfaceC83974a<C87473u> lxStaticDetailsVMFactoryProvider;
    private final InterfaceC83974a<FlightsMessagingCardTracking> messagingCardTrackingProvider;
    private final InterfaceC83974a<FlightsRateDetailsMessagingCardsVM> messagingCardsVMProvider;
    private final InterfaceC83974a<NamedDrawableFinder> namedDrawableFinderProvider;
    private final InterfaceC83974a<PackagesNavigationSource> navigationSourceProvider;
    private final InterfaceC83974a<UISPrimeData.PageIdentity> pageIdentityProvider;
    private final InterfaceC83974a<PackagesSharedViewModel> sharedViewModelProvider;
    private final InterfaceC83974a<SignInLauncher> signInLauncherProvider;
    private final InterfaceC83974a<C78332b<Pair<String, String>>> splitTicketMessagingCardDataSubjectProvider;
    private final InterfaceC83974a<QualtricsSurvey> surveyProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<UDSDialogHelper> udsDialogHelperProvider;
    private final InterfaceC83974a<UserState> userStateProvider;
    private final InterfaceC83974a<ViewModelFactory> viewModelFactoryProvider;
    private final InterfaceC83974a<PackagesUDPFragmentViewModel> viewModelProvider;

    public PackagesUDPFragment_MembersInjector(InterfaceC83974a<ViewModelFactory> interfaceC83974a, InterfaceC83974a<PackageUDPContainerViewModel> interfaceC83974a2, InterfaceC83974a<PackagesUDPFragmentViewModel> interfaceC83974a3, InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a4, InterfaceC83974a<UDSDialogHelper> interfaceC83974a5, InterfaceC83974a<ABTestEvaluator> interfaceC83974a6, InterfaceC83974a<SignInLauncher> interfaceC83974a7, InterfaceC83974a<TnLEvaluator> interfaceC83974a8, InterfaceC83974a<QualtricsSurvey> interfaceC83974a9, InterfaceC83974a<BuildConfigProvider> interfaceC83974a10, InterfaceC83974a<UserState> interfaceC83974a11, InterfaceC83974a<PackagesNavigationSource> interfaceC83974a12, InterfaceC83974a<FlightCardInterInteractionHandler> interfaceC83974a13, InterfaceC83974a<InterfaceC24057e1> interfaceC83974a14, InterfaceC83974a<C57500h> interfaceC83974a15, InterfaceC83974a<FlightsRateDetailsMessagingCardsVM> interfaceC83974a16, InterfaceC83974a<NamedDrawableFinder> interfaceC83974a17, InterfaceC83974a<FlightsMessagingCardTracking> interfaceC83974a18, InterfaceC83974a<CustomerNotificationBannerVM> interfaceC83974a19, InterfaceC83974a<Function1<String, ChromeTabsHelper>> interfaceC83974a20, InterfaceC83974a<CustomerNotificationTracking> interfaceC83974a21, InterfaceC83974a<UISPrimeData.PageIdentity> interfaceC83974a22, InterfaceC83974a<C78332b<FlightsPlacard>> interfaceC83974a23, InterfaceC83974a<C78332b<Pair<String, String>>> interfaceC83974a24, InterfaceC83974a<C87361s> interfaceC83974a25, InterfaceC83974a<C52283k> interfaceC83974a26, InterfaceC83974a<C87473u> interfaceC83974a27, InterfaceC83974a<C30152b> interfaceC83974a28, InterfaceC83974a<C77827b> interfaceC83974a29, InterfaceC83974a<PackagesUDPBottomPriceSummaryWidgetViewModel> interfaceC83974a30, InterfaceC83974a<C77779b> interfaceC83974a31) {
        this.viewModelFactoryProvider = interfaceC83974a;
        this.containerViewModelProvider = interfaceC83974a2;
        this.viewModelProvider = interfaceC83974a3;
        this.sharedViewModelProvider = interfaceC83974a4;
        this.udsDialogHelperProvider = interfaceC83974a5;
        this.abTestEvaluatorProvider = interfaceC83974a6;
        this.signInLauncherProvider = interfaceC83974a7;
        this.tnLEvaluatorProvider = interfaceC83974a8;
        this.surveyProvider = interfaceC83974a9;
        this.buildConfigProvider = interfaceC83974a10;
        this.userStateProvider = interfaceC83974a11;
        this.navigationSourceProvider = interfaceC83974a12;
        this.flightCardInterInteractionHandlerProvider = interfaceC83974a13;
        this.flightsLinkLauncherImplProvider = interfaceC83974a14;
        this.lxCarouselViewModelFactoryProvider = interfaceC83974a15;
        this.messagingCardsVMProvider = interfaceC83974a16;
        this.namedDrawableFinderProvider = interfaceC83974a17;
        this.messagingCardTrackingProvider = interfaceC83974a18;
        this.customerNotificationBannerVMProvider = interfaceC83974a19;
        this.chromeTabsHelperProvider = interfaceC83974a20;
        this.customerNotificationTrackingProvider = interfaceC83974a21;
        this.pageIdentityProvider = interfaceC83974a22;
        this.freeCancellationCardSubjectProvider = interfaceC83974a23;
        this.splitTicketMessagingCardDataSubjectProvider = interfaceC83974a24;
        this.lxGalleryVMFactoryProvider = interfaceC83974a25;
        this.lxOverviewVMFactoryProvider = interfaceC83974a26;
        this.lxStaticDetailsVMFactoryProvider = interfaceC83974a27;
        this.lxOfferViewModelFactoryProvider = interfaceC83974a28;
        this.lxReviewsVMFactoryProvider = interfaceC83974a29;
        this.bottomPriceSummaryWidgetViewModelProvider = interfaceC83974a30;
        this.faqVMFactoryProvider = interfaceC83974a31;
    }

    public static InterfaceC53110b<PackagesUDPFragment> create(InterfaceC83974a<ViewModelFactory> interfaceC83974a, InterfaceC83974a<PackageUDPContainerViewModel> interfaceC83974a2, InterfaceC83974a<PackagesUDPFragmentViewModel> interfaceC83974a3, InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a4, InterfaceC83974a<UDSDialogHelper> interfaceC83974a5, InterfaceC83974a<ABTestEvaluator> interfaceC83974a6, InterfaceC83974a<SignInLauncher> interfaceC83974a7, InterfaceC83974a<TnLEvaluator> interfaceC83974a8, InterfaceC83974a<QualtricsSurvey> interfaceC83974a9, InterfaceC83974a<BuildConfigProvider> interfaceC83974a10, InterfaceC83974a<UserState> interfaceC83974a11, InterfaceC83974a<PackagesNavigationSource> interfaceC83974a12, InterfaceC83974a<FlightCardInterInteractionHandler> interfaceC83974a13, InterfaceC83974a<InterfaceC24057e1> interfaceC83974a14, InterfaceC83974a<C57500h> interfaceC83974a15, InterfaceC83974a<FlightsRateDetailsMessagingCardsVM> interfaceC83974a16, InterfaceC83974a<NamedDrawableFinder> interfaceC83974a17, InterfaceC83974a<FlightsMessagingCardTracking> interfaceC83974a18, InterfaceC83974a<CustomerNotificationBannerVM> interfaceC83974a19, InterfaceC83974a<Function1<String, ChromeTabsHelper>> interfaceC83974a20, InterfaceC83974a<CustomerNotificationTracking> interfaceC83974a21, InterfaceC83974a<UISPrimeData.PageIdentity> interfaceC83974a22, InterfaceC83974a<C78332b<FlightsPlacard>> interfaceC83974a23, InterfaceC83974a<C78332b<Pair<String, String>>> interfaceC83974a24, InterfaceC83974a<C87361s> interfaceC83974a25, InterfaceC83974a<C52283k> interfaceC83974a26, InterfaceC83974a<C87473u> interfaceC83974a27, InterfaceC83974a<C30152b> interfaceC83974a28, InterfaceC83974a<C77827b> interfaceC83974a29, InterfaceC83974a<PackagesUDPBottomPriceSummaryWidgetViewModel> interfaceC83974a30, InterfaceC83974a<C77779b> interfaceC83974a31) {
        return new PackagesUDPFragment_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16, interfaceC83974a17, interfaceC83974a18, interfaceC83974a19, interfaceC83974a20, interfaceC83974a21, interfaceC83974a22, interfaceC83974a23, interfaceC83974a24, interfaceC83974a25, interfaceC83974a26, interfaceC83974a27, interfaceC83974a28, interfaceC83974a29, interfaceC83974a30, interfaceC83974a31);
    }

    public static void injectAbTestEvaluator(PackagesUDPFragment packagesUDPFragment, ABTestEvaluator aBTestEvaluator) {
        packagesUDPFragment.abTestEvaluator = aBTestEvaluator;
    }

    public static void injectBottomPriceSummaryWidgetViewModel(PackagesUDPFragment packagesUDPFragment, PackagesUDPBottomPriceSummaryWidgetViewModel packagesUDPBottomPriceSummaryWidgetViewModel) {
        packagesUDPFragment.bottomPriceSummaryWidgetViewModel = packagesUDPBottomPriceSummaryWidgetViewModel;
    }

    public static void injectBuildConfigProvider(PackagesUDPFragment packagesUDPFragment, BuildConfigProvider buildConfigProvider) {
        packagesUDPFragment.buildConfigProvider = buildConfigProvider;
    }

    public static void injectChromeTabsHelper(PackagesUDPFragment packagesUDPFragment, Function1<String, ChromeTabsHelper> function1) {
        packagesUDPFragment.chromeTabsHelper = function1;
    }

    public static void injectContainerViewModelProvider(PackagesUDPFragment packagesUDPFragment, InterfaceC83974a<PackageUDPContainerViewModel> interfaceC83974a) {
        packagesUDPFragment.containerViewModelProvider = interfaceC83974a;
    }

    public static void injectCustomerNotificationBannerVM(PackagesUDPFragment packagesUDPFragment, CustomerNotificationBannerVM customerNotificationBannerVM) {
        packagesUDPFragment.customerNotificationBannerVM = customerNotificationBannerVM;
    }

    public static void injectCustomerNotificationTracking(PackagesUDPFragment packagesUDPFragment, CustomerNotificationTracking customerNotificationTracking) {
        packagesUDPFragment.customerNotificationTracking = customerNotificationTracking;
    }

    public static void injectFaqVMFactory(PackagesUDPFragment packagesUDPFragment, C77779b c77779b) {
        packagesUDPFragment.faqVMFactory = c77779b;
    }

    public static void injectFlightCardInterInteractionHandler(PackagesUDPFragment packagesUDPFragment, InterfaceC53109a<FlightCardInterInteractionHandler> interfaceC53109a) {
        packagesUDPFragment.flightCardInterInteractionHandler = interfaceC53109a;
    }

    public static void injectFlightsLinkLauncherImpl(PackagesUDPFragment packagesUDPFragment, InterfaceC24057e1 interfaceC24057e1) {
        packagesUDPFragment.flightsLinkLauncherImpl = interfaceC24057e1;
    }

    public static void injectFreeCancellationCardSubject(PackagesUDPFragment packagesUDPFragment, C78332b<FlightsPlacard> c78332b) {
        packagesUDPFragment.freeCancellationCardSubject = c78332b;
    }

    public static void injectLxCarouselViewModelFactory(PackagesUDPFragment packagesUDPFragment, C57500h c57500h) {
        packagesUDPFragment.lxCarouselViewModelFactory = c57500h;
    }

    public static void injectLxGalleryVMFactory(PackagesUDPFragment packagesUDPFragment, C87361s c87361s) {
        packagesUDPFragment.lxGalleryVMFactory = c87361s;
    }

    public static void injectLxOfferViewModelFactory(PackagesUDPFragment packagesUDPFragment, C30152b c30152b) {
        packagesUDPFragment.lxOfferViewModelFactory = c30152b;
    }

    public static void injectLxOverviewVMFactory(PackagesUDPFragment packagesUDPFragment, C52283k c52283k) {
        packagesUDPFragment.lxOverviewVMFactory = c52283k;
    }

    public static void injectLxReviewsVMFactory(PackagesUDPFragment packagesUDPFragment, C77827b c77827b) {
        packagesUDPFragment.lxReviewsVMFactory = c77827b;
    }

    public static void injectLxStaticDetailsVMFactory(PackagesUDPFragment packagesUDPFragment, C87473u c87473u) {
        packagesUDPFragment.lxStaticDetailsVMFactory = c87473u;
    }

    public static void injectMessagingCardTracking(PackagesUDPFragment packagesUDPFragment, FlightsMessagingCardTracking flightsMessagingCardTracking) {
        packagesUDPFragment.messagingCardTracking = flightsMessagingCardTracking;
    }

    public static void injectMessagingCardsVM(PackagesUDPFragment packagesUDPFragment, FlightsRateDetailsMessagingCardsVM flightsRateDetailsMessagingCardsVM) {
        packagesUDPFragment.messagingCardsVM = flightsRateDetailsMessagingCardsVM;
    }

    public static void injectNamedDrawableFinder(PackagesUDPFragment packagesUDPFragment, NamedDrawableFinder namedDrawableFinder) {
        packagesUDPFragment.namedDrawableFinder = namedDrawableFinder;
    }

    public static void injectNavigationSource(PackagesUDPFragment packagesUDPFragment, PackagesNavigationSource packagesNavigationSource) {
        packagesUDPFragment.navigationSource = packagesNavigationSource;
    }

    public static void injectPageIdentity(PackagesUDPFragment packagesUDPFragment, UISPrimeData.PageIdentity pageIdentity) {
        packagesUDPFragment.pageIdentity = pageIdentity;
    }

    public static void injectSharedViewModel(PackagesUDPFragment packagesUDPFragment, PackagesSharedViewModel packagesSharedViewModel) {
        packagesUDPFragment.sharedViewModel = packagesSharedViewModel;
    }

    public static void injectSignInLauncher(PackagesUDPFragment packagesUDPFragment, SignInLauncher signInLauncher) {
        packagesUDPFragment.signInLauncher = signInLauncher;
    }

    public static void injectSplitTicketMessagingCardDataSubject(PackagesUDPFragment packagesUDPFragment, C78332b<Pair<String, String>> c78332b) {
        packagesUDPFragment.splitTicketMessagingCardDataSubject = c78332b;
    }

    public static void injectSurvey(PackagesUDPFragment packagesUDPFragment, QualtricsSurvey qualtricsSurvey) {
        packagesUDPFragment.survey = qualtricsSurvey;
    }

    public static void injectTnLEvaluator(PackagesUDPFragment packagesUDPFragment, TnLEvaluator tnLEvaluator) {
        packagesUDPFragment.tnLEvaluator = tnLEvaluator;
    }

    public static void injectUdsDialogHelper(PackagesUDPFragment packagesUDPFragment, UDSDialogHelper uDSDialogHelper) {
        packagesUDPFragment.udsDialogHelper = uDSDialogHelper;
    }

    public static void injectUserState(PackagesUDPFragment packagesUDPFragment, UserState userState) {
        packagesUDPFragment.userState = userState;
    }

    public static void injectViewModelFactory(PackagesUDPFragment packagesUDPFragment, ViewModelFactory viewModelFactory) {
        packagesUDPFragment.viewModelFactory = viewModelFactory;
    }

    public static void injectViewModelProvider(PackagesUDPFragment packagesUDPFragment, InterfaceC83974a<PackagesUDPFragmentViewModel> interfaceC83974a) {
        packagesUDPFragment.viewModelProvider = interfaceC83974a;
    }

    public void injectMembers(PackagesUDPFragment packagesUDPFragment) {
        injectViewModelFactory(packagesUDPFragment, this.viewModelFactoryProvider.get());
        injectContainerViewModelProvider(packagesUDPFragment, this.containerViewModelProvider);
        injectViewModelProvider(packagesUDPFragment, this.viewModelProvider);
        injectSharedViewModel(packagesUDPFragment, this.sharedViewModelProvider.get());
        injectUdsDialogHelper(packagesUDPFragment, this.udsDialogHelperProvider.get());
        injectAbTestEvaluator(packagesUDPFragment, this.abTestEvaluatorProvider.get());
        injectSignInLauncher(packagesUDPFragment, this.signInLauncherProvider.get());
        injectTnLEvaluator(packagesUDPFragment, this.tnLEvaluatorProvider.get());
        injectSurvey(packagesUDPFragment, this.surveyProvider.get());
        injectBuildConfigProvider(packagesUDPFragment, this.buildConfigProvider.get());
        injectUserState(packagesUDPFragment, this.userStateProvider.get());
        injectNavigationSource(packagesUDPFragment, this.navigationSourceProvider.get());
        injectFlightCardInterInteractionHandler(packagesUDPFragment, C86006b.m270108a(this.flightCardInterInteractionHandlerProvider));
        injectFlightsLinkLauncherImpl(packagesUDPFragment, this.flightsLinkLauncherImplProvider.get());
        injectLxCarouselViewModelFactory(packagesUDPFragment, this.lxCarouselViewModelFactoryProvider.get());
        injectMessagingCardsVM(packagesUDPFragment, this.messagingCardsVMProvider.get());
        injectNamedDrawableFinder(packagesUDPFragment, this.namedDrawableFinderProvider.get());
        injectMessagingCardTracking(packagesUDPFragment, this.messagingCardTrackingProvider.get());
        injectCustomerNotificationBannerVM(packagesUDPFragment, this.customerNotificationBannerVMProvider.get());
        injectChromeTabsHelper(packagesUDPFragment, this.chromeTabsHelperProvider.get());
        injectCustomerNotificationTracking(packagesUDPFragment, this.customerNotificationTrackingProvider.get());
        injectPageIdentity(packagesUDPFragment, this.pageIdentityProvider.get());
        injectFreeCancellationCardSubject(packagesUDPFragment, this.freeCancellationCardSubjectProvider.get());
        injectSplitTicketMessagingCardDataSubject(packagesUDPFragment, this.splitTicketMessagingCardDataSubjectProvider.get());
        injectLxGalleryVMFactory(packagesUDPFragment, this.lxGalleryVMFactoryProvider.get());
        injectLxOverviewVMFactory(packagesUDPFragment, this.lxOverviewVMFactoryProvider.get());
        injectLxStaticDetailsVMFactory(packagesUDPFragment, this.lxStaticDetailsVMFactoryProvider.get());
        injectLxOfferViewModelFactory(packagesUDPFragment, this.lxOfferViewModelFactoryProvider.get());
        injectLxReviewsVMFactory(packagesUDPFragment, this.lxReviewsVMFactoryProvider.get());
        injectBottomPriceSummaryWidgetViewModel(packagesUDPFragment, this.bottomPriceSummaryWidgetViewModelProvider.get());
        injectFaqVMFactory(packagesUDPFragment, this.faqVMFactoryProvider.get());
    }
}
