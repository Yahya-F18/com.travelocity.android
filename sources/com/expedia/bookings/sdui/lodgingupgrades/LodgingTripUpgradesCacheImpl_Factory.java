package com.expedia.bookings.sdui.lodgingupgrades;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class LodgingTripUpgradesCacheImpl_Factory implements InterfaceC86007c<LodgingTripUpgradesCacheImpl> {

    public static final class InstanceHolder {
        private static final LodgingTripUpgradesCacheImpl_Factory INSTANCE = new LodgingTripUpgradesCacheImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static LodgingTripUpgradesCacheImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static LodgingTripUpgradesCacheImpl newInstance() {
        return new LodgingTripUpgradesCacheImpl();
    }

    @Override // xt3.InterfaceC83974a
    public LodgingTripUpgradesCacheImpl get() {
        return newInstance();
    }
}
