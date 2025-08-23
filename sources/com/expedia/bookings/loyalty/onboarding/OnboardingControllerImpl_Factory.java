package com.expedia.bookings.loyalty.onboarding;

import com.expedia.bookings.launch.incentives.IncentivesProvider;
import com.expedia.bookings.launch.referral.RAFProvider;
import com.expedia.bookings.loyalty.onboarding.onboardinglogger.OnboardingSplunkLogger;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class OnboardingControllerImpl_Factory implements InterfaceC86007c<OnboardingControllerImpl> {
    private final InterfaceC83974a<IncentivesProvider> incentivesProvider;
    private final InterfaceC83974a<INavUtilsWrapper> navUtilsWrapperProvider;
    private final InterfaceC83974a<OnboardingSectionSource> onboardingSectionSourceProvider;
    private final InterfaceC83974a<OnboardingSplunkLogger> onboardingSplunkLoggerProvider;
    private final InterfaceC83974a<RAFProvider> rafProvider;

    public OnboardingControllerImpl_Factory(InterfaceC83974a<OnboardingSectionSource> interfaceC83974a, InterfaceC83974a<INavUtilsWrapper> interfaceC83974a2, InterfaceC83974a<IncentivesProvider> interfaceC83974a3, InterfaceC83974a<OnboardingSplunkLogger> interfaceC83974a4, InterfaceC83974a<RAFProvider> interfaceC83974a5) {
        this.onboardingSectionSourceProvider = interfaceC83974a;
        this.navUtilsWrapperProvider = interfaceC83974a2;
        this.incentivesProvider = interfaceC83974a3;
        this.onboardingSplunkLoggerProvider = interfaceC83974a4;
        this.rafProvider = interfaceC83974a5;
    }

    public static OnboardingControllerImpl_Factory create(InterfaceC83974a<OnboardingSectionSource> interfaceC83974a, InterfaceC83974a<INavUtilsWrapper> interfaceC83974a2, InterfaceC83974a<IncentivesProvider> interfaceC83974a3, InterfaceC83974a<OnboardingSplunkLogger> interfaceC83974a4, InterfaceC83974a<RAFProvider> interfaceC83974a5) {
        return new OnboardingControllerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static OnboardingControllerImpl newInstance(OnboardingSectionSource onboardingSectionSource, INavUtilsWrapper iNavUtilsWrapper, IncentivesProvider incentivesProvider, OnboardingSplunkLogger onboardingSplunkLogger, RAFProvider rAFProvider) {
        return new OnboardingControllerImpl(onboardingSectionSource, iNavUtilsWrapper, incentivesProvider, onboardingSplunkLogger, rAFProvider);
    }

    @Override // xt3.InterfaceC83974a
    public OnboardingControllerImpl get() {
        return newInstance(this.onboardingSectionSourceProvider.get(), this.navUtilsWrapperProvider.get(), this.incentivesProvider.get(), this.onboardingSplunkLoggerProvider.get(), this.rafProvider.get());
    }
}
