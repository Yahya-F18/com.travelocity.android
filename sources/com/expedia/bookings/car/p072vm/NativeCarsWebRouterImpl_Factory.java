package com.expedia.bookings.car.p072vm;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NativeCarsWebRouterImpl_Factory implements InterfaceC86007c<NativeCarsWebRouterImpl> {

    public static final class InstanceHolder {
        private static final NativeCarsWebRouterImpl_Factory INSTANCE = new NativeCarsWebRouterImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static NativeCarsWebRouterImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static NativeCarsWebRouterImpl newInstance() {
        return new NativeCarsWebRouterImpl();
    }

    @Override // xt3.InterfaceC83974a
    public NativeCarsWebRouterImpl get() {
        return newInstance();
    }
}
