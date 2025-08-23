package com.expedia.bookings.data.sdui.factory;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUIDatePickerFactoryImpl_Factory implements InterfaceC86007c<SDUIDatePickerFactoryImpl> {

    public static final class InstanceHolder {
        private static final SDUIDatePickerFactoryImpl_Factory INSTANCE = new SDUIDatePickerFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static SDUIDatePickerFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SDUIDatePickerFactoryImpl newInstance() {
        return new SDUIDatePickerFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public SDUIDatePickerFactoryImpl get() {
        return newInstance();
    }
}
