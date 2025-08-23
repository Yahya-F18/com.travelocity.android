package com.expedia.p125lx.searchresults.viewmodel;

import com.expedia.bookings.androidcommon.navigation.TripsNavigationEventProducer;
import com.expedia.bookings.androidcommon.trips.TripsNavUtils;
import com.expedia.bookings.androidcommon.trips.TripsViewDataHandler;
import com.expedia.p125lx.dependency.LXDependencySource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class LXResultsActivityViewModel_Factory implements InterfaceC86007c<LXResultsActivityViewModel> {
    private final InterfaceC83974a<LXDependencySource> lxDependencySourceProvider;
    private final InterfaceC83974a<TripsNavUtils> tripsNavUtilsProvider;
    private final InterfaceC83974a<TripsNavigationEventProducer> tripsNavigationEventProducerProvider;
    private final InterfaceC83974a<TripsViewDataHandler> tripsViewDataHandlerProvider;

    public LXResultsActivityViewModel_Factory(InterfaceC83974a<LXDependencySource> interfaceC83974a, InterfaceC83974a<TripsViewDataHandler> interfaceC83974a2, InterfaceC83974a<TripsNavigationEventProducer> interfaceC83974a3, InterfaceC83974a<TripsNavUtils> interfaceC83974a4) {
        this.lxDependencySourceProvider = interfaceC83974a;
        this.tripsViewDataHandlerProvider = interfaceC83974a2;
        this.tripsNavigationEventProducerProvider = interfaceC83974a3;
        this.tripsNavUtilsProvider = interfaceC83974a4;
    }

    public static LXResultsActivityViewModel_Factory create(InterfaceC83974a<LXDependencySource> interfaceC83974a, InterfaceC83974a<TripsViewDataHandler> interfaceC83974a2, InterfaceC83974a<TripsNavigationEventProducer> interfaceC83974a3, InterfaceC83974a<TripsNavUtils> interfaceC83974a4) {
        return new LXResultsActivityViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static LXResultsActivityViewModel newInstance(LXDependencySource lXDependencySource, TripsViewDataHandler tripsViewDataHandler, TripsNavigationEventProducer tripsNavigationEventProducer, TripsNavUtils tripsNavUtils) {
        return new LXResultsActivityViewModel(lXDependencySource, tripsViewDataHandler, tripsNavigationEventProducer, tripsNavUtils);
    }

    @Override // xt3.InterfaceC83974a
    public LXResultsActivityViewModel get() {
        return newInstance(this.lxDependencySourceProvider.get(), this.tripsViewDataHandlerProvider.get(), this.tripsNavigationEventProducerProvider.get(), this.tripsNavUtilsProvider.get());
    }
}
