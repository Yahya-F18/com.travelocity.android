package com.expedia.hotels.map;

import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class HomeAwayMapCircleOptions_Factory implements InterfaceC86007c<HomeAwayMapCircleOptions> {
    private final InterfaceC83974a<IFetchResources> resourceSourceProvider;

    public HomeAwayMapCircleOptions_Factory(InterfaceC83974a<IFetchResources> interfaceC83974a) {
        this.resourceSourceProvider = interfaceC83974a;
    }

    public static HomeAwayMapCircleOptions_Factory create(InterfaceC83974a<IFetchResources> interfaceC83974a) {
        return new HomeAwayMapCircleOptions_Factory(interfaceC83974a);
    }

    public static HomeAwayMapCircleOptions newInstance(IFetchResources iFetchResources) {
        return new HomeAwayMapCircleOptions(iFetchResources);
    }

    @Override // xt3.InterfaceC83974a
    public HomeAwayMapCircleOptions get() {
        return newInstance(this.resourceSourceProvider.get());
    }
}
