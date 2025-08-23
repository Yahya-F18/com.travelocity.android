package com.expedia.bookings.services;

import com.expedia.bookings.utils.GrowthAppContext;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class NewGrowthSharingService_Factory implements InterfaceC86007c<NewGrowthSharingService> {
    private final InterfaceC83974a<NewGrowthShareApi> apiProvider;
    private final InterfaceC83974a<GrowthAppContext> contextProvider;
    private final InterfaceC83974a<AbstractC84087k0> dispatcherProvider;

    public NewGrowthSharingService_Factory(InterfaceC83974a<NewGrowthShareApi> interfaceC83974a, InterfaceC83974a<GrowthAppContext> interfaceC83974a2, InterfaceC83974a<AbstractC84087k0> interfaceC83974a3) {
        this.apiProvider = interfaceC83974a;
        this.contextProvider = interfaceC83974a2;
        this.dispatcherProvider = interfaceC83974a3;
    }

    public static NewGrowthSharingService_Factory create(InterfaceC83974a<NewGrowthShareApi> interfaceC83974a, InterfaceC83974a<GrowthAppContext> interfaceC83974a2, InterfaceC83974a<AbstractC84087k0> interfaceC83974a3) {
        return new NewGrowthSharingService_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static NewGrowthSharingService newInstance(NewGrowthShareApi newGrowthShareApi, GrowthAppContext growthAppContext, AbstractC84087k0 abstractC84087k0) {
        return new NewGrowthSharingService(newGrowthShareApi, growthAppContext, abstractC84087k0);
    }

    @Override // xt3.InterfaceC83974a
    public NewGrowthSharingService get() {
        return newInstance(this.apiProvider.get(), this.contextProvider.get(), this.dispatcherProvider.get());
    }
}
