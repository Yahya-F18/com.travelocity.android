package com.expedia.bookings.loyalty.onboarding.universalonboarding;

import com.expedia.bookings.androidcommon.viewmodel.ViewModelFactory;
import com.expedia.bookings.loyalty.onboarding.onboardinglogger.OnboardingSplunkLogger;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes4.dex */
public final class UniversalOnboardingWelcomeScreenActivity_MembersInjector implements InterfaceC53110b<UniversalOnboardingWelcomeScreenActivity> {
    private final InterfaceC83974a<OnboardingSplunkLogger> onboardingSplunkLoggerProvider;
    private final InterfaceC83974a<UniversalOnboardingWelcomeScreenViewModel> universalOnboardingActivityViewModelProvider;
    private final InterfaceC83974a<ViewModelFactory> viewModelFactoryProvider;

    public UniversalOnboardingWelcomeScreenActivity_MembersInjector(InterfaceC83974a<ViewModelFactory> interfaceC83974a, InterfaceC83974a<UniversalOnboardingWelcomeScreenViewModel> interfaceC83974a2, InterfaceC83974a<OnboardingSplunkLogger> interfaceC83974a3) {
        this.viewModelFactoryProvider = interfaceC83974a;
        this.universalOnboardingActivityViewModelProvider = interfaceC83974a2;
        this.onboardingSplunkLoggerProvider = interfaceC83974a3;
    }

    public static InterfaceC53110b<UniversalOnboardingWelcomeScreenActivity> create(InterfaceC83974a<ViewModelFactory> interfaceC83974a, InterfaceC83974a<UniversalOnboardingWelcomeScreenViewModel> interfaceC83974a2, InterfaceC83974a<OnboardingSplunkLogger> interfaceC83974a3) {
        return new UniversalOnboardingWelcomeScreenActivity_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static void injectOnboardingSplunkLogger(UniversalOnboardingWelcomeScreenActivity universalOnboardingWelcomeScreenActivity, OnboardingSplunkLogger onboardingSplunkLogger) {
        universalOnboardingWelcomeScreenActivity.onboardingSplunkLogger = onboardingSplunkLogger;
    }

    public static void injectUniversalOnboardingActivityViewModelProvider(UniversalOnboardingWelcomeScreenActivity universalOnboardingWelcomeScreenActivity, InterfaceC83974a<UniversalOnboardingWelcomeScreenViewModel> interfaceC83974a) {
        universalOnboardingWelcomeScreenActivity.universalOnboardingActivityViewModelProvider = interfaceC83974a;
    }

    public static void injectViewModelFactory(UniversalOnboardingWelcomeScreenActivity universalOnboardingWelcomeScreenActivity, ViewModelFactory viewModelFactory) {
        universalOnboardingWelcomeScreenActivity.viewModelFactory = viewModelFactory;
    }

    public void injectMembers(UniversalOnboardingWelcomeScreenActivity universalOnboardingWelcomeScreenActivity) {
        injectViewModelFactory(universalOnboardingWelcomeScreenActivity, this.viewModelFactoryProvider.get());
        injectUniversalOnboardingActivityViewModelProvider(universalOnboardingWelcomeScreenActivity, this.universalOnboardingActivityViewModelProvider);
        injectOnboardingSplunkLogger(universalOnboardingWelcomeScreenActivity, this.onboardingSplunkLoggerProvider.get());
    }
}
