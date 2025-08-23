package com.expedia.packages.udp.tracking;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesUdpPageLoadTrackingImpl_Factory implements InterfaceC86007c<PackagesUdpPageLoadTrackingImpl> {

    public static final class InstanceHolder {
        private static final PackagesUdpPageLoadTrackingImpl_Factory INSTANCE = new PackagesUdpPageLoadTrackingImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static PackagesUdpPageLoadTrackingImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PackagesUdpPageLoadTrackingImpl newInstance() {
        return new PackagesUdpPageLoadTrackingImpl();
    }

    @Override // xt3.InterfaceC83974a
    public PackagesUdpPageLoadTrackingImpl get() {
        return newInstance();
    }
}
