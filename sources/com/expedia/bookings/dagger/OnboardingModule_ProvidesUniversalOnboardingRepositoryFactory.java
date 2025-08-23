package com.expedia.bookings.dagger;

import com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingRepository;
import com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingRepositoryImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class OnboardingModule_ProvidesUniversalOnboardingRepositoryFactory implements InterfaceC86007c<UniversalOnboardingRepository> {
    private final OnboardingModule module;
    private final InterfaceC83974a<UniversalOnboardingRepositoryImpl> repositoryProvider;

    public OnboardingModule_ProvidesUniversalOnboardingRepositoryFactory(OnboardingModule onboardingModule, InterfaceC83974a<UniversalOnboardingRepositoryImpl> interfaceC83974a) {
        this.module = onboardingModule;
        this.repositoryProvider = interfaceC83974a;
    }

    public static OnboardingModule_ProvidesUniversalOnboardingRepositoryFactory create(OnboardingModule onboardingModule, InterfaceC83974a<UniversalOnboardingRepositoryImpl> interfaceC83974a) {
        return new OnboardingModule_ProvidesUniversalOnboardingRepositoryFactory(onboardingModule, interfaceC83974a);
    }

    public static UniversalOnboardingRepository providesUniversalOnboardingRepository(OnboardingModule onboardingModule, UniversalOnboardingRepositoryImpl universalOnboardingRepositoryImpl) {
        return (UniversalOnboardingRepository) C86010f.m270122e(onboardingModule.providesUniversalOnboardingRepository(universalOnboardingRepositoryImpl));
    }

    @Override // xt3.InterfaceC83974a
    public UniversalOnboardingRepository get() {
        return providesUniversalOnboardingRepository(this.module, this.repositoryProvider.get());
    }
}
