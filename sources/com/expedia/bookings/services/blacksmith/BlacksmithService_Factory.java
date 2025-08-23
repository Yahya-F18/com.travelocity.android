package com.expedia.bookings.services.blacksmith;

import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import ws3.AbstractC80857y;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class BlacksmithService_Factory implements InterfaceC86007c<BlacksmithService> {
    private final InterfaceC83974a<BlacksmithApi> blacksmithApiProvider;
    private final InterfaceC83974a<AbstractC80857y> observeOnProvider;
    private final InterfaceC83974a<IPOSInfoProvider> posInfoProvider;
    private final InterfaceC83974a<AbstractC80857y> subscribeOnProvider;

    public BlacksmithService_Factory(InterfaceC83974a<BlacksmithApi> interfaceC83974a, InterfaceC83974a<AbstractC80857y> interfaceC83974a2, InterfaceC83974a<AbstractC80857y> interfaceC83974a3, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a4) {
        this.blacksmithApiProvider = interfaceC83974a;
        this.observeOnProvider = interfaceC83974a2;
        this.subscribeOnProvider = interfaceC83974a3;
        this.posInfoProvider = interfaceC83974a4;
    }

    public static BlacksmithService_Factory create(InterfaceC83974a<BlacksmithApi> interfaceC83974a, InterfaceC83974a<AbstractC80857y> interfaceC83974a2, InterfaceC83974a<AbstractC80857y> interfaceC83974a3, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a4) {
        return new BlacksmithService_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static BlacksmithService newInstance(BlacksmithApi blacksmithApi, AbstractC80857y abstractC80857y, AbstractC80857y abstractC80857y2, IPOSInfoProvider iPOSInfoProvider) {
        return new BlacksmithService(blacksmithApi, abstractC80857y, abstractC80857y2, iPOSInfoProvider);
    }

    @Override // xt3.InterfaceC83974a
    public BlacksmithService get() {
        return newInstance(this.blacksmithApiProvider.get(), this.observeOnProvider.get(), this.subscribeOnProvider.get(), this.posInfoProvider.get());
    }
}
