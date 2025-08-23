package com.expedia.analytics.core;

import com.expedia.analytics.tracking.uisPrime.UISPrimeService;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class UisPrimeAnalyticsProvider_Factory implements InterfaceC86007c<UisPrimeAnalyticsProvider> {
    private final InterfaceC83974a<UISPrimeService> uisPrimeServiceProvider;

    public UisPrimeAnalyticsProvider_Factory(InterfaceC83974a<UISPrimeService> interfaceC83974a) {
        this.uisPrimeServiceProvider = interfaceC83974a;
    }

    public static UisPrimeAnalyticsProvider_Factory create(InterfaceC83974a<UISPrimeService> interfaceC83974a) {
        return new UisPrimeAnalyticsProvider_Factory(interfaceC83974a);
    }

    public static UisPrimeAnalyticsProvider newInstance(UISPrimeService uISPrimeService) {
        return new UisPrimeAnalyticsProvider(uISPrimeService);
    }

    @Override // xt3.InterfaceC83974a
    public UisPrimeAnalyticsProvider get() {
        return newInstance(this.uisPrimeServiceProvider.get());
    }
}
