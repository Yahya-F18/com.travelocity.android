package com.expedia.bookings.data.sdui;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUIInlineNotificationFactoryImpl_Factory implements InterfaceC86007c<SDUIInlineNotificationFactoryImpl> {

    public static final class InstanceHolder {
        private static final SDUIInlineNotificationFactoryImpl_Factory INSTANCE = new SDUIInlineNotificationFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static SDUIInlineNotificationFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SDUIInlineNotificationFactoryImpl newInstance() {
        return new SDUIInlineNotificationFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public SDUIInlineNotificationFactoryImpl get() {
        return newInstance();
    }
}
