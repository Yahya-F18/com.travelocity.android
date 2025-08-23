package com.expedia.bookings.data.sdui.factory;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUIStepInputConfigFactoryImpl_Factory implements InterfaceC86007c<SDUIStepInputConfigFactoryImpl> {

    public static final class InstanceHolder {
        private static final SDUIStepInputConfigFactoryImpl_Factory INSTANCE = new SDUIStepInputConfigFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static SDUIStepInputConfigFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SDUIStepInputConfigFactoryImpl newInstance() {
        return new SDUIStepInputConfigFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public SDUIStepInputConfigFactoryImpl get() {
        return newInstance();
    }
}
