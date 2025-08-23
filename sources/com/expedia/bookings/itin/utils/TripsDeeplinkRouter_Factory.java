package com.expedia.bookings.itin.utils;

import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripsDeeplinkRouter_Factory implements InterfaceC86007c<TripsDeeplinkRouter> {
    private final InterfaceC83974a<INavUtilsWrapper> navUtilsProvider;

    public TripsDeeplinkRouter_Factory(InterfaceC83974a<INavUtilsWrapper> interfaceC83974a) {
        this.navUtilsProvider = interfaceC83974a;
    }

    public static TripsDeeplinkRouter_Factory create(InterfaceC83974a<INavUtilsWrapper> interfaceC83974a) {
        return new TripsDeeplinkRouter_Factory(interfaceC83974a);
    }

    public static TripsDeeplinkRouter newInstance(INavUtilsWrapper iNavUtilsWrapper) {
        return new TripsDeeplinkRouter(iNavUtilsWrapper);
    }

    @Override // xt3.InterfaceC83974a
    public TripsDeeplinkRouter get() {
        return newInstance(this.navUtilsProvider.get());
    }
}
