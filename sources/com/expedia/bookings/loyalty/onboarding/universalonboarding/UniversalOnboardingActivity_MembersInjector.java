package com.expedia.bookings.loyalty.onboarding.universalonboarding;

import com.expedia.bookings.loyalty.onboarding.OnboardingClickstreamTrackingProvider;
import com.expedia.bookings.loyalty.onboarding.OnboardingController;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes4.dex */
public final class UniversalOnboardingActivity_MembersInjector implements InterfaceC53110b<UniversalOnboardingActivity> {
    private final InterfaceC83974a<OnboardingClickstreamTrackingProvider> onboardingClickstreamTrackingProvider;
    private final InterfaceC83974a<OnboardingController> onboardingControllerProvider;

    public UniversalOnboardingActivity_MembersInjector(InterfaceC83974a<OnboardingController> interfaceC83974a, InterfaceC83974a<OnboardingClickstreamTrackingProvider> interfaceC83974a2) {
        this.onboardingControllerProvider = interfaceC83974a;
        this.onboardingClickstreamTrackingProvider = interfaceC83974a2;
    }

    public static InterfaceC53110b<UniversalOnboardingActivity> create(InterfaceC83974a<OnboardingController> interfaceC83974a, InterfaceC83974a<OnboardingClickstreamTrackingProvider> interfaceC83974a2) {
        return new UniversalOnboardingActivity_MembersInjector(interfaceC83974a, interfaceC83974a2);
    }

    public static void injectOnboardingClickstreamTrackingProvider(UniversalOnboardingActivity universalOnboardingActivity, OnboardingClickstreamTrackingProvider onboardingClickstreamTrackingProvider) {
        universalOnboardingActivity.onboardingClickstreamTrackingProvider = onboardingClickstreamTrackingProvider;
    }

    public static void injectOnboardingController(UniversalOnboardingActivity universalOnboardingActivity, OnboardingController onboardingController) {
        universalOnboardingActivity.onboardingController = onboardingController;
    }

    public void injectMembers(UniversalOnboardingActivity universalOnboardingActivity) {
        injectOnboardingController(universalOnboardingActivity, this.onboardingControllerProvider.get());
        injectOnboardingClickstreamTrackingProvider(universalOnboardingActivity, this.onboardingClickstreamTrackingProvider.get());
    }
}
