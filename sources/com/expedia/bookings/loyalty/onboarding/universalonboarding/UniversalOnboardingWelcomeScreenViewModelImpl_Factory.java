package com.expedia.bookings.loyalty.onboarding.universalonboarding;

import com.expedia.analytics.tracking.trace.BexTraceProvider;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.loyalty.OneKeyUser;
import com.expedia.bookings.loyalty.onboarding.OnboardingController;
import com.expedia.util.RouterBucketingUtil;
import tj0.InterfaceC72640c0;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UniversalOnboardingWelcomeScreenViewModelImpl_Factory implements InterfaceC86007c<UniversalOnboardingWelcomeScreenViewModelImpl> {
    private final InterfaceC83974a<RouterBucketingUtil> bucketingUtilProvider;
    private final InterfaceC83974a<EGWebViewLauncher> egWebViewLauncherProvider;
    private final InterfaceC83974a<OnboardingController> onboardingControllerProvider;
    private final InterfaceC83974a<OneKeyUser> oneKeyUserProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackerProvider;
    private final InterfaceC83974a<BexTraceProvider> traceProvider;
    private final InterfaceC83974a<UniversalOnboardingRepository> universalOnboaringRepositoryProvider;

    public UniversalOnboardingWelcomeScreenViewModelImpl_Factory(InterfaceC83974a<UniversalOnboardingRepository> interfaceC83974a, InterfaceC83974a<EGWebViewLauncher> interfaceC83974a2, InterfaceC83974a<OnboardingController> interfaceC83974a3, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a4, InterfaceC83974a<OneKeyUser> interfaceC83974a5, InterfaceC83974a<BexTraceProvider> interfaceC83974a6, InterfaceC83974a<RouterBucketingUtil> interfaceC83974a7) {
        this.universalOnboaringRepositoryProvider = interfaceC83974a;
        this.egWebViewLauncherProvider = interfaceC83974a2;
        this.onboardingControllerProvider = interfaceC83974a3;
        this.rumTrackerProvider = interfaceC83974a4;
        this.oneKeyUserProvider = interfaceC83974a5;
        this.traceProvider = interfaceC83974a6;
        this.bucketingUtilProvider = interfaceC83974a7;
    }

    public static UniversalOnboardingWelcomeScreenViewModelImpl_Factory create(InterfaceC83974a<UniversalOnboardingRepository> interfaceC83974a, InterfaceC83974a<EGWebViewLauncher> interfaceC83974a2, InterfaceC83974a<OnboardingController> interfaceC83974a3, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a4, InterfaceC83974a<OneKeyUser> interfaceC83974a5, InterfaceC83974a<BexTraceProvider> interfaceC83974a6, InterfaceC83974a<RouterBucketingUtil> interfaceC83974a7) {
        return new UniversalOnboardingWelcomeScreenViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7);
    }

    public static UniversalOnboardingWelcomeScreenViewModelImpl newInstance(UniversalOnboardingRepository universalOnboardingRepository, EGWebViewLauncher eGWebViewLauncher, OnboardingController onboardingController, InterfaceC72640c0 interfaceC72640c0, OneKeyUser oneKeyUser, BexTraceProvider bexTraceProvider, RouterBucketingUtil routerBucketingUtil) {
        return new UniversalOnboardingWelcomeScreenViewModelImpl(universalOnboardingRepository, eGWebViewLauncher, onboardingController, interfaceC72640c0, oneKeyUser, bexTraceProvider, routerBucketingUtil);
    }

    @Override // xt3.InterfaceC83974a
    public UniversalOnboardingWelcomeScreenViewModelImpl get() {
        return newInstance(this.universalOnboaringRepositoryProvider.get(), this.egWebViewLauncherProvider.get(), this.onboardingControllerProvider.get(), this.rumTrackerProvider.get(), this.oneKeyUserProvider.get(), this.traceProvider.get(), this.bucketingUtilProvider.get());
    }
}
