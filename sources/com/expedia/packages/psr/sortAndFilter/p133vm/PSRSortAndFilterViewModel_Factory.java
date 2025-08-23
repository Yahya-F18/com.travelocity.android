package com.expedia.packages.psr.sortAndFilter.p133vm;

import com.expedia.packages.psr.search.shared.PSRSortAndFilterSharedStateHandler;
import com.expedia.packages.psr.sortAndFilter.tracking.PSRSortAndFilterTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PSRSortAndFilterViewModel_Factory implements InterfaceC86007c<PSRSortAndFilterViewModel> {
    private final InterfaceC83974a<PSRSortAndFilterSharedStateHandler> sharedStateHandlerProvider;
    private final InterfaceC83974a<PSRSortAndFilterTracking> trackingProvider;

    public PSRSortAndFilterViewModel_Factory(InterfaceC83974a<PSRSortAndFilterSharedStateHandler> interfaceC83974a, InterfaceC83974a<PSRSortAndFilterTracking> interfaceC83974a2) {
        this.sharedStateHandlerProvider = interfaceC83974a;
        this.trackingProvider = interfaceC83974a2;
    }

    public static PSRSortAndFilterViewModel_Factory create(InterfaceC83974a<PSRSortAndFilterSharedStateHandler> interfaceC83974a, InterfaceC83974a<PSRSortAndFilterTracking> interfaceC83974a2) {
        return new PSRSortAndFilterViewModel_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static PSRSortAndFilterViewModel newInstance(PSRSortAndFilterSharedStateHandler pSRSortAndFilterSharedStateHandler, PSRSortAndFilterTracking pSRSortAndFilterTracking) {
        return new PSRSortAndFilterViewModel(pSRSortAndFilterSharedStateHandler, pSRSortAndFilterTracking);
    }

    @Override // xt3.InterfaceC83974a
    public PSRSortAndFilterViewModel get() {
        return newInstance(this.sharedStateHandlerProvider.get(), this.trackingProvider.get());
    }
}
