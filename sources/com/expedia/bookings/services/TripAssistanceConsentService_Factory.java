package com.expedia.bookings.services;

import ws3.AbstractC80857y;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class TripAssistanceConsentService_Factory implements InterfaceC86007c<TripAssistanceConsentService> {
    private final InterfaceC83974a<TripAssistanceConsentServiceApi> apiProvider;
    private final InterfaceC83974a<AbstractC80857y> observeOnProvider;
    private final InterfaceC83974a<AbstractC80857y> subscribeOnProvider;

    public TripAssistanceConsentService_Factory(InterfaceC83974a<TripAssistanceConsentServiceApi> interfaceC83974a, InterfaceC83974a<AbstractC80857y> interfaceC83974a2, InterfaceC83974a<AbstractC80857y> interfaceC83974a3) {
        this.apiProvider = interfaceC83974a;
        this.observeOnProvider = interfaceC83974a2;
        this.subscribeOnProvider = interfaceC83974a3;
    }

    public static TripAssistanceConsentService_Factory create(InterfaceC83974a<TripAssistanceConsentServiceApi> interfaceC83974a, InterfaceC83974a<AbstractC80857y> interfaceC83974a2, InterfaceC83974a<AbstractC80857y> interfaceC83974a3) {
        return new TripAssistanceConsentService_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static TripAssistanceConsentService newInstance(TripAssistanceConsentServiceApi tripAssistanceConsentServiceApi, AbstractC80857y abstractC80857y, AbstractC80857y abstractC80857y2) {
        return new TripAssistanceConsentService(tripAssistanceConsentServiceApi, abstractC80857y, abstractC80857y2);
    }

    @Override // xt3.InterfaceC83974a
    public TripAssistanceConsentService get() {
        return newInstance(this.apiProvider.get(), this.observeOnProvider.get(), this.subscribeOnProvider.get());
    }
}
