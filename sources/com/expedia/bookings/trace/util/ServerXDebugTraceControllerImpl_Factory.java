package com.expedia.bookings.trace.util;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ServerXDebugTraceControllerImpl_Factory implements InterfaceC86007c<ServerXDebugTraceControllerImpl> {

    public static final class InstanceHolder {
        private static final ServerXDebugTraceControllerImpl_Factory INSTANCE = new ServerXDebugTraceControllerImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static ServerXDebugTraceControllerImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ServerXDebugTraceControllerImpl newInstance() {
        return new ServerXDebugTraceControllerImpl();
    }

    @Override // xt3.InterfaceC83974a
    public ServerXDebugTraceControllerImpl get() {
        return newInstance();
    }
}
