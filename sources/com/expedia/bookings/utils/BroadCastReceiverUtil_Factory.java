package com.expedia.bookings.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class BroadCastReceiverUtil_Factory implements InterfaceC86007c<BroadCastReceiverUtil> {

    public static final class InstanceHolder {
        private static final BroadCastReceiverUtil_Factory INSTANCE = new BroadCastReceiverUtil_Factory();

        private InstanceHolder() {
        }
    }

    public static BroadCastReceiverUtil_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static BroadCastReceiverUtil newInstance() {
        return new BroadCastReceiverUtil();
    }

    @Override // xt3.InterfaceC83974a
    public BroadCastReceiverUtil get() {
        return newInstance();
    }
}
