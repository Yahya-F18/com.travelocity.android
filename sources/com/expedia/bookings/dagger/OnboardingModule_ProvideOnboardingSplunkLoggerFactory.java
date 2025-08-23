package com.expedia.bookings.dagger;

import com.expedia.bookings.loyalty.onboarding.onboardinglogger.OnboardingLogger;
import com.expedia.bookings.loyalty.onboarding.onboardinglogger.OnboardingSplunkLogger;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class OnboardingModule_ProvideOnboardingSplunkLoggerFactory implements InterfaceC86007c<OnboardingLogger> {
    private final OnboardingModule module;
    private final InterfaceC83974a<OnboardingSplunkLogger> onboardingSplunkLoggerProvider;

    public OnboardingModule_ProvideOnboardingSplunkLoggerFactory(OnboardingModule onboardingModule, InterfaceC83974a<OnboardingSplunkLogger> interfaceC83974a) {
        this.module = onboardingModule;
        this.onboardingSplunkLoggerProvider = interfaceC83974a;
    }

    public static OnboardingModule_ProvideOnboardingSplunkLoggerFactory create(OnboardingModule onboardingModule, InterfaceC83974a<OnboardingSplunkLogger> interfaceC83974a) {
        return new OnboardingModule_ProvideOnboardingSplunkLoggerFactory(onboardingModule, interfaceC83974a);
    }

    public static OnboardingLogger provideOnboardingSplunkLogger(OnboardingModule onboardingModule, OnboardingSplunkLogger onboardingSplunkLogger) {
        return (OnboardingLogger) C86010f.m270122e(onboardingModule.provideOnboardingSplunkLogger(onboardingSplunkLogger));
    }

    @Override // xt3.InterfaceC83974a
    public OnboardingLogger get() {
        return provideOnboardingSplunkLogger(this.module, this.onboardingSplunkLoggerProvider.get());
    }
}
