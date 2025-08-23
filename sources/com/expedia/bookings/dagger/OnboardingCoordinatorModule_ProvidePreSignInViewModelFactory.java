package com.expedia.bookings.dagger;

import com.expedia.bookings.loyalty.onboarding.presignin.PreSignInViewModel;
import com.expedia.bookings.loyalty.onboarding.presignin.PreSignInViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class OnboardingCoordinatorModule_ProvidePreSignInViewModelFactory implements InterfaceC86007c<PreSignInViewModel> {
    private final OnboardingCoordinatorModule module;
    private final InterfaceC83974a<PreSignInViewModelImpl> viewModelProvider;

    public OnboardingCoordinatorModule_ProvidePreSignInViewModelFactory(OnboardingCoordinatorModule onboardingCoordinatorModule, InterfaceC83974a<PreSignInViewModelImpl> interfaceC83974a) {
        this.module = onboardingCoordinatorModule;
        this.viewModelProvider = interfaceC83974a;
    }

    public static OnboardingCoordinatorModule_ProvidePreSignInViewModelFactory create(OnboardingCoordinatorModule onboardingCoordinatorModule, InterfaceC83974a<PreSignInViewModelImpl> interfaceC83974a) {
        return new OnboardingCoordinatorModule_ProvidePreSignInViewModelFactory(onboardingCoordinatorModule, interfaceC83974a);
    }

    public static PreSignInViewModel providePreSignInViewModel(OnboardingCoordinatorModule onboardingCoordinatorModule, PreSignInViewModelImpl preSignInViewModelImpl) {
        return (PreSignInViewModel) C86010f.m270122e(onboardingCoordinatorModule.providePreSignInViewModel(preSignInViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public PreSignInViewModel get() {
        return providePreSignInViewModel(this.module, this.viewModelProvider.get());
    }
}
