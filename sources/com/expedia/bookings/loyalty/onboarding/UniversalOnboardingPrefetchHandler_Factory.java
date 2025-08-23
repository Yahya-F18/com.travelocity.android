package com.expedia.bookings.loyalty.onboarding;

import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UniversalOnboardingPrefetchHandler_Factory implements InterfaceC86007c<UniversalOnboardingPrefetchHandler> {
    private final InterfaceC83974a<InterfaceC84103o0> ioScopeProvider;
    private final InterfaceC83974a<OnboardingSectionSource> onboardingSectionSourceProvider;

    public UniversalOnboardingPrefetchHandler_Factory(InterfaceC83974a<OnboardingSectionSource> interfaceC83974a, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a2) {
        this.onboardingSectionSourceProvider = interfaceC83974a;
        this.ioScopeProvider = interfaceC83974a2;
    }

    public static UniversalOnboardingPrefetchHandler_Factory create(InterfaceC83974a<OnboardingSectionSource> interfaceC83974a, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a2) {
        return new UniversalOnboardingPrefetchHandler_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static UniversalOnboardingPrefetchHandler newInstance(OnboardingSectionSource onboardingSectionSource, InterfaceC84103o0 interfaceC84103o0) {
        return new UniversalOnboardingPrefetchHandler(onboardingSectionSource, interfaceC84103o0);
    }

    @Override // xt3.InterfaceC83974a
    public UniversalOnboardingPrefetchHandler get() {
        return newInstance(this.onboardingSectionSourceProvider.get(), this.ioScopeProvider.get());
    }
}
