package com.expedia.hotels.search.travelgraph;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.services.travelgraph.TravelGraphServices;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class TravelGraphViewModel_Factory implements InterfaceC86007c<TravelGraphViewModel> {
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<TravelGraphServices> travelGraphServicesProvider;

    public TravelGraphViewModel_Factory(InterfaceC83974a<TravelGraphServices> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2) {
        this.travelGraphServicesProvider = interfaceC83974a;
        this.pointOfSaleSourceProvider = interfaceC83974a2;
    }

    public static TravelGraphViewModel_Factory create(InterfaceC83974a<TravelGraphServices> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2) {
        return new TravelGraphViewModel_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static TravelGraphViewModel newInstance(TravelGraphServices travelGraphServices, PointOfSaleSource pointOfSaleSource) {
        return new TravelGraphViewModel(travelGraphServices, pointOfSaleSource);
    }

    @Override // xt3.InterfaceC83974a
    public TravelGraphViewModel get() {
        return newInstance(this.travelGraphServicesProvider.get(), this.pointOfSaleSourceProvider.get());
    }
}
