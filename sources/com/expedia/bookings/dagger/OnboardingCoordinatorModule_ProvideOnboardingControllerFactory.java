package com.expedia.bookings.dagger;

import com.expedia.bookings.loyalty.onboarding.OnboardingController;
import com.expedia.bookings.loyalty.onboarding.OnboardingControllerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class OnboardingCoordinatorModule_ProvideOnboardingControllerFactory implements InterfaceC86007c<OnboardingController> {
    private final InterfaceC83974a<OnboardingControllerImpl> implProvider;
    private final OnboardingCoordinatorModule module;

    public OnboardingCoordinatorModule_ProvideOnboardingControllerFactory(OnboardingCoordinatorModule onboardingCoordinatorModule, InterfaceC83974a<OnboardingControllerImpl> interfaceC83974a) {
        this.module = onboardingCoordinatorModule;
        this.implProvider = interfaceC83974a;
    }

    public static OnboardingCoordinatorModule_ProvideOnboardingControllerFactory create(OnboardingCoordinatorModule onboardingCoordinatorModule, InterfaceC83974a<OnboardingControllerImpl> interfaceC83974a) {
        return new OnboardingCoordinatorModule_ProvideOnboardingControllerFactory(onboardingCoordinatorModule, interfaceC83974a);
    }

    public static OnboardingController provideOnboardingController(OnboardingCoordinatorModule onboardingCoordinatorModule, OnboardingControllerImpl onboardingControllerImpl) {
        return (OnboardingController) C86010f.m270122e(onboardingCoordinatorModule.provideOnboardingController(onboardingControllerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public OnboardingController get() {
        return provideOnboardingController(this.module, this.implProvider.get());
    }
}
