package com.expedia.bookings.dagger;

import com.expedia.bookings.loyalty.nondismissiblebanner.NonDismissibleBannerViewModel;
import com.expedia.bookings.loyalty.nondismissiblebanner.NonDismissibleBannerViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class OnboardingModule_ProvidesNonDismissibleBannerViewModelFactory implements InterfaceC86007c<NonDismissibleBannerViewModel> {
    private final OnboardingModule module;
    private final InterfaceC83974a<NonDismissibleBannerViewModelImpl> viewModelProvider;

    public OnboardingModule_ProvidesNonDismissibleBannerViewModelFactory(OnboardingModule onboardingModule, InterfaceC83974a<NonDismissibleBannerViewModelImpl> interfaceC83974a) {
        this.module = onboardingModule;
        this.viewModelProvider = interfaceC83974a;
    }

    public static OnboardingModule_ProvidesNonDismissibleBannerViewModelFactory create(OnboardingModule onboardingModule, InterfaceC83974a<NonDismissibleBannerViewModelImpl> interfaceC83974a) {
        return new OnboardingModule_ProvidesNonDismissibleBannerViewModelFactory(onboardingModule, interfaceC83974a);
    }

    public static NonDismissibleBannerViewModel providesNonDismissibleBannerViewModel(OnboardingModule onboardingModule, NonDismissibleBannerViewModelImpl nonDismissibleBannerViewModelImpl) {
        return (NonDismissibleBannerViewModel) C86010f.m270122e(onboardingModule.providesNonDismissibleBannerViewModel(nonDismissibleBannerViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public NonDismissibleBannerViewModel get() {
        return providesNonDismissibleBannerViewModel(this.module, this.viewModelProvider.get());
    }
}
