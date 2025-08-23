package com.expedia.bookings.services;

import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import ws3.AbstractC80857y;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class AbacusServices_Factory implements InterfaceC86007c<AbacusServices> {
    private final InterfaceC83974a<AbacusApi> apiProvider;
    private final InterfaceC83974a<AbstractC80857y> observeOnProvider;
    private final InterfaceC83974a<IPOSInfoProvider> posInfoProvider;
    private final InterfaceC83974a<AbstractC80857y> subscribeOnProvider;

    public AbacusServices_Factory(InterfaceC83974a<AbacusApi> interfaceC83974a, InterfaceC83974a<AbstractC80857y> interfaceC83974a2, InterfaceC83974a<AbstractC80857y> interfaceC83974a3, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a4) {
        this.apiProvider = interfaceC83974a;
        this.observeOnProvider = interfaceC83974a2;
        this.subscribeOnProvider = interfaceC83974a3;
        this.posInfoProvider = interfaceC83974a4;
    }

    public static AbacusServices_Factory create(InterfaceC83974a<AbacusApi> interfaceC83974a, InterfaceC83974a<AbstractC80857y> interfaceC83974a2, InterfaceC83974a<AbstractC80857y> interfaceC83974a3, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a4) {
        return new AbacusServices_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static AbacusServices newInstance(AbacusApi abacusApi, AbstractC80857y abstractC80857y, AbstractC80857y abstractC80857y2, IPOSInfoProvider iPOSInfoProvider) {
        return new AbacusServices(abacusApi, abstractC80857y, abstractC80857y2, iPOSInfoProvider);
    }

    @Override // xt3.InterfaceC83974a
    public AbacusServices get() {
        return newInstance(this.apiProvider.get(), this.observeOnProvider.get(), this.subscribeOnProvider.get(), this.posInfoProvider.get());
    }
}
