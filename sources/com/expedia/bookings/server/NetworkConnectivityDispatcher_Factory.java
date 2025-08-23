package com.expedia.bookings.server;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class NetworkConnectivityDispatcher_Factory implements InterfaceC86007c<NetworkConnectivityDispatcher> {

    public static final class InstanceHolder {
        private static final NetworkConnectivityDispatcher_Factory INSTANCE = new NetworkConnectivityDispatcher_Factory();

        private InstanceHolder() {
        }
    }

    public static NetworkConnectivityDispatcher_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static NetworkConnectivityDispatcher newInstance() {
        return new NetworkConnectivityDispatcher();
    }

    @Override // xt3.InterfaceC83974a
    public NetworkConnectivityDispatcher get() {
        return newInstance();
    }
}
