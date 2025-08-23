package com.expedia.bookings.androidcommon.connectivity;

import android.net.ConnectivityManager;
import com.expedia.bookings.androidcommon.permissions.PermissionsCheckSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AndroidNetworkConnectivity_Factory implements InterfaceC86007c<AndroidNetworkConnectivity> {
    private final InterfaceC83974a<ConnectivityManager> connectivityManagerProvider;
    private final InterfaceC83974a<PermissionsCheckSource> permissionsCheckSourceProvider;
    private final InterfaceC83974a<SystemServiceProvider> systemServiceProvider;

    public AndroidNetworkConnectivity_Factory(InterfaceC83974a<ConnectivityManager> interfaceC83974a, InterfaceC83974a<SystemServiceProvider> interfaceC83974a2, InterfaceC83974a<PermissionsCheckSource> interfaceC83974a3) {
        this.connectivityManagerProvider = interfaceC83974a;
        this.systemServiceProvider = interfaceC83974a2;
        this.permissionsCheckSourceProvider = interfaceC83974a3;
    }

    public static AndroidNetworkConnectivity_Factory create(InterfaceC83974a<ConnectivityManager> interfaceC83974a, InterfaceC83974a<SystemServiceProvider> interfaceC83974a2, InterfaceC83974a<PermissionsCheckSource> interfaceC83974a3) {
        return new AndroidNetworkConnectivity_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static AndroidNetworkConnectivity newInstance(ConnectivityManager connectivityManager, SystemServiceProvider systemServiceProvider, PermissionsCheckSource permissionsCheckSource) {
        return new AndroidNetworkConnectivity(connectivityManager, systemServiceProvider, permissionsCheckSource);
    }

    @Override // xt3.InterfaceC83974a
    public AndroidNetworkConnectivity get() {
        return newInstance(this.connectivityManagerProvider.get(), this.systemServiceProvider.get(), this.permissionsCheckSourceProvider.get());
    }
}
