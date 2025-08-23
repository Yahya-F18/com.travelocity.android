package com.expedia.destination;

import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class DestinationDeeplinkRouter_Factory implements InterfaceC86007c<DestinationDeeplinkRouter> {
    private final InterfaceC83974a<INavUtilsWrapper> navUtilsWrapperProvider;

    public DestinationDeeplinkRouter_Factory(InterfaceC83974a<INavUtilsWrapper> interfaceC83974a) {
        this.navUtilsWrapperProvider = interfaceC83974a;
    }

    public static DestinationDeeplinkRouter_Factory create(InterfaceC83974a<INavUtilsWrapper> interfaceC83974a) {
        return new DestinationDeeplinkRouter_Factory(interfaceC83974a);
    }

    public static DestinationDeeplinkRouter newInstance(INavUtilsWrapper iNavUtilsWrapper) {
        return new DestinationDeeplinkRouter(iNavUtilsWrapper);
    }

    @Override // xt3.InterfaceC83974a
    public DestinationDeeplinkRouter get() {
        return newInstance(this.navUtilsWrapperProvider.get());
    }
}
