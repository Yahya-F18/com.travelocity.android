package com.expedia.bookings.tracking;

import com.expedia.analytics.legacy.AdTrackingApi;
import com.expedia.bookings.server.EndpointProviderInterface;
import ws3.AbstractC80857y;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class AdImpressionTrackingImpl_Factory implements InterfaceC86007c<AdImpressionTrackingImpl> {
    private final InterfaceC83974a<AdTrackingApi> adTrackingApiProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<AbstractC80857y> observeOnProvider;
    private final InterfaceC83974a<AbstractC80857y> subscribeOnProvider;

    public AdImpressionTrackingImpl_Factory(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<AdTrackingApi> interfaceC83974a2, InterfaceC83974a<AbstractC80857y> interfaceC83974a3, InterfaceC83974a<AbstractC80857y> interfaceC83974a4) {
        this.endpointProvider = interfaceC83974a;
        this.adTrackingApiProvider = interfaceC83974a2;
        this.observeOnProvider = interfaceC83974a3;
        this.subscribeOnProvider = interfaceC83974a4;
    }

    public static AdImpressionTrackingImpl_Factory create(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<AdTrackingApi> interfaceC83974a2, InterfaceC83974a<AbstractC80857y> interfaceC83974a3, InterfaceC83974a<AbstractC80857y> interfaceC83974a4) {
        return new AdImpressionTrackingImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static AdImpressionTrackingImpl newInstance(EndpointProviderInterface endpointProviderInterface, AdTrackingApi adTrackingApi, AbstractC80857y abstractC80857y, AbstractC80857y abstractC80857y2) {
        return new AdImpressionTrackingImpl(endpointProviderInterface, adTrackingApi, abstractC80857y, abstractC80857y2);
    }

    @Override // xt3.InterfaceC83974a
    public AdImpressionTrackingImpl get() {
        return newInstance(this.endpointProvider.get(), this.adTrackingApiProvider.get(), this.observeOnProvider.get(), this.subscribeOnProvider.get());
    }
}
