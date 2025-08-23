package com.expedia.bookings.sdui.factory;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class EGComponentsRecyclerViewAdapterFactoryImpl_Factory implements InterfaceC86007c<EGComponentsRecyclerViewAdapterFactoryImpl> {

    public static final class InstanceHolder {
        private static final EGComponentsRecyclerViewAdapterFactoryImpl_Factory INSTANCE = new EGComponentsRecyclerViewAdapterFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static EGComponentsRecyclerViewAdapterFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static EGComponentsRecyclerViewAdapterFactoryImpl newInstance() {
        return new EGComponentsRecyclerViewAdapterFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public EGComponentsRecyclerViewAdapterFactoryImpl get() {
        return newInstance();
    }
}
