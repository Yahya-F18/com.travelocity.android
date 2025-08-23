package com.expedia.dealdiscovery.util;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class DealsTrackingChangeNotifierImpl_Factory implements InterfaceC86007c<DealsTrackingChangeNotifierImpl> {

    public static final class InstanceHolder {
        private static final DealsTrackingChangeNotifierImpl_Factory INSTANCE = new DealsTrackingChangeNotifierImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static DealsTrackingChangeNotifierImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DealsTrackingChangeNotifierImpl newInstance() {
        return new DealsTrackingChangeNotifierImpl();
    }

    @Override // xt3.InterfaceC83974a
    public DealsTrackingChangeNotifierImpl get() {
        return newInstance();
    }
}
