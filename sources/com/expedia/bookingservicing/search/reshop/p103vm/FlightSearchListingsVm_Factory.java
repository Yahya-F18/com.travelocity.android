package com.expedia.bookingservicing.search.reshop.p103vm;

import c62.C7574a;
import c62.C7575b;
import tz2.InterfaceC74590v;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightSearchListingsVm_Factory implements InterfaceC86007c<FlightSearchListingsVm> {
    private final InterfaceC83974a<C7574a> getLoadedListingQueryUseCaseProvider;
    private final InterfaceC83974a<C7575b> getLoadingQueryProvider;
    private final InterfaceC83974a<InterfaceC74590v> trackingProvider;

    public FlightSearchListingsVm_Factory(InterfaceC83974a<C7575b> interfaceC83974a, InterfaceC83974a<C7574a> interfaceC83974a2, InterfaceC83974a<InterfaceC74590v> interfaceC83974a3) {
        this.getLoadingQueryProvider = interfaceC83974a;
        this.getLoadedListingQueryUseCaseProvider = interfaceC83974a2;
        this.trackingProvider = interfaceC83974a3;
    }

    public static FlightSearchListingsVm_Factory create(InterfaceC83974a<C7575b> interfaceC83974a, InterfaceC83974a<C7574a> interfaceC83974a2, InterfaceC83974a<InterfaceC74590v> interfaceC83974a3) {
        return new FlightSearchListingsVm_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static FlightSearchListingsVm newInstance(C7575b c7575b, C7574a c7574a, InterfaceC74590v interfaceC74590v) {
        return new FlightSearchListingsVm(c7575b, c7574a, interfaceC74590v);
    }

    @Override // xt3.InterfaceC83974a
    public FlightSearchListingsVm get() {
        return newInstance(this.getLoadingQueryProvider.get(), this.getLoadedListingQueryUseCaseProvider.get(), this.trackingProvider.get());
    }
}
