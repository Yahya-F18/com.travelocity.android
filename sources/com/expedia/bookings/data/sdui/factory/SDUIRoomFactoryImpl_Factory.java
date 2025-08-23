package com.expedia.bookings.data.sdui.factory;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUIRoomFactoryImpl_Factory implements InterfaceC86007c<SDUIRoomFactoryImpl> {

    public static final class InstanceHolder {
        private static final SDUIRoomFactoryImpl_Factory INSTANCE = new SDUIRoomFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static SDUIRoomFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SDUIRoomFactoryImpl newInstance() {
        return new SDUIRoomFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public SDUIRoomFactoryImpl get() {
        return newInstance();
    }
}
