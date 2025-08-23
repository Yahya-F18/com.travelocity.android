package com.expedia.bookings.loyalty.onboarding.universalonboarding;

import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.loyalty.onboarding.OnboardingController;
import tj0.InterfaceC72640c0;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UniversalContextualOnboardingViewModelImpl_Factory implements InterfaceC86007c<UniversalContextualOnboardingViewModelImpl> {
    private final InterfaceC83974a<EGWebViewLauncher> egWebViewLauncherProvider;
    private final InterfaceC83974a<OnboardingController> onboardingControllerProvider;
    private final InterfaceC83974a<UniversalOnboardingRepository> repositoryProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackerProvider;

    public UniversalContextualOnboardingViewModelImpl_Factory(InterfaceC83974a<UniversalOnboardingRepository> interfaceC83974a, InterfaceC83974a<OnboardingController> interfaceC83974a2, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a3, InterfaceC83974a<EGWebViewLauncher> interfaceC83974a4) {
        this.repositoryProvider = interfaceC83974a;
        this.onboardingControllerProvider = interfaceC83974a2;
        this.rumTrackerProvider = interfaceC83974a3;
        this.egWebViewLauncherProvider = interfaceC83974a4;
    }

    public static UniversalContextualOnboardingViewModelImpl_Factory create(InterfaceC83974a<UniversalOnboardingRepository> interfaceC83974a, InterfaceC83974a<OnboardingController> interfaceC83974a2, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a3, InterfaceC83974a<EGWebViewLauncher> interfaceC83974a4) {
        return new UniversalContextualOnboardingViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static UniversalContextualOnboardingViewModelImpl newInstance(UniversalOnboardingRepository universalOnboardingRepository, OnboardingController onboardingController, InterfaceC72640c0 interfaceC72640c0, EGWebViewLauncher eGWebViewLauncher) {
        return new UniversalContextualOnboardingViewModelImpl(universalOnboardingRepository, onboardingController, interfaceC72640c0, eGWebViewLauncher);
    }

    @Override // xt3.InterfaceC83974a
    public UniversalContextualOnboardingViewModelImpl get() {
        return newInstance(this.repositoryProvider.get(), this.onboardingControllerProvider.get(), this.rumTrackerProvider.get(), this.egWebViewLauncherProvider.get());
    }
}
