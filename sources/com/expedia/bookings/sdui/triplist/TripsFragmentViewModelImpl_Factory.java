package com.expedia.bookings.sdui.triplist;

import android.content.SharedPreferences;
import com.expedia.analytics.tracking.GrowthTracking;
import com.expedia.bookings.analytics.AnalyticsLogger;
import com.expedia.bookings.androidcommon.navigation.TripsActionFactory;
import com.expedia.bookings.androidcommon.navigation.TripsNavigationEventProducer;
import com.expedia.bookings.androidcommon.permissions.PermissionsCheckSource;
import com.expedia.bookings.androidcommon.tab.TabLayoutEventProducer;
import com.expedia.bookings.androidcommon.tracking.InAppReviewTracking;
import com.expedia.bookings.androidcommon.trips.TripsClickStreamTracking;
import com.expedia.bookings.androidcommon.trips.TripsSnackbarViewModelFactory;
import com.expedia.bookings.androidcommon.utils.network.EGNetworkStatusProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.sdui.bottomSheet.TripsAddToWalletActionHandler;
import com.expedia.bookings.sdui.bottomSheet.TripsDrawerActionHandler;
import com.expedia.bookings.sdui.bottomSheet.TripsDrawerActionObserver;
import com.expedia.bookings.sdui.bottomSheet.TripsDrawerDismissObserver;
import com.expedia.bookings.sdui.bottomSheet.TripsInviteActionHandler;
import com.expedia.bookings.sdui.dialog.TripsDialogActionHandler;
import com.expedia.bookings.sdui.dialog.TripsDialogDismissObserver;
import com.expedia.bookings.sdui.loader.TripsLoaderDialogDismissObserver;
import com.expedia.bookings.sdui.lodgingupgrades.LodgingUpgradesActionObserver;
import com.expedia.bookings.sdui.repo.SDUITripsViewRepo;
import com.expedia.bookings.sdui.repo.TripsViewItemsProvider;
import com.expedia.bookings.sdui.signal.TripsSignalObservable;
import com.expedia.bookings.sdui.signal.TripsSignalProcessor;
import com.expedia.bookings.sdui.wishlist.WishlistRouter;
import com.expedia.bookings.services.NonFatalLogger;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.DateTimeSource;
import com.expedia.offline.util.OfflineNetworkUtil;
import com.expedia.performance.TripsPerformanceTracker;
import xs3.C83961b;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsFragmentViewModelImpl_Factory implements InterfaceC86007c<TripsFragmentViewModelImpl> {
    private final InterfaceC83974a<AnalyticsLogger> analyticsLoggerProvider;
    private final InterfaceC83974a<C83961b> compositeDisposableProvider;
    private final InterfaceC83974a<DateTimeSource> dateTimeSourceProvider;
    private final InterfaceC83974a<C83961b> dialogSubscriptionsProvider;
    private final InterfaceC83974a<NonFatalLogger> exceptionLoggerProvider;
    private final InterfaceC83974a<GrowthTracking> growthTrackingProvider;
    private final InterfaceC83974a<InAppReviewTracking> inAppReviewTrackingProvider;
    private final InterfaceC83974a<LodgingUpgradesActionObserver> lodgingUpgradesActionObserverProvider;
    private final InterfaceC83974a<EGNetworkStatusProvider> networkStatusProvider;
    private final InterfaceC83974a<OfflineNetworkUtil> offlineNetworkUtilProvider;
    private final InterfaceC83974a<TripsPerformanceTracker> performanceTrackerProvider;
    private final InterfaceC83974a<PermissionsCheckSource> permissionsCheckSourceProvider;
    private final InterfaceC83974a<SharedPreferences> sharedPreferencesProvider;
    private final InterfaceC83974a<C83961b> signalDisposablesProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TabLayoutEventProducer> tabLayoutEventProducerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<TripBoardAppReviewFeatureChecker> tripBoardAppReviewFeatureCheckerProvider;
    private final InterfaceC83974a<TripsActionFactory> tripsActionFactoryProvider;
    private final InterfaceC83974a<TripsActionHandler> tripsActionHandlerProvider;
    private final InterfaceC83974a<TripsAddToWalletActionHandler> tripsAddToWallerActionHandlerProvider;
    private final InterfaceC83974a<TripsClickStreamTracking> tripsClickStreamTrackingProvider;
    private final InterfaceC83974a<TripsDialogActionHandler> tripsDialogActionHandlerProvider;
    private final InterfaceC83974a<TripsDialogDismissObserver> tripsDialogDismissObserverProvider;
    private final InterfaceC83974a<TripsDrawerActionHandler> tripsDrawerActionHandlerProvider;
    private final InterfaceC83974a<TripsDrawerActionObserver> tripsDrawerActionObserverProvider;
    private final InterfaceC83974a<TripsDrawerDismissObserver> tripsDrawerDismissObserverProvider;
    private final InterfaceC83974a<TripsInviteActionHandler> tripsInviteActionHandlerProvider;
    private final InterfaceC83974a<TripsLoaderDialogDismissObserver> tripsLoaderDialogDismissObserverProvider;
    private final InterfaceC83974a<TripsNavigationEventProducer> tripsNavigationEventProducerProvider;
    private final InterfaceC83974a<SDUITripsViewRepo> tripsRepoProvider;
    private final InterfaceC83974a<TripsSignalObservable> tripsSignalObservableProvider;
    private final InterfaceC83974a<TripsSignalProcessor> tripsSignalProcessorProvider;
    private final InterfaceC83974a<TripsSnackbarViewModelFactory> tripsSnackbarViewModelFactoryProvider;
    private final InterfaceC83974a<TripsViewItemsProvider> tripsViewItemsProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;
    private final InterfaceC83974a<WishlistRouter> wishlistRouterProvider;

    public TripsFragmentViewModelImpl_Factory(InterfaceC83974a<TripsViewItemsProvider> interfaceC83974a, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a2, InterfaceC83974a<EGNetworkStatusProvider> interfaceC83974a3, InterfaceC83974a<StringSource> interfaceC83974a4, InterfaceC83974a<C83961b> interfaceC83974a5, InterfaceC83974a<C83961b> interfaceC83974a6, InterfaceC83974a<C83961b> interfaceC83974a7, InterfaceC83974a<AnalyticsLogger> interfaceC83974a8, InterfaceC83974a<TabLayoutEventProducer> interfaceC83974a9, InterfaceC83974a<TripsDrawerDismissObserver> interfaceC83974a10, InterfaceC83974a<TripsDrawerActionHandler> interfaceC83974a11, InterfaceC83974a<TripsDrawerActionObserver> interfaceC83974a12, InterfaceC83974a<TripsNavigationEventProducer> interfaceC83974a13, InterfaceC83974a<TripsDialogActionHandler> interfaceC83974a14, InterfaceC83974a<TripsDialogDismissObserver> interfaceC83974a15, InterfaceC83974a<TripsSnackbarViewModelFactory> interfaceC83974a16, InterfaceC83974a<TripsActionFactory> interfaceC83974a17, InterfaceC83974a<TripsLoaderDialogDismissObserver> interfaceC83974a18, InterfaceC83974a<NonFatalLogger> interfaceC83974a19, InterfaceC83974a<TripsSignalObservable> interfaceC83974a20, InterfaceC83974a<TripsSignalProcessor> interfaceC83974a21, InterfaceC83974a<TripBoardAppReviewFeatureChecker> interfaceC83974a22, InterfaceC83974a<InAppReviewTracking> interfaceC83974a23, InterfaceC83974a<SharedPreferences> interfaceC83974a24, InterfaceC83974a<TripsClickStreamTracking> interfaceC83974a25, InterfaceC83974a<DateTimeSource> interfaceC83974a26, InterfaceC83974a<TripsAddToWalletActionHandler> interfaceC83974a27, InterfaceC83974a<LodgingUpgradesActionObserver> interfaceC83974a28, InterfaceC83974a<SDUITripsViewRepo> interfaceC83974a29, InterfaceC83974a<TripsActionHandler> interfaceC83974a30, InterfaceC83974a<PermissionsCheckSource> interfaceC83974a31, InterfaceC83974a<TripsPerformanceTracker> interfaceC83974a32, InterfaceC83974a<TnLEvaluator> interfaceC83974a33, InterfaceC83974a<GrowthTracking> interfaceC83974a34, InterfaceC83974a<TripsInviteActionHandler> interfaceC83974a35, InterfaceC83974a<WishlistRouter> interfaceC83974a36, InterfaceC83974a<OfflineNetworkUtil> interfaceC83974a37) {
        this.tripsViewItemsProvider = interfaceC83974a;
        this.userLoginStateChangeListenerProvider = interfaceC83974a2;
        this.networkStatusProvider = interfaceC83974a3;
        this.stringSourceProvider = interfaceC83974a4;
        this.compositeDisposableProvider = interfaceC83974a5;
        this.dialogSubscriptionsProvider = interfaceC83974a6;
        this.signalDisposablesProvider = interfaceC83974a7;
        this.analyticsLoggerProvider = interfaceC83974a8;
        this.tabLayoutEventProducerProvider = interfaceC83974a9;
        this.tripsDrawerDismissObserverProvider = interfaceC83974a10;
        this.tripsDrawerActionHandlerProvider = interfaceC83974a11;
        this.tripsDrawerActionObserverProvider = interfaceC83974a12;
        this.tripsNavigationEventProducerProvider = interfaceC83974a13;
        this.tripsDialogActionHandlerProvider = interfaceC83974a14;
        this.tripsDialogDismissObserverProvider = interfaceC83974a15;
        this.tripsSnackbarViewModelFactoryProvider = interfaceC83974a16;
        this.tripsActionFactoryProvider = interfaceC83974a17;
        this.tripsLoaderDialogDismissObserverProvider = interfaceC83974a18;
        this.exceptionLoggerProvider = interfaceC83974a19;
        this.tripsSignalObservableProvider = interfaceC83974a20;
        this.tripsSignalProcessorProvider = interfaceC83974a21;
        this.tripBoardAppReviewFeatureCheckerProvider = interfaceC83974a22;
        this.inAppReviewTrackingProvider = interfaceC83974a23;
        this.sharedPreferencesProvider = interfaceC83974a24;
        this.tripsClickStreamTrackingProvider = interfaceC83974a25;
        this.dateTimeSourceProvider = interfaceC83974a26;
        this.tripsAddToWallerActionHandlerProvider = interfaceC83974a27;
        this.lodgingUpgradesActionObserverProvider = interfaceC83974a28;
        this.tripsRepoProvider = interfaceC83974a29;
        this.tripsActionHandlerProvider = interfaceC83974a30;
        this.permissionsCheckSourceProvider = interfaceC83974a31;
        this.performanceTrackerProvider = interfaceC83974a32;
        this.tnLEvaluatorProvider = interfaceC83974a33;
        this.growthTrackingProvider = interfaceC83974a34;
        this.tripsInviteActionHandlerProvider = interfaceC83974a35;
        this.wishlistRouterProvider = interfaceC83974a36;
        this.offlineNetworkUtilProvider = interfaceC83974a37;
    }

    public static TripsFragmentViewModelImpl_Factory create(InterfaceC83974a<TripsViewItemsProvider> interfaceC83974a, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a2, InterfaceC83974a<EGNetworkStatusProvider> interfaceC83974a3, InterfaceC83974a<StringSource> interfaceC83974a4, InterfaceC83974a<C83961b> interfaceC83974a5, InterfaceC83974a<C83961b> interfaceC83974a6, InterfaceC83974a<C83961b> interfaceC83974a7, InterfaceC83974a<AnalyticsLogger> interfaceC83974a8, InterfaceC83974a<TabLayoutEventProducer> interfaceC83974a9, InterfaceC83974a<TripsDrawerDismissObserver> interfaceC83974a10, InterfaceC83974a<TripsDrawerActionHandler> interfaceC83974a11, InterfaceC83974a<TripsDrawerActionObserver> interfaceC83974a12, InterfaceC83974a<TripsNavigationEventProducer> interfaceC83974a13, InterfaceC83974a<TripsDialogActionHandler> interfaceC83974a14, InterfaceC83974a<TripsDialogDismissObserver> interfaceC83974a15, InterfaceC83974a<TripsSnackbarViewModelFactory> interfaceC83974a16, InterfaceC83974a<TripsActionFactory> interfaceC83974a17, InterfaceC83974a<TripsLoaderDialogDismissObserver> interfaceC83974a18, InterfaceC83974a<NonFatalLogger> interfaceC83974a19, InterfaceC83974a<TripsSignalObservable> interfaceC83974a20, InterfaceC83974a<TripsSignalProcessor> interfaceC83974a21, InterfaceC83974a<TripBoardAppReviewFeatureChecker> interfaceC83974a22, InterfaceC83974a<InAppReviewTracking> interfaceC83974a23, InterfaceC83974a<SharedPreferences> interfaceC83974a24, InterfaceC83974a<TripsClickStreamTracking> interfaceC83974a25, InterfaceC83974a<DateTimeSource> interfaceC83974a26, InterfaceC83974a<TripsAddToWalletActionHandler> interfaceC83974a27, InterfaceC83974a<LodgingUpgradesActionObserver> interfaceC83974a28, InterfaceC83974a<SDUITripsViewRepo> interfaceC83974a29, InterfaceC83974a<TripsActionHandler> interfaceC83974a30, InterfaceC83974a<PermissionsCheckSource> interfaceC83974a31, InterfaceC83974a<TripsPerformanceTracker> interfaceC83974a32, InterfaceC83974a<TnLEvaluator> interfaceC83974a33, InterfaceC83974a<GrowthTracking> interfaceC83974a34, InterfaceC83974a<TripsInviteActionHandler> interfaceC83974a35, InterfaceC83974a<WishlistRouter> interfaceC83974a36, InterfaceC83974a<OfflineNetworkUtil> interfaceC83974a37) {
        return new TripsFragmentViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16, interfaceC83974a17, interfaceC83974a18, interfaceC83974a19, interfaceC83974a20, interfaceC83974a21, interfaceC83974a22, interfaceC83974a23, interfaceC83974a24, interfaceC83974a25, interfaceC83974a26, interfaceC83974a27, interfaceC83974a28, interfaceC83974a29, interfaceC83974a30, interfaceC83974a31, interfaceC83974a32, interfaceC83974a33, interfaceC83974a34, interfaceC83974a35, interfaceC83974a36, interfaceC83974a37);
    }

    public static TripsFragmentViewModelImpl newInstance(TripsViewItemsProvider tripsViewItemsProvider, UserLoginStateChangeListener userLoginStateChangeListener, EGNetworkStatusProvider eGNetworkStatusProvider, StringSource stringSource, C83961b c83961b, C83961b c83961b2, C83961b c83961b3, AnalyticsLogger analyticsLogger, TabLayoutEventProducer tabLayoutEventProducer, TripsDrawerDismissObserver tripsDrawerDismissObserver, TripsDrawerActionHandler tripsDrawerActionHandler, TripsDrawerActionObserver tripsDrawerActionObserver, TripsNavigationEventProducer tripsNavigationEventProducer, TripsDialogActionHandler tripsDialogActionHandler, TripsDialogDismissObserver tripsDialogDismissObserver, TripsSnackbarViewModelFactory tripsSnackbarViewModelFactory, TripsActionFactory tripsActionFactory, TripsLoaderDialogDismissObserver tripsLoaderDialogDismissObserver, NonFatalLogger nonFatalLogger, TripsSignalObservable tripsSignalObservable, TripsSignalProcessor tripsSignalProcessor, TripBoardAppReviewFeatureChecker tripBoardAppReviewFeatureChecker, InAppReviewTracking inAppReviewTracking, SharedPreferences sharedPreferences, TripsClickStreamTracking tripsClickStreamTracking, DateTimeSource dateTimeSource, TripsAddToWalletActionHandler tripsAddToWalletActionHandler, LodgingUpgradesActionObserver lodgingUpgradesActionObserver, SDUITripsViewRepo sDUITripsViewRepo, TripsActionHandler tripsActionHandler, PermissionsCheckSource permissionsCheckSource, TripsPerformanceTracker tripsPerformanceTracker, TnLEvaluator tnLEvaluator, GrowthTracking growthTracking, TripsInviteActionHandler tripsInviteActionHandler, WishlistRouter wishlistRouter, OfflineNetworkUtil offlineNetworkUtil) {
        return new TripsFragmentViewModelImpl(tripsViewItemsProvider, userLoginStateChangeListener, eGNetworkStatusProvider, stringSource, c83961b, c83961b2, c83961b3, analyticsLogger, tabLayoutEventProducer, tripsDrawerDismissObserver, tripsDrawerActionHandler, tripsDrawerActionObserver, tripsNavigationEventProducer, tripsDialogActionHandler, tripsDialogDismissObserver, tripsSnackbarViewModelFactory, tripsActionFactory, tripsLoaderDialogDismissObserver, nonFatalLogger, tripsSignalObservable, tripsSignalProcessor, tripBoardAppReviewFeatureChecker, inAppReviewTracking, sharedPreferences, tripsClickStreamTracking, dateTimeSource, tripsAddToWalletActionHandler, lodgingUpgradesActionObserver, sDUITripsViewRepo, tripsActionHandler, permissionsCheckSource, tripsPerformanceTracker, tnLEvaluator, growthTracking, tripsInviteActionHandler, wishlistRouter, offlineNetworkUtil);
    }

    @Override // xt3.InterfaceC83974a
    public TripsFragmentViewModelImpl get() {
        return newInstance(this.tripsViewItemsProvider.get(), this.userLoginStateChangeListenerProvider.get(), this.networkStatusProvider.get(), this.stringSourceProvider.get(), this.compositeDisposableProvider.get(), this.dialogSubscriptionsProvider.get(), this.signalDisposablesProvider.get(), this.analyticsLoggerProvider.get(), this.tabLayoutEventProducerProvider.get(), this.tripsDrawerDismissObserverProvider.get(), this.tripsDrawerActionHandlerProvider.get(), this.tripsDrawerActionObserverProvider.get(), this.tripsNavigationEventProducerProvider.get(), this.tripsDialogActionHandlerProvider.get(), this.tripsDialogDismissObserverProvider.get(), this.tripsSnackbarViewModelFactoryProvider.get(), this.tripsActionFactoryProvider.get(), this.tripsLoaderDialogDismissObserverProvider.get(), this.exceptionLoggerProvider.get(), this.tripsSignalObservableProvider.get(), this.tripsSignalProcessorProvider.get(), this.tripBoardAppReviewFeatureCheckerProvider.get(), this.inAppReviewTrackingProvider.get(), this.sharedPreferencesProvider.get(), this.tripsClickStreamTrackingProvider.get(), this.dateTimeSourceProvider.get(), this.tripsAddToWallerActionHandlerProvider.get(), this.lodgingUpgradesActionObserverProvider.get(), this.tripsRepoProvider.get(), this.tripsActionHandlerProvider.get(), this.permissionsCheckSourceProvider.get(), this.performanceTrackerProvider.get(), this.tnLEvaluatorProvider.get(), this.growthTrackingProvider.get(), this.tripsInviteActionHandlerProvider.get(), this.wishlistRouterProvider.get(), this.offlineNetworkUtilProvider.get());
    }
}
