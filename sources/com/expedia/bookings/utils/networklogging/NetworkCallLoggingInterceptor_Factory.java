package com.expedia.bookings.utils.networklogging;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class NetworkCallLoggingInterceptor_Factory implements InterfaceC86007c<NetworkCallLoggingInterceptor> {
    private final InterfaceC83974a<NetworkCallLoggingUtils> networkCallLoggingUtilsProvider;

    public NetworkCallLoggingInterceptor_Factory(InterfaceC83974a<NetworkCallLoggingUtils> interfaceC83974a) {
        this.networkCallLoggingUtilsProvider = interfaceC83974a;
    }

    public static NetworkCallLoggingInterceptor_Factory create(InterfaceC83974a<NetworkCallLoggingUtils> interfaceC83974a) {
        return new NetworkCallLoggingInterceptor_Factory(interfaceC83974a);
    }

    public static NetworkCallLoggingInterceptor newInstance(NetworkCallLoggingUtils networkCallLoggingUtils) {
        return new NetworkCallLoggingInterceptor(networkCallLoggingUtils);
    }

    @Override // xt3.InterfaceC83974a
    public NetworkCallLoggingInterceptor get() {
        return newInstance(this.networkCallLoggingUtilsProvider.get());
    }
}
