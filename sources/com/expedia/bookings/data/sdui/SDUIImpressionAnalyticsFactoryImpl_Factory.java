package com.expedia.bookings.data.sdui;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUIImpressionAnalyticsFactoryImpl_Factory implements InterfaceC86007c<SDUIImpressionAnalyticsFactoryImpl> {
    private final InterfaceC83974a<SDUIClickstreamAnalyticsFactory> clickstreamAnalyticsFactoryProvider;
    private final InterfaceC83974a<SDUIImpressionUISPrimeAnalyticsFactory> uisPrimeAnalyticsFactoryProvider;

    public SDUIImpressionAnalyticsFactoryImpl_Factory(InterfaceC83974a<SDUIImpressionUISPrimeAnalyticsFactory> interfaceC83974a, InterfaceC83974a<SDUIClickstreamAnalyticsFactory> interfaceC83974a2) {
        this.uisPrimeAnalyticsFactoryProvider = interfaceC83974a;
        this.clickstreamAnalyticsFactoryProvider = interfaceC83974a2;
    }

    public static SDUIImpressionAnalyticsFactoryImpl_Factory create(InterfaceC83974a<SDUIImpressionUISPrimeAnalyticsFactory> interfaceC83974a, InterfaceC83974a<SDUIClickstreamAnalyticsFactory> interfaceC83974a2) {
        return new SDUIImpressionAnalyticsFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static SDUIImpressionAnalyticsFactoryImpl newInstance(SDUIImpressionUISPrimeAnalyticsFactory sDUIImpressionUISPrimeAnalyticsFactory, SDUIClickstreamAnalyticsFactory sDUIClickstreamAnalyticsFactory) {
        return new SDUIImpressionAnalyticsFactoryImpl(sDUIImpressionUISPrimeAnalyticsFactory, sDUIClickstreamAnalyticsFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUIImpressionAnalyticsFactoryImpl get() {
        return newInstance(this.uisPrimeAnalyticsFactoryProvider.get(), this.clickstreamAnalyticsFactoryProvider.get());
    }
}
