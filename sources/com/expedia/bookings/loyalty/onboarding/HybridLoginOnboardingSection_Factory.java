package com.expedia.bookings.loyalty.onboarding;

import com.expedia.bookings.loyalty.onboarding.onekeyonboarding.OneKeyOnboardingFlags;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HybridLoginOnboardingSection_Factory implements InterfaceC86007c<HybridLoginOnboardingSection> {
    private final InterfaceC83974a<HybridLoginEligibilityProvider> hybridLoginEligibilityProvider;
    private final InterfaceC83974a<INavUtilsWrapper> navUtilsWrapperProvider;
    private final InterfaceC83974a<OneKeyOnboardingFlags> oneKeyOnboardingFlagsProvider;

    public HybridLoginOnboardingSection_Factory(InterfaceC83974a<INavUtilsWrapper> interfaceC83974a, InterfaceC83974a<OneKeyOnboardingFlags> interfaceC83974a2, InterfaceC83974a<HybridLoginEligibilityProvider> interfaceC83974a3) {
        this.navUtilsWrapperProvider = interfaceC83974a;
        this.oneKeyOnboardingFlagsProvider = interfaceC83974a2;
        this.hybridLoginEligibilityProvider = interfaceC83974a3;
    }

    public static HybridLoginOnboardingSection_Factory create(InterfaceC83974a<INavUtilsWrapper> interfaceC83974a, InterfaceC83974a<OneKeyOnboardingFlags> interfaceC83974a2, InterfaceC83974a<HybridLoginEligibilityProvider> interfaceC83974a3) {
        return new HybridLoginOnboardingSection_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static HybridLoginOnboardingSection newInstance(INavUtilsWrapper iNavUtilsWrapper, OneKeyOnboardingFlags oneKeyOnboardingFlags, HybridLoginEligibilityProvider hybridLoginEligibilityProvider) {
        return new HybridLoginOnboardingSection(iNavUtilsWrapper, oneKeyOnboardingFlags, hybridLoginEligibilityProvider);
    }

    @Override // xt3.InterfaceC83974a
    public HybridLoginOnboardingSection get() {
        return newInstance(this.navUtilsWrapperProvider.get(), this.oneKeyOnboardingFlagsProvider.get(), this.hybridLoginEligibilityProvider.get());
    }
}
