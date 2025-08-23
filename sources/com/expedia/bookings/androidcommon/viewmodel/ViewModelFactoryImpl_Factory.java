package com.expedia.bookings.androidcommon.viewmodel;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class ViewModelFactoryImpl_Factory implements InterfaceC86007c<ViewModelFactoryImpl> {

    public static final class InstanceHolder {
        private static final ViewModelFactoryImpl_Factory INSTANCE = new ViewModelFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static ViewModelFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ViewModelFactoryImpl newInstance() {
        return new ViewModelFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public ViewModelFactoryImpl get() {
        return newInstance();
    }
}
