package com.expedia.bookings.analytics;

import com.expedia.analytics.legacy.LegacyUISPrimeProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class UISPrimeUserTraceIdFetcherImpl_Factory implements InterfaceC86007c<UISPrimeUserTraceIdFetcherImpl> {
    private final InterfaceC83974a<LegacyUISPrimeProvider> uisPrimeProvider;

    public UISPrimeUserTraceIdFetcherImpl_Factory(InterfaceC83974a<LegacyUISPrimeProvider> interfaceC83974a) {
        this.uisPrimeProvider = interfaceC83974a;
    }

    public static UISPrimeUserTraceIdFetcherImpl_Factory create(InterfaceC83974a<LegacyUISPrimeProvider> interfaceC83974a) {
        return new UISPrimeUserTraceIdFetcherImpl_Factory(interfaceC83974a);
    }

    public static UISPrimeUserTraceIdFetcherImpl newInstance(LegacyUISPrimeProvider legacyUISPrimeProvider) {
        return new UISPrimeUserTraceIdFetcherImpl(legacyUISPrimeProvider);
    }

    @Override // xt3.InterfaceC83974a
    public UISPrimeUserTraceIdFetcherImpl get() {
        return newInstance(this.uisPrimeProvider.get());
    }
}
