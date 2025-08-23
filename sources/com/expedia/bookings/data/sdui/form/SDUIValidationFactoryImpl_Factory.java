package com.expedia.bookings.data.sdui.form;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUIValidationFactoryImpl_Factory implements InterfaceC86007c<SDUIValidationFactoryImpl> {

    public static final class InstanceHolder {
        private static final SDUIValidationFactoryImpl_Factory INSTANCE = new SDUIValidationFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static SDUIValidationFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SDUIValidationFactoryImpl newInstance() {
        return new SDUIValidationFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public SDUIValidationFactoryImpl get() {
        return newInstance();
    }
}
