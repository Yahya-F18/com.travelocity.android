package com.expedia.bookings.server;

import android.content.Context;
import com.expedia.bookings.androidcommon.connectivity.NetworkConnectivity;
import com.expedia.bookings.androidcommon.startup.EntryPointTracker;
import com.expedia.bookings.utils.BroadCastReceiverUtil;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class NetworkConnectivityListener_Factory implements InterfaceC86007c<NetworkConnectivityListener> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<EntryPointTracker> entryPointTrackerProvider;
    private final InterfaceC83974a<NetworkConnectivityDispatcher> networkConnectivityDispatcherProvider;
    private final InterfaceC83974a<NetworkConnectivity> networkConnectivityProvider;
    private final InterfaceC83974a<BroadCastReceiverUtil> receiverUtilProvider;

    public NetworkConnectivityListener_Factory(InterfaceC83974a<NetworkConnectivityDispatcher> interfaceC83974a, InterfaceC83974a<NetworkConnectivity> interfaceC83974a2, InterfaceC83974a<Context> interfaceC83974a3, InterfaceC83974a<BroadCastReceiverUtil> interfaceC83974a4, InterfaceC83974a<EntryPointTracker> interfaceC83974a5) {
        this.networkConnectivityDispatcherProvider = interfaceC83974a;
        this.networkConnectivityProvider = interfaceC83974a2;
        this.contextProvider = interfaceC83974a3;
        this.receiverUtilProvider = interfaceC83974a4;
        this.entryPointTrackerProvider = interfaceC83974a5;
    }

    public static NetworkConnectivityListener_Factory create(InterfaceC83974a<NetworkConnectivityDispatcher> interfaceC83974a, InterfaceC83974a<NetworkConnectivity> interfaceC83974a2, InterfaceC83974a<Context> interfaceC83974a3, InterfaceC83974a<BroadCastReceiverUtil> interfaceC83974a4, InterfaceC83974a<EntryPointTracker> interfaceC83974a5) {
        return new NetworkConnectivityListener_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static NetworkConnectivityListener newInstance(NetworkConnectivityDispatcher networkConnectivityDispatcher, NetworkConnectivity networkConnectivity, Context context, BroadCastReceiverUtil broadCastReceiverUtil, EntryPointTracker entryPointTracker) {
        return new NetworkConnectivityListener(networkConnectivityDispatcher, networkConnectivity, context, broadCastReceiverUtil, entryPointTracker);
    }

    @Override // xt3.InterfaceC83974a
    public NetworkConnectivityListener get() {
        return newInstance(this.networkConnectivityDispatcherProvider.get(), this.networkConnectivityProvider.get(), this.contextProvider.get(), this.receiverUtilProvider.get(), this.entryPointTrackerProvider.get());
    }
}
