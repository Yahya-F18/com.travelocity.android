package com.expedia.bookings.dagger;

import com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalContextualOnboardingViewModel;
import com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalContextualOnboardingViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.OnboardingModule_ProvidesUniversalContextualOnboardingViewModelFactory */
/* loaded from: classes4.dex */
public final class C10998xc0518793 implements InterfaceC86007c<UniversalContextualOnboardingViewModel> {
    private final OnboardingModule module;
    private final InterfaceC83974a<UniversalContextualOnboardingViewModelImpl> viewModelProvider;

    public C10998xc0518793(OnboardingModule onboardingModule, InterfaceC83974a<UniversalContextualOnboardingViewModelImpl> interfaceC83974a) {
        this.module = onboardingModule;
        this.viewModelProvider = interfaceC83974a;
    }

    public static C10998xc0518793 create(OnboardingModule onboardingModule, InterfaceC83974a<UniversalContextualOnboardingViewModelImpl> interfaceC83974a) {
        return new C10998xc0518793(onboardingModule, interfaceC83974a);
    }

    public static UniversalContextualOnboardingViewModel providesUniversalContextualOnboardingViewModel(OnboardingModule onboardingModule, UniversalContextualOnboardingViewModelImpl universalContextualOnboardingViewModelImpl) {
        return (UniversalContextualOnboardingViewModel) C86010f.m270122e(onboardingModule.providesUniversalContextualOnboardingViewModel(universalContextualOnboardingViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public UniversalContextualOnboardingViewModel get() {
        return providesUniversalContextualOnboardingViewModel(this.module, this.viewModelProvider.get());
    }
}
