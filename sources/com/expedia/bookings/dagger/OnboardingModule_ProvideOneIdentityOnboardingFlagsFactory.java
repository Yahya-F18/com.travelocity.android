package com.expedia.bookings.dagger;

import com.expedia.bookings.loyalty.onboarding.oneidentityonboarding.OneIdentityOnboardingFlags;
import com.expedia.bookings.loyalty.onboarding.oneidentityonboarding.OneIdentityOnboardingFlagsImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class OnboardingModule_ProvideOneIdentityOnboardingFlagsFactory implements InterfaceC86007c<OneIdentityOnboardingFlags> {
    private final InterfaceC83974a<OneIdentityOnboardingFlagsImpl> implProvider;
    private final OnboardingModule module;

    public OnboardingModule_ProvideOneIdentityOnboardingFlagsFactory(OnboardingModule onboardingModule, InterfaceC83974a<OneIdentityOnboardingFlagsImpl> interfaceC83974a) {
        this.module = onboardingModule;
        this.implProvider = interfaceC83974a;
    }

    public static OnboardingModule_ProvideOneIdentityOnboardingFlagsFactory create(OnboardingModule onboardingModule, InterfaceC83974a<OneIdentityOnboardingFlagsImpl> interfaceC83974a) {
        return new OnboardingModule_ProvideOneIdentityOnboardingFlagsFactory(onboardingModule, interfaceC83974a);
    }

    public static OneIdentityOnboardingFlags provideOneIdentityOnboardingFlags(OnboardingModule onboardingModule, OneIdentityOnboardingFlagsImpl oneIdentityOnboardingFlagsImpl) {
        return (OneIdentityOnboardingFlags) C86010f.m270122e(onboardingModule.provideOneIdentityOnboardingFlags(oneIdentityOnboardingFlagsImpl));
    }

    @Override // xt3.InterfaceC83974a
    public OneIdentityOnboardingFlags get() {
        return provideOneIdentityOnboardingFlags(this.module, this.implProvider.get());
    }
}
