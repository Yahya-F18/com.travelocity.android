package com.expedia.flights.shared.tracking;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ExtensionUtil_Factory implements InterfaceC86007c<ExtensionUtil> {

    public static final class InstanceHolder {
        private static final ExtensionUtil_Factory INSTANCE = new ExtensionUtil_Factory();

        private InstanceHolder() {
        }
    }

    public static ExtensionUtil_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ExtensionUtil newInstance() {
        return new ExtensionUtil();
    }

    @Override // xt3.InterfaceC83974a
    public ExtensionUtil get() {
        return newInstance();
    }
}
