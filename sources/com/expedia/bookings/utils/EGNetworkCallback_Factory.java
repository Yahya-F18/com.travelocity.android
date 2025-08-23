package com.expedia.bookings.utils;

import com.expedia.bookings.androidcommon.utils.network.EGNetworkStatusObserver;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class EGNetworkCallback_Factory implements InterfaceC86007c<EGNetworkCallback> {
    private final InterfaceC83974a<EGNetworkStatusObserver> networkStatusObserverProvider;

    public EGNetworkCallback_Factory(InterfaceC83974a<EGNetworkStatusObserver> interfaceC83974a) {
        this.networkStatusObserverProvider = interfaceC83974a;
    }

    public static EGNetworkCallback_Factory create(InterfaceC83974a<EGNetworkStatusObserver> interfaceC83974a) {
        return new EGNetworkCallback_Factory(interfaceC83974a);
    }

    public static EGNetworkCallback newInstance(EGNetworkStatusObserver eGNetworkStatusObserver) {
        return new EGNetworkCallback(eGNetworkStatusObserver);
    }

    @Override // xt3.InterfaceC83974a
    public EGNetworkCallback get() {
        return newInstance(this.networkStatusObserverProvider.get());
    }
}
