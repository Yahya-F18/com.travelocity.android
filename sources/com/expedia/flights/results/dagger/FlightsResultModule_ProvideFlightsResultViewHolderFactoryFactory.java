package com.expedia.flights.results.dagger;

import android.text.method.MovementMethod;
import com.expedia.bookings.androidcommon.navigation.DeepLinkIntentFactory;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.bookings.androidcommon.utils.chromestab.ChromeTabsHelper;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.results.common.ListingActionFlowProvider;
import com.expedia.flights.results.recyclerView.FlightsResultViewHolderFactory;
import com.expedia.flights.results.recyclerView.viewHolders.FlightCustomerNotificationManager;
import com.expedia.flights.results.sponsoredContent.FlightsSponsoredFlowProvider;
import com.expedia.flights.results.trackPricesWidget.TrackPricesManager;
import com.expedia.flights.results.tracking.FlightStepIndicatorTracking;
import com.expedia.flights.results.tracking.FlightsResultsTrackingProvider;
import com.expedia.flights.shared.accessibility.AccessibilityProvider;
import com.expedia.flights.shared.customerNotifications.tracking.CustomerNotificationTracking;
import com.expedia.flights.shared.dialogState.FlightsDialogStateProvider;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import com.expedia.flights.shared.styling.FlightsStringStyleSource;
import com.expedia.flights.shared.tracking.FlightsPageIdentityProvider;
import e52.InterfaceC24057e1;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import tj0.InterfaceC72640c0;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsResultModule_ProvideFlightsResultViewHolderFactoryFactory implements InterfaceC86007c<FlightsResultViewHolderFactory> {
    private final InterfaceC83974a<AccessibilityProvider> accessibilityProvider;
    private final InterfaceC83974a<Function1<String, ChromeTabsHelper>> chromeTabsHelperProvider;
    private final InterfaceC83974a<CustomerNotificationTracking> customerNotificationTrackingProvider;
    private final InterfaceC83974a<DeepLinkIntentFactory> deepLinkIntentFactoryProvider;
    private final InterfaceC83974a<EGWebViewLauncher> egWebViewLauncherProvider;
    private final InterfaceC83974a<Function0<FlightCustomerNotificationManager>> flightCustomerNotificationManagerFactoryProvider;
    private final InterfaceC83974a<FlightsDialogStateProvider> flightsDialogStateProvider;
    private final InterfaceC83974a<InterfaceC24057e1> flightsLinkLauncherProvider;
    private final InterfaceC83974a<FlightsResultsTrackingProvider> flightsResultsTrackingProvider;
    private final InterfaceC83974a<FlightsSharedViewModel> flightsSharedViewModelProvider;
    private final InterfaceC83974a<FlightsSponsoredFlowProvider> flightsSponsoredFlowProvider;
    private final InterfaceC83974a<FlightsStringStyleSource> flightsStringStyleSourceProvider;
    private final InterfaceC83974a<MovementMethod> linkMovementMethodProvider;
    private final InterfaceC83974a<ListingActionFlowProvider> listingClickedSharedFlowProvider;
    private final InterfaceC83974a<TrackPricesManager> managerProvider;
    private final FlightsResultModule module;
    private final InterfaceC83974a<NamedDrawableFinder> namedDrawableFinderProvider;
    private final InterfaceC83974a<FlightsPageIdentityProvider> pageIdentityProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackableProvider;
    private final InterfaceC83974a<SignInLauncher> signInLauncherProvider;
    private final InterfaceC83974a<FlightStepIndicatorTracking> stepIndicatorTrackingProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public FlightsResultModule_ProvideFlightsResultViewHolderFactoryFactory(FlightsResultModule flightsResultModule, InterfaceC83974a<FlightsStringStyleSource> interfaceC83974a, InterfaceC83974a<Function1<String, ChromeTabsHelper>> interfaceC83974a2, InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a3, InterfaceC83974a<FlightsResultsTrackingProvider> interfaceC83974a4, InterfaceC83974a<CustomerNotificationTracking> interfaceC83974a5, InterfaceC83974a<FlightStepIndicatorTracking> interfaceC83974a6, InterfaceC83974a<NamedDrawableFinder> interfaceC83974a7, InterfaceC83974a<TrackPricesManager> interfaceC83974a8, InterfaceC83974a<Function0<FlightCustomerNotificationManager>> interfaceC83974a9, InterfaceC83974a<MovementMethod> interfaceC83974a10, InterfaceC83974a<AccessibilityProvider> interfaceC83974a11, InterfaceC83974a<SignInLauncher> interfaceC83974a12, InterfaceC83974a<ListingActionFlowProvider> interfaceC83974a13, InterfaceC83974a<TnLEvaluator> interfaceC83974a14, InterfaceC83974a<FlightsSponsoredFlowProvider> interfaceC83974a15, InterfaceC83974a<EGWebViewLauncher> interfaceC83974a16, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a17, InterfaceC83974a<InterfaceC24057e1> interfaceC83974a18, InterfaceC83974a<DeepLinkIntentFactory> interfaceC83974a19, InterfaceC83974a<FlightsDialogStateProvider> interfaceC83974a20, InterfaceC83974a<FlightsPageIdentityProvider> interfaceC83974a21) {
        this.module = flightsResultModule;
        this.flightsStringStyleSourceProvider = interfaceC83974a;
        this.chromeTabsHelperProvider = interfaceC83974a2;
        this.flightsSharedViewModelProvider = interfaceC83974a3;
        this.flightsResultsTrackingProvider = interfaceC83974a4;
        this.customerNotificationTrackingProvider = interfaceC83974a5;
        this.stepIndicatorTrackingProvider = interfaceC83974a6;
        this.namedDrawableFinderProvider = interfaceC83974a7;
        this.managerProvider = interfaceC83974a8;
        this.flightCustomerNotificationManagerFactoryProvider = interfaceC83974a9;
        this.linkMovementMethodProvider = interfaceC83974a10;
        this.accessibilityProvider = interfaceC83974a11;
        this.signInLauncherProvider = interfaceC83974a12;
        this.listingClickedSharedFlowProvider = interfaceC83974a13;
        this.tnLEvaluatorProvider = interfaceC83974a14;
        this.flightsSponsoredFlowProvider = interfaceC83974a15;
        this.egWebViewLauncherProvider = interfaceC83974a16;
        this.rumTrackableProvider = interfaceC83974a17;
        this.flightsLinkLauncherProvider = interfaceC83974a18;
        this.deepLinkIntentFactoryProvider = interfaceC83974a19;
        this.flightsDialogStateProvider = interfaceC83974a20;
        this.pageIdentityProvider = interfaceC83974a21;
    }

    public static FlightsResultModule_ProvideFlightsResultViewHolderFactoryFactory create(FlightsResultModule flightsResultModule, InterfaceC83974a<FlightsStringStyleSource> interfaceC83974a, InterfaceC83974a<Function1<String, ChromeTabsHelper>> interfaceC83974a2, InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a3, InterfaceC83974a<FlightsResultsTrackingProvider> interfaceC83974a4, InterfaceC83974a<CustomerNotificationTracking> interfaceC83974a5, InterfaceC83974a<FlightStepIndicatorTracking> interfaceC83974a6, InterfaceC83974a<NamedDrawableFinder> interfaceC83974a7, InterfaceC83974a<TrackPricesManager> interfaceC83974a8, InterfaceC83974a<Function0<FlightCustomerNotificationManager>> interfaceC83974a9, InterfaceC83974a<MovementMethod> interfaceC83974a10, InterfaceC83974a<AccessibilityProvider> interfaceC83974a11, InterfaceC83974a<SignInLauncher> interfaceC83974a12, InterfaceC83974a<ListingActionFlowProvider> interfaceC83974a13, InterfaceC83974a<TnLEvaluator> interfaceC83974a14, InterfaceC83974a<FlightsSponsoredFlowProvider> interfaceC83974a15, InterfaceC83974a<EGWebViewLauncher> interfaceC83974a16, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a17, InterfaceC83974a<InterfaceC24057e1> interfaceC83974a18, InterfaceC83974a<DeepLinkIntentFactory> interfaceC83974a19, InterfaceC83974a<FlightsDialogStateProvider> interfaceC83974a20, InterfaceC83974a<FlightsPageIdentityProvider> interfaceC83974a21) {
        return new FlightsResultModule_ProvideFlightsResultViewHolderFactoryFactory(flightsResultModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16, interfaceC83974a17, interfaceC83974a18, interfaceC83974a19, interfaceC83974a20, interfaceC83974a21);
    }

    public static FlightsResultViewHolderFactory provideFlightsResultViewHolderFactory(FlightsResultModule flightsResultModule, FlightsStringStyleSource flightsStringStyleSource, Function1<String, ChromeTabsHelper> function1, FlightsSharedViewModel flightsSharedViewModel, FlightsResultsTrackingProvider flightsResultsTrackingProvider, CustomerNotificationTracking customerNotificationTracking, FlightStepIndicatorTracking flightStepIndicatorTracking, NamedDrawableFinder namedDrawableFinder, TrackPricesManager trackPricesManager, Function0<FlightCustomerNotificationManager> function0, MovementMethod movementMethod, AccessibilityProvider accessibilityProvider, SignInLauncher signInLauncher, ListingActionFlowProvider listingActionFlowProvider, TnLEvaluator tnLEvaluator, FlightsSponsoredFlowProvider flightsSponsoredFlowProvider, EGWebViewLauncher eGWebViewLauncher, InterfaceC72640c0 interfaceC72640c0, InterfaceC24057e1 interfaceC24057e1, DeepLinkIntentFactory deepLinkIntentFactory, FlightsDialogStateProvider flightsDialogStateProvider, FlightsPageIdentityProvider flightsPageIdentityProvider) {
        return (FlightsResultViewHolderFactory) C86010f.m270122e(flightsResultModule.provideFlightsResultViewHolderFactory(flightsStringStyleSource, function1, flightsSharedViewModel, flightsResultsTrackingProvider, customerNotificationTracking, flightStepIndicatorTracking, namedDrawableFinder, trackPricesManager, function0, movementMethod, accessibilityProvider, signInLauncher, listingActionFlowProvider, tnLEvaluator, flightsSponsoredFlowProvider, eGWebViewLauncher, interfaceC72640c0, interfaceC24057e1, deepLinkIntentFactory, flightsDialogStateProvider, flightsPageIdentityProvider));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsResultViewHolderFactory get() {
        return provideFlightsResultViewHolderFactory(this.module, this.flightsStringStyleSourceProvider.get(), this.chromeTabsHelperProvider.get(), this.flightsSharedViewModelProvider.get(), this.flightsResultsTrackingProvider.get(), this.customerNotificationTrackingProvider.get(), this.stepIndicatorTrackingProvider.get(), this.namedDrawableFinderProvider.get(), this.managerProvider.get(), this.flightCustomerNotificationManagerFactoryProvider.get(), this.linkMovementMethodProvider.get(), this.accessibilityProvider.get(), this.signInLauncherProvider.get(), this.listingClickedSharedFlowProvider.get(), this.tnLEvaluatorProvider.get(), this.flightsSponsoredFlowProvider.get(), this.egWebViewLauncherProvider.get(), this.rumTrackableProvider.get(), this.flightsLinkLauncherProvider.get(), this.deepLinkIntentFactoryProvider.get(), this.flightsDialogStateProvider.get(), this.pageIdentityProvider.get());
    }
}
