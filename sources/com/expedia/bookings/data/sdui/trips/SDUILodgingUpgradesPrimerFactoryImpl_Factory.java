package com.expedia.bookings.data.sdui.trips;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUILodgingUpgradesPrimerFactoryImpl_Factory implements InterfaceC86007c<SDUILodgingUpgradesPrimerFactoryImpl> {

    public static final class InstanceHolder {
        private static final SDUILodgingUpgradesPrimerFactoryImpl_Factory INSTANCE = new SDUILodgingUpgradesPrimerFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static SDUILodgingUpgradesPrimerFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SDUILodgingUpgradesPrimerFactoryImpl newInstance() {
        return new SDUILodgingUpgradesPrimerFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public SDUILodgingUpgradesPrimerFactoryImpl get() {
        return newInstance();
    }
}
