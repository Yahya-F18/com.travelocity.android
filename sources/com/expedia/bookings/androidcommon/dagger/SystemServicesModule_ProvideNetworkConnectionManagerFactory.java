package com.expedia.bookings.androidcommon.dagger;

import android.net.ConnectivityManager;
import com.expedia.bookings.utils.network.NetworkConnectionManager;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class SystemServicesModule_ProvideNetworkConnectionManagerFactory implements InterfaceC86007c<NetworkConnectionManager> {
    private final InterfaceC83974a<ConnectivityManager> connectivityManagerProvider;

    public SystemServicesModule_ProvideNetworkConnectionManagerFactory(InterfaceC83974a<ConnectivityManager> interfaceC83974a) {
        this.connectivityManagerProvider = interfaceC83974a;
    }

    public static SystemServicesModule_ProvideNetworkConnectionManagerFactory create(InterfaceC83974a<ConnectivityManager> interfaceC83974a) {
        return new SystemServicesModule_ProvideNetworkConnectionManagerFactory(interfaceC83974a);
    }

    public static NetworkConnectionManager provideNetworkConnectionManager(ConnectivityManager connectivityManager) {
        return (NetworkConnectionManager) C86010f.m270122e(SystemServicesModule.INSTANCE.provideNetworkConnectionManager(connectivityManager));
    }

    @Override // xt3.InterfaceC83974a
    public NetworkConnectionManager get() {
        return provideNetworkConnectionManager(this.connectivityManagerProvider.get());
    }
}
