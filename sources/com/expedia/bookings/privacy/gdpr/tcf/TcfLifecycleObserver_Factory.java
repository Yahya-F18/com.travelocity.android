package com.expedia.bookings.privacy.gdpr.tcf;

import android.content.Context;
import android.content.IntentFilter;
import com.expedia.bookings.androidcommon.receiver.TcfBroadcastReceiver;
import com.expedia.bookings.utils.BroadCastReceiverUtil;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TcfLifecycleObserver_Factory implements InterfaceC86007c<TcfLifecycleObserver> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<IntentFilter> intentFilterProvider;
    private final InterfaceC83974a<TcfBroadcastReceiver> receiverProvider;
    private final InterfaceC83974a<BroadCastReceiverUtil> receiverUtilProvider;

    public TcfLifecycleObserver_Factory(InterfaceC83974a<TcfBroadcastReceiver> interfaceC83974a, InterfaceC83974a<Context> interfaceC83974a2, InterfaceC83974a<IntentFilter> interfaceC83974a3, InterfaceC83974a<BroadCastReceiverUtil> interfaceC83974a4) {
        this.receiverProvider = interfaceC83974a;
        this.contextProvider = interfaceC83974a2;
        this.intentFilterProvider = interfaceC83974a3;
        this.receiverUtilProvider = interfaceC83974a4;
    }

    public static TcfLifecycleObserver_Factory create(InterfaceC83974a<TcfBroadcastReceiver> interfaceC83974a, InterfaceC83974a<Context> interfaceC83974a2, InterfaceC83974a<IntentFilter> interfaceC83974a3, InterfaceC83974a<BroadCastReceiverUtil> interfaceC83974a4) {
        return new TcfLifecycleObserver_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static TcfLifecycleObserver newInstance(TcfBroadcastReceiver tcfBroadcastReceiver, Context context, IntentFilter intentFilter, BroadCastReceiverUtil broadCastReceiverUtil) {
        return new TcfLifecycleObserver(tcfBroadcastReceiver, context, intentFilter, broadCastReceiverUtil);
    }

    @Override // xt3.InterfaceC83974a
    public TcfLifecycleObserver get() {
        return newInstance(this.receiverProvider.get(), this.contextProvider.get(), this.intentFilterProvider.get(), this.receiverUtilProvider.get());
    }
}
