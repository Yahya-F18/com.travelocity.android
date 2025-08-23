package com.expedia.bookings.dagger;

import com.expedia.bookings.loyalty.nondismissiblebanner.NonDismissibleBannerRepository;
import com.expedia.bookings.loyalty.nondismissiblebanner.NonDismissibleBannerRepositoryImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class OnboardingModule_ProvidesNonDismissibleBannerRepositoryFactory implements InterfaceC86007c<NonDismissibleBannerRepository> {
    private final OnboardingModule module;
    private final InterfaceC83974a<NonDismissibleBannerRepositoryImpl> nonDismissibleBannerRepositoryProvider;

    public OnboardingModule_ProvidesNonDismissibleBannerRepositoryFactory(OnboardingModule onboardingModule, InterfaceC83974a<NonDismissibleBannerRepositoryImpl> interfaceC83974a) {
        this.module = onboardingModule;
        this.nonDismissibleBannerRepositoryProvider = interfaceC83974a;
    }

    public static OnboardingModule_ProvidesNonDismissibleBannerRepositoryFactory create(OnboardingModule onboardingModule, InterfaceC83974a<NonDismissibleBannerRepositoryImpl> interfaceC83974a) {
        return new OnboardingModule_ProvidesNonDismissibleBannerRepositoryFactory(onboardingModule, interfaceC83974a);
    }

    public static NonDismissibleBannerRepository providesNonDismissibleBannerRepository(OnboardingModule onboardingModule, NonDismissibleBannerRepositoryImpl nonDismissibleBannerRepositoryImpl) {
        return (NonDismissibleBannerRepository) C86010f.m270122e(onboardingModule.providesNonDismissibleBannerRepository(nonDismissibleBannerRepositoryImpl));
    }

    @Override // xt3.InterfaceC83974a
    public NonDismissibleBannerRepository get() {
        return providesNonDismissibleBannerRepository(this.module, this.nonDismissibleBannerRepositoryProvider.get());
    }
}
