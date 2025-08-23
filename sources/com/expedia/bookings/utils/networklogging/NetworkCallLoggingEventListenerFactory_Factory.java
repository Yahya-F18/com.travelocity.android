package com.expedia.bookings.utils.networklogging;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class NetworkCallLoggingEventListenerFactory_Factory implements InterfaceC86007c<NetworkCallLoggingEventListenerFactory> {
    private final InterfaceC83974a<NetworkCallLoggingUtils> networkCallLoggingUtilsProvider;

    public NetworkCallLoggingEventListenerFactory_Factory(InterfaceC83974a<NetworkCallLoggingUtils> interfaceC83974a) {
        this.networkCallLoggingUtilsProvider = interfaceC83974a;
    }

    public static NetworkCallLoggingEventListenerFactory_Factory create(InterfaceC83974a<NetworkCallLoggingUtils> interfaceC83974a) {
        return new NetworkCallLoggingEventListenerFactory_Factory(interfaceC83974a);
    }

    public static NetworkCallLoggingEventListenerFactory newInstance(NetworkCallLoggingUtils networkCallLoggingUtils) {
        return new NetworkCallLoggingEventListenerFactory(networkCallLoggingUtils);
    }

    @Override // xt3.InterfaceC83974a
    public NetworkCallLoggingEventListenerFactory get() {
        return newInstance(this.networkCallLoggingUtilsProvider.get());
    }
}
