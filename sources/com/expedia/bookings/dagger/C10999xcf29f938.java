package com.expedia.bookings.dagger;

import com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenViewModel;
import com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.OnboardingModule_ProvidesUniversalOnboardingWelcomeScreenViewModelFactory */
/* loaded from: classes4.dex */
public final class C10999xcf29f938 implements InterfaceC86007c<UniversalOnboardingWelcomeScreenViewModel> {
    private final OnboardingModule module;
    private final InterfaceC83974a<UniversalOnboardingWelcomeScreenViewModelImpl> viewModelProvider;

    public C10999xcf29f938(OnboardingModule onboardingModule, InterfaceC83974a<UniversalOnboardingWelcomeScreenViewModelImpl> interfaceC83974a) {
        this.module = onboardingModule;
        this.viewModelProvider = interfaceC83974a;
    }

    public static C10999xcf29f938 create(OnboardingModule onboardingModule, InterfaceC83974a<UniversalOnboardingWelcomeScreenViewModelImpl> interfaceC83974a) {
        return new C10999xcf29f938(onboardingModule, interfaceC83974a);
    }

    public static UniversalOnboardingWelcomeScreenViewModel providesUniversalOnboardingWelcomeScreenViewModel(OnboardingModule onboardingModule, UniversalOnboardingWelcomeScreenViewModelImpl universalOnboardingWelcomeScreenViewModelImpl) {
        return (UniversalOnboardingWelcomeScreenViewModel) C86010f.m270122e(onboardingModule.providesUniversalOnboardingWelcomeScreenViewModel(universalOnboardingWelcomeScreenViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public UniversalOnboardingWelcomeScreenViewModel get() {
        return providesUniversalOnboardingWelcomeScreenViewModel(this.module, this.viewModelProvider.get());
    }
}
