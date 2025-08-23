package com.expedia.bookings.data.sdui.factory;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUIParagraphFactoryImpl_Factory implements InterfaceC86007c<SDUIParagraphFactoryImpl> {

    public static final class InstanceHolder {
        private static final SDUIParagraphFactoryImpl_Factory INSTANCE = new SDUIParagraphFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static SDUIParagraphFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SDUIParagraphFactoryImpl newInstance() {
        return new SDUIParagraphFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public SDUIParagraphFactoryImpl get() {
        return newInstance();
    }
}
