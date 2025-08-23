package com.expedia.bookings.dagger;

import com.expedia.bookings.universallogin.oneidentityonboarding.OneIdentityOnboardingService;
import com.expedia.bookings.universallogin.oneidentityonboarding.OneIdentityOnboardingServiceImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class OnboardingModule_ProvideOneIdentityOnboardingRepoFactory implements InterfaceC86007c<OneIdentityOnboardingService> {
    private final InterfaceC83974a<OneIdentityOnboardingServiceImpl> implProvider;
    private final OnboardingModule module;

    public OnboardingModule_ProvideOneIdentityOnboardingRepoFactory(OnboardingModule onboardingModule, InterfaceC83974a<OneIdentityOnboardingServiceImpl> interfaceC83974a) {
        this.module = onboardingModule;
        this.implProvider = interfaceC83974a;
    }

    public static OnboardingModule_ProvideOneIdentityOnboardingRepoFactory create(OnboardingModule onboardingModule, InterfaceC83974a<OneIdentityOnboardingServiceImpl> interfaceC83974a) {
        return new OnboardingModule_ProvideOneIdentityOnboardingRepoFactory(onboardingModule, interfaceC83974a);
    }

    public static OneIdentityOnboardingService provideOneIdentityOnboardingRepo(OnboardingModule onboardingModule, OneIdentityOnboardingServiceImpl oneIdentityOnboardingServiceImpl) {
        return (OneIdentityOnboardingService) C86010f.m270122e(onboardingModule.provideOneIdentityOnboardingRepo(oneIdentityOnboardingServiceImpl));
    }

    @Override // xt3.InterfaceC83974a
    public OneIdentityOnboardingService get() {
        return provideOneIdentityOnboardingRepo(this.module, this.implProvider.get());
    }
}
