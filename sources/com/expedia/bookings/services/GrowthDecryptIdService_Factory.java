package com.expedia.bookings.services;

import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class GrowthDecryptIdService_Factory implements InterfaceC86007c<GrowthDecryptIdService> {
    private final InterfaceC83974a<GrowthDecryptIdApi> apiProvider;
    private final InterfaceC83974a<AbstractC84087k0> dispatcherProvider;

    public GrowthDecryptIdService_Factory(InterfaceC83974a<GrowthDecryptIdApi> interfaceC83974a, InterfaceC83974a<AbstractC84087k0> interfaceC83974a2) {
        this.apiProvider = interfaceC83974a;
        this.dispatcherProvider = interfaceC83974a2;
    }

    public static GrowthDecryptIdService_Factory create(InterfaceC83974a<GrowthDecryptIdApi> interfaceC83974a, InterfaceC83974a<AbstractC84087k0> interfaceC83974a2) {
        return new GrowthDecryptIdService_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static GrowthDecryptIdService newInstance(GrowthDecryptIdApi growthDecryptIdApi, AbstractC84087k0 abstractC84087k0) {
        return new GrowthDecryptIdService(growthDecryptIdApi, abstractC84087k0);
    }

    @Override // xt3.InterfaceC83974a
    public GrowthDecryptIdService get() {
        return newInstance(this.apiProvider.get(), this.dispatcherProvider.get());
    }
}
