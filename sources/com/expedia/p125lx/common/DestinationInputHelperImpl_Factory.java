package com.expedia.p125lx.common;

import yr3.InterfaceC86007c;

/* loaded from: classes2.dex */
public final class DestinationInputHelperImpl_Factory implements InterfaceC86007c<DestinationInputHelperImpl> {

    public static final class InstanceHolder {
        private static final DestinationInputHelperImpl_Factory INSTANCE = new DestinationInputHelperImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static DestinationInputHelperImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DestinationInputHelperImpl newInstance() {
        return new DestinationInputHelperImpl();
    }

    @Override // xt3.InterfaceC83974a
    public DestinationInputHelperImpl get() {
        return newInstance();
    }
}
