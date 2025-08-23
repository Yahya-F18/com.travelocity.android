package com.expedia.bookings.utils;

import com.expedia.bookings.androidcommon.connectivity.NetworkConnectivity;
import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class EGNetworkStatusSubjectImpl_Factory implements InterfaceC86007c<EGNetworkStatusSubjectImpl> {
    private final InterfaceC83974a<NetworkConnectivity> networkConnectivityProvider;
    private final InterfaceC83974a<InterfaceC84103o0> scopeProvider;

    public EGNetworkStatusSubjectImpl_Factory(InterfaceC83974a<InterfaceC84103o0> interfaceC83974a, InterfaceC83974a<NetworkConnectivity> interfaceC83974a2) {
        this.scopeProvider = interfaceC83974a;
        this.networkConnectivityProvider = interfaceC83974a2;
    }

    public static EGNetworkStatusSubjectImpl_Factory create(InterfaceC83974a<InterfaceC84103o0> interfaceC83974a, InterfaceC83974a<NetworkConnectivity> interfaceC83974a2) {
        return new EGNetworkStatusSubjectImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static EGNetworkStatusSubjectImpl newInstance(InterfaceC84103o0 interfaceC84103o0, NetworkConnectivity networkConnectivity) {
        return new EGNetworkStatusSubjectImpl(interfaceC84103o0, networkConnectivity);
    }

    @Override // xt3.InterfaceC83974a
    public EGNetworkStatusSubjectImpl get() {
        return newInstance(this.scopeProvider.get(), this.networkConnectivityProvider.get());
    }
}
