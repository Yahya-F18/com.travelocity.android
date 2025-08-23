package com.expedia.bookings.dagger;

import com.expedia.analytics.legacy.omnitureData.AppAnalyticsFactory;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.universallogin.UniversalLoginClickStreamProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UniversalLoginModule_ProvideULClickStreamTrackingProviderFactory implements InterfaceC86007c<UniversalLoginClickStreamProvider> {
    private final InterfaceC83974a<AppAnalyticsFactory> appAnalyticsFactoryProvider;
    private final UniversalLoginModule module;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public UniversalLoginModule_ProvideULClickStreamTrackingProviderFactory(UniversalLoginModule universalLoginModule, InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<AppAnalyticsFactory> interfaceC83974a2) {
        this.module = universalLoginModule;
        this.tnLEvaluatorProvider = interfaceC83974a;
        this.appAnalyticsFactoryProvider = interfaceC83974a2;
    }

    public static UniversalLoginModule_ProvideULClickStreamTrackingProviderFactory create(UniversalLoginModule universalLoginModule, InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<AppAnalyticsFactory> interfaceC83974a2) {
        return new UniversalLoginModule_ProvideULClickStreamTrackingProviderFactory(universalLoginModule, interfaceC83974a, interfaceC83974a2);
    }

    public static UniversalLoginClickStreamProvider provideULClickStreamTrackingProvider(UniversalLoginModule universalLoginModule, TnLEvaluator tnLEvaluator, AppAnalyticsFactory appAnalyticsFactory) {
        return (UniversalLoginClickStreamProvider) C86010f.m270122e(universalLoginModule.provideULClickStreamTrackingProvider(tnLEvaluator, appAnalyticsFactory));
    }

    @Override // xt3.InterfaceC83974a
    public UniversalLoginClickStreamProvider get() {
        return provideULClickStreamTrackingProvider(this.module, this.tnLEvaluatorProvider.get(), this.appAnalyticsFactoryProvider.get());
    }
}
