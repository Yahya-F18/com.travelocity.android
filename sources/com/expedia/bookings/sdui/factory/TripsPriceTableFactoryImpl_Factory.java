package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsPriceTableFactoryImpl_Factory implements InterfaceC86007c<TripsPriceTableFactoryImpl> {
    private final InterfaceC83974a<NamedDrawableFinder> namedDrawableFinderProvider;
    private final InterfaceC83974a<IFetchResources> resourceSourceProvider;

    public TripsPriceTableFactoryImpl_Factory(InterfaceC83974a<IFetchResources> interfaceC83974a, InterfaceC83974a<NamedDrawableFinder> interfaceC83974a2) {
        this.resourceSourceProvider = interfaceC83974a;
        this.namedDrawableFinderProvider = interfaceC83974a2;
    }

    public static TripsPriceTableFactoryImpl_Factory create(InterfaceC83974a<IFetchResources> interfaceC83974a, InterfaceC83974a<NamedDrawableFinder> interfaceC83974a2) {
        return new TripsPriceTableFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static TripsPriceTableFactoryImpl newInstance(IFetchResources iFetchResources, NamedDrawableFinder namedDrawableFinder) {
        return new TripsPriceTableFactoryImpl(iFetchResources, namedDrawableFinder);
    }

    @Override // xt3.InterfaceC83974a
    public TripsPriceTableFactoryImpl get() {
        return newInstance(this.resourceSourceProvider.get(), this.namedDrawableFinderProvider.get());
    }
}
