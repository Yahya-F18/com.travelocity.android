package com.expedia.bookings.universallogin;

import com.expedia.analytics.legacy.omnitureData.AppAnalyticsFactory;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class UniversalLoginClickStreamProvider_Factory implements InterfaceC86007c<UniversalLoginClickStreamProvider> {
    private final InterfaceC83974a<AppAnalyticsFactory> appAnalyticsFactoryProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public UniversalLoginClickStreamProvider_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<AppAnalyticsFactory> interfaceC83974a2) {
        this.tnLEvaluatorProvider = interfaceC83974a;
        this.appAnalyticsFactoryProvider = interfaceC83974a2;
    }

    public static UniversalLoginClickStreamProvider_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<AppAnalyticsFactory> interfaceC83974a2) {
        return new UniversalLoginClickStreamProvider_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static UniversalLoginClickStreamProvider newInstance(TnLEvaluator tnLEvaluator, AppAnalyticsFactory appAnalyticsFactory) {
        return new UniversalLoginClickStreamProvider(tnLEvaluator, appAnalyticsFactory);
    }

    @Override // xt3.InterfaceC83974a
    public UniversalLoginClickStreamProvider get() {
        return newInstance(this.tnLEvaluatorProvider.get(), this.appAnalyticsFactoryProvider.get());
    }
}
