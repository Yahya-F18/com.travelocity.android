package com.expedia.bookings.dagger;

import com.expedia.bookings.loyalty.onboarding.presignin.PreSignInRepository;
import com.expedia.bookings.loyalty.onboarding.presignin.PreSignInRepositoryImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class OnboardingCoordinatorModule_ProvidePreSignInRepositoryFactory implements InterfaceC86007c<PreSignInRepository> {
    private final OnboardingCoordinatorModule module;
    private final InterfaceC83974a<PreSignInRepositoryImpl> repositoryProvider;

    public OnboardingCoordinatorModule_ProvidePreSignInRepositoryFactory(OnboardingCoordinatorModule onboardingCoordinatorModule, InterfaceC83974a<PreSignInRepositoryImpl> interfaceC83974a) {
        this.module = onboardingCoordinatorModule;
        this.repositoryProvider = interfaceC83974a;
    }

    public static OnboardingCoordinatorModule_ProvidePreSignInRepositoryFactory create(OnboardingCoordinatorModule onboardingCoordinatorModule, InterfaceC83974a<PreSignInRepositoryImpl> interfaceC83974a) {
        return new OnboardingCoordinatorModule_ProvidePreSignInRepositoryFactory(onboardingCoordinatorModule, interfaceC83974a);
    }

    public static PreSignInRepository providePreSignInRepository(OnboardingCoordinatorModule onboardingCoordinatorModule, PreSignInRepositoryImpl preSignInRepositoryImpl) {
        return (PreSignInRepository) C86010f.m270122e(onboardingCoordinatorModule.providePreSignInRepository(preSignInRepositoryImpl));
    }

    @Override // xt3.InterfaceC83974a
    public PreSignInRepository get() {
        return providePreSignInRepository(this.module, this.repositoryProvider.get());
    }
}
