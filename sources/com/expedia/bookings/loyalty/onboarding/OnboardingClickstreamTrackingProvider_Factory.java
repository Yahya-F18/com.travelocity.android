package com.expedia.bookings.loyalty.onboarding;

import tz2.InterfaceC74590v;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class OnboardingClickstreamTrackingProvider_Factory implements InterfaceC86007c<OnboardingClickstreamTrackingProvider> {
    private final InterfaceC83974a<InterfaceC74590v> trackingProvider;

    public OnboardingClickstreamTrackingProvider_Factory(InterfaceC83974a<InterfaceC74590v> interfaceC83974a) {
        this.trackingProvider = interfaceC83974a;
    }

    public static OnboardingClickstreamTrackingProvider_Factory create(InterfaceC83974a<InterfaceC74590v> interfaceC83974a) {
        return new OnboardingClickstreamTrackingProvider_Factory(interfaceC83974a);
    }

    public static OnboardingClickstreamTrackingProvider newInstance(InterfaceC74590v interfaceC74590v) {
        return new OnboardingClickstreamTrackingProvider(interfaceC74590v);
    }

    @Override // xt3.InterfaceC83974a
    public OnboardingClickstreamTrackingProvider get() {
        return newInstance(this.trackingProvider.get());
    }
}
