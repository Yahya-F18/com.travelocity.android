package com.expedia.bookings.androidcommon.utils.network;

import android.net.ConnectivityManager;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class NetworkUtilImpl_Factory implements InterfaceC86007c<NetworkUtilImpl> {
    private final InterfaceC83974a<ConnectivityManager> connectivityManagerProvider;

    public NetworkUtilImpl_Factory(InterfaceC83974a<ConnectivityManager> interfaceC83974a) {
        this.connectivityManagerProvider = interfaceC83974a;
    }

    public static NetworkUtilImpl_Factory create(InterfaceC83974a<ConnectivityManager> interfaceC83974a) {
        return new NetworkUtilImpl_Factory(interfaceC83974a);
    }

    public static NetworkUtilImpl newInstance(ConnectivityManager connectivityManager) {
        return new NetworkUtilImpl(connectivityManager);
    }

    @Override // xt3.InterfaceC83974a
    public NetworkUtilImpl get() {
        return newInstance(this.connectivityManagerProvider.get());
    }
}
