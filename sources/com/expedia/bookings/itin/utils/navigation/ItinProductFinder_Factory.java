package com.expedia.bookings.itin.utils.navigation;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinProductFinder_Factory implements InterfaceC86007c<ItinProductFinder> {

    public static final class InstanceHolder {
        private static final ItinProductFinder_Factory INSTANCE = new ItinProductFinder_Factory();

        private InstanceHolder() {
        }
    }

    public static ItinProductFinder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ItinProductFinder newInstance() {
        return new ItinProductFinder();
    }

    @Override // xt3.InterfaceC83974a
    public ItinProductFinder get() {
        return newInstance();
    }
}
