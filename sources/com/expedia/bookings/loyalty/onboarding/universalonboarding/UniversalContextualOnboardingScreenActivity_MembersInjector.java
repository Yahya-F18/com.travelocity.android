package com.expedia.bookings.loyalty.onboarding.universalonboarding;

import com.expedia.bookings.androidcommon.viewmodel.ViewModelFactory;
import com.expedia.bookings.loyalty.onboarding.onboardinglogger.OnboardingSplunkLogger;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes4.dex */
public final class UniversalContextualOnboardingScreenActivity_MembersInjector implements InterfaceC53110b<UniversalContextualOnboardingScreenActivity> {
    private final InterfaceC83974a<OnboardingSplunkLogger> onboardingSplunkLoggerProvider;
    private final InterfaceC83974a<ViewModelFactory> viewModelFactoryProvider;
    private final InterfaceC83974a<UniversalContextualOnboardingViewModel> viewModelProvider;

    public UniversalContextualOnboardingScreenActivity_MembersInjector(InterfaceC83974a<ViewModelFactory> interfaceC83974a, InterfaceC83974a<UniversalContextualOnboardingViewModel> interfaceC83974a2, InterfaceC83974a<OnboardingSplunkLogger> interfaceC83974a3) {
        this.viewModelFactoryProvider = interfaceC83974a;
        this.viewModelProvider = interfaceC83974a2;
        this.onboardingSplunkLoggerProvider = interfaceC83974a3;
    }

    public static InterfaceC53110b<UniversalContextualOnboardingScreenActivity> create(InterfaceC83974a<ViewModelFactory> interfaceC83974a, InterfaceC83974a<UniversalContextualOnboardingViewModel> interfaceC83974a2, InterfaceC83974a<OnboardingSplunkLogger> interfaceC83974a3) {
        return new UniversalContextualOnboardingScreenActivity_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static void injectOnboardingSplunkLogger(UniversalContextualOnboardingScreenActivity universalContextualOnboardingScreenActivity, OnboardingSplunkLogger onboardingSplunkLogger) {
        universalContextualOnboardingScreenActivity.onboardingSplunkLogger = onboardingSplunkLogger;
    }

    public static void injectViewModelFactory(UniversalContextualOnboardingScreenActivity universalContextualOnboardingScreenActivity, ViewModelFactory viewModelFactory) {
        universalContextualOnboardingScreenActivity.viewModelFactory = viewModelFactory;
    }

    public static void injectViewModelProvider(UniversalContextualOnboardingScreenActivity universalContextualOnboardingScreenActivity, InterfaceC83974a<UniversalContextualOnboardingViewModel> interfaceC83974a) {
        universalContextualOnboardingScreenActivity.viewModelProvider = interfaceC83974a;
    }

    public void injectMembers(UniversalContextualOnboardingScreenActivity universalContextualOnboardingScreenActivity) {
        injectViewModelFactory(universalContextualOnboardingScreenActivity, this.viewModelFactoryProvider.get());
        injectViewModelProvider(universalContextualOnboardingScreenActivity, this.viewModelProvider);
        injectOnboardingSplunkLogger(universalContextualOnboardingScreenActivity, this.onboardingSplunkLoggerProvider.get());
    }
}
