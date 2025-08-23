package com.expedia.bookings.sdui.triplist;

import androidx.view.C4095g1;
import com.expedia.bookings.androidcommon.fragments.UserReviewRatingDialogFragmentFactory;
import com.expedia.bookings.androidcommon.inappreview.InAppReviewFactory;
import com.expedia.bookings.androidcommon.socialshare.ShareBannerProvider;
import com.expedia.bookings.androidcommon.socialshare.utils.IShareUtils;
import com.expedia.bookings.androidcommon.util.ScreenDimensionSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger;
import com.expedia.bookings.sdui.factory.EGComponentsRecyclerViewAdapterFactory;
import com.expedia.bookings.sdui.navigation.TripsRouter;
import com.expedia.bookings.sdui.qualtrics.SurveyAdapterProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.performance.TripsPerformanceTracker;
import mr3.InterfaceC53110b;
import x43.InterfaceC81566e;
import xt3.InterfaceC83974a;

/* loaded from: classes3.dex */
public final class AbstractTripsFragment_MembersInjector implements InterfaceC53110b<AbstractTripsFragment> {
    private final InterfaceC83974a<InAppReviewFactory> inAppReviewFactoryProvider;
    private final InterfaceC83974a<FirebaseCrashlyticsLogger> loggerProvider;
    private final InterfaceC83974a<TripsPerformanceTracker> performanceTrackerProvider;
    private final InterfaceC83974a<EGComponentsRecyclerViewAdapterFactory> recyclerViewAdapterFactoryProvider;
    private final InterfaceC83974a<TripsRouter> routerProvider;
    private final InterfaceC83974a<ScreenDimensionSource> screenDimensionSourceProvider;
    private final InterfaceC83974a<ScreenShotTripsProvider> screenShotTripsProvider;
    private final InterfaceC83974a<ShareBannerProvider> shareBannerProvider;
    private final InterfaceC83974a<IShareUtils> shareUtilProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<SurveyAdapterProvider> surveyAdapterProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<InterfaceC81566e> toolbarRendererProvider;
    private final InterfaceC83974a<UserReviewRatingDialogFragmentFactory> userReviewRatingDialogFragmentFactoryProvider;
    private final InterfaceC83974a<C4095g1.c> viewModelFactoryProvider;

    public AbstractTripsFragment_MembersInjector(InterfaceC83974a<C4095g1.c> interfaceC83974a, InterfaceC83974a<EGComponentsRecyclerViewAdapterFactory> interfaceC83974a2, InterfaceC83974a<TripsRouter> interfaceC83974a3, InterfaceC83974a<InterfaceC81566e> interfaceC83974a4, InterfaceC83974a<UserReviewRatingDialogFragmentFactory> interfaceC83974a5, InterfaceC83974a<InAppReviewFactory> interfaceC83974a6, InterfaceC83974a<TnLEvaluator> interfaceC83974a7, InterfaceC83974a<SurveyAdapterProvider> interfaceC83974a8, InterfaceC83974a<StringSource> interfaceC83974a9, InterfaceC83974a<FirebaseCrashlyticsLogger> interfaceC83974a10, InterfaceC83974a<ScreenShotTripsProvider> interfaceC83974a11, InterfaceC83974a<ShareBannerProvider> interfaceC83974a12, InterfaceC83974a<ScreenDimensionSource> interfaceC83974a13, InterfaceC83974a<TripsPerformanceTracker> interfaceC83974a14, InterfaceC83974a<IShareUtils> interfaceC83974a15) {
        this.viewModelFactoryProvider = interfaceC83974a;
        this.recyclerViewAdapterFactoryProvider = interfaceC83974a2;
        this.routerProvider = interfaceC83974a3;
        this.toolbarRendererProvider = interfaceC83974a4;
        this.userReviewRatingDialogFragmentFactoryProvider = interfaceC83974a5;
        this.inAppReviewFactoryProvider = interfaceC83974a6;
        this.tnLEvaluatorProvider = interfaceC83974a7;
        this.surveyAdapterProvider = interfaceC83974a8;
        this.stringSourceProvider = interfaceC83974a9;
        this.loggerProvider = interfaceC83974a10;
        this.screenShotTripsProvider = interfaceC83974a11;
        this.shareBannerProvider = interfaceC83974a12;
        this.screenDimensionSourceProvider = interfaceC83974a13;
        this.performanceTrackerProvider = interfaceC83974a14;
        this.shareUtilProvider = interfaceC83974a15;
    }

    public static InterfaceC53110b<AbstractTripsFragment> create(InterfaceC83974a<C4095g1.c> interfaceC83974a, InterfaceC83974a<EGComponentsRecyclerViewAdapterFactory> interfaceC83974a2, InterfaceC83974a<TripsRouter> interfaceC83974a3, InterfaceC83974a<InterfaceC81566e> interfaceC83974a4, InterfaceC83974a<UserReviewRatingDialogFragmentFactory> interfaceC83974a5, InterfaceC83974a<InAppReviewFactory> interfaceC83974a6, InterfaceC83974a<TnLEvaluator> interfaceC83974a7, InterfaceC83974a<SurveyAdapterProvider> interfaceC83974a8, InterfaceC83974a<StringSource> interfaceC83974a9, InterfaceC83974a<FirebaseCrashlyticsLogger> interfaceC83974a10, InterfaceC83974a<ScreenShotTripsProvider> interfaceC83974a11, InterfaceC83974a<ShareBannerProvider> interfaceC83974a12, InterfaceC83974a<ScreenDimensionSource> interfaceC83974a13, InterfaceC83974a<TripsPerformanceTracker> interfaceC83974a14, InterfaceC83974a<IShareUtils> interfaceC83974a15) {
        return new AbstractTripsFragment_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15);
    }

    public static void injectInAppReviewFactory(AbstractTripsFragment abstractTripsFragment, InAppReviewFactory inAppReviewFactory) {
        abstractTripsFragment.inAppReviewFactory = inAppReviewFactory;
    }

    public static void injectLogger(AbstractTripsFragment abstractTripsFragment, FirebaseCrashlyticsLogger firebaseCrashlyticsLogger) {
        abstractTripsFragment.logger = firebaseCrashlyticsLogger;
    }

    public static void injectPerformanceTracker(AbstractTripsFragment abstractTripsFragment, TripsPerformanceTracker tripsPerformanceTracker) {
        abstractTripsFragment.performanceTracker = tripsPerformanceTracker;
    }

    public static void injectRecyclerViewAdapterFactory(AbstractTripsFragment abstractTripsFragment, EGComponentsRecyclerViewAdapterFactory eGComponentsRecyclerViewAdapterFactory) {
        abstractTripsFragment.recyclerViewAdapterFactory = eGComponentsRecyclerViewAdapterFactory;
    }

    public static void injectRouter(AbstractTripsFragment abstractTripsFragment, TripsRouter tripsRouter) {
        abstractTripsFragment.router = tripsRouter;
    }

    public static void injectScreenDimensionSource(AbstractTripsFragment abstractTripsFragment, ScreenDimensionSource screenDimensionSource) {
        abstractTripsFragment.screenDimensionSource = screenDimensionSource;
    }

    public static void injectScreenShotTripsProvider(AbstractTripsFragment abstractTripsFragment, ScreenShotTripsProvider screenShotTripsProvider) {
        abstractTripsFragment.screenShotTripsProvider = screenShotTripsProvider;
    }

    public static void injectShareBannerProvider(AbstractTripsFragment abstractTripsFragment, ShareBannerProvider shareBannerProvider) {
        abstractTripsFragment.shareBannerProvider = shareBannerProvider;
    }

    public static void injectShareUtil(AbstractTripsFragment abstractTripsFragment, IShareUtils iShareUtils) {
        abstractTripsFragment.shareUtil = iShareUtils;
    }

    public static void injectStringSource(AbstractTripsFragment abstractTripsFragment, StringSource stringSource) {
        abstractTripsFragment.stringSource = stringSource;
    }

    public static void injectSurveyAdapterProvider(AbstractTripsFragment abstractTripsFragment, SurveyAdapterProvider surveyAdapterProvider) {
        abstractTripsFragment.surveyAdapterProvider = surveyAdapterProvider;
    }

    public static void injectTnLEvaluator(AbstractTripsFragment abstractTripsFragment, TnLEvaluator tnLEvaluator) {
        abstractTripsFragment.tnLEvaluator = tnLEvaluator;
    }

    public static void injectToolbarRenderer(AbstractTripsFragment abstractTripsFragment, InterfaceC81566e interfaceC81566e) {
        abstractTripsFragment.toolbarRenderer = interfaceC81566e;
    }

    public static void injectUserReviewRatingDialogFragmentFactory(AbstractTripsFragment abstractTripsFragment, UserReviewRatingDialogFragmentFactory userReviewRatingDialogFragmentFactory) {
        abstractTripsFragment.userReviewRatingDialogFragmentFactory = userReviewRatingDialogFragmentFactory;
    }

    public static void injectViewModelFactory(AbstractTripsFragment abstractTripsFragment, C4095g1.c cVar) {
        abstractTripsFragment.viewModelFactory = cVar;
    }

    public void injectMembers(AbstractTripsFragment abstractTripsFragment) {
        injectViewModelFactory(abstractTripsFragment, this.viewModelFactoryProvider.get());
        injectRecyclerViewAdapterFactory(abstractTripsFragment, this.recyclerViewAdapterFactoryProvider.get());
        injectRouter(abstractTripsFragment, this.routerProvider.get());
        injectToolbarRenderer(abstractTripsFragment, this.toolbarRendererProvider.get());
        injectUserReviewRatingDialogFragmentFactory(abstractTripsFragment, this.userReviewRatingDialogFragmentFactoryProvider.get());
        injectInAppReviewFactory(abstractTripsFragment, this.inAppReviewFactoryProvider.get());
        injectTnLEvaluator(abstractTripsFragment, this.tnLEvaluatorProvider.get());
        injectSurveyAdapterProvider(abstractTripsFragment, this.surveyAdapterProvider.get());
        injectStringSource(abstractTripsFragment, this.stringSourceProvider.get());
        injectLogger(abstractTripsFragment, this.loggerProvider.get());
        injectScreenShotTripsProvider(abstractTripsFragment, this.screenShotTripsProvider.get());
        injectShareBannerProvider(abstractTripsFragment, this.shareBannerProvider.get());
        injectScreenDimensionSource(abstractTripsFragment, this.screenDimensionSourceProvider.get());
        injectPerformanceTracker(abstractTripsFragment, this.performanceTrackerProvider.get());
        injectShareUtil(abstractTripsFragment, this.shareUtilProvider.get());
    }
}
