package com.expedia.bookings.dagger;

import com.expedia.bookings.universallogin.UniversalLoginAnalyticsProvider;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UniversalLoginModule_ProvideULTrackingProviderFactory implements InterfaceC86007c<UniversalLoginAnalyticsProvider> {
    private final UniversalLoginModule module;

    public UniversalLoginModule_ProvideULTrackingProviderFactory(UniversalLoginModule universalLoginModule) {
        this.module = universalLoginModule;
    }

    public static UniversalLoginModule_ProvideULTrackingProviderFactory create(UniversalLoginModule universalLoginModule) {
        return new UniversalLoginModule_ProvideULTrackingProviderFactory(universalLoginModule);
    }

    public static UniversalLoginAnalyticsProvider provideULTrackingProvider(UniversalLoginModule universalLoginModule) {
        return (UniversalLoginAnalyticsProvider) C86010f.m270122e(universalLoginModule.provideULTrackingProvider());
    }

    @Override // xt3.InterfaceC83974a
    public UniversalLoginAnalyticsProvider get() {
        return provideULTrackingProvider(this.module);
    }
}
