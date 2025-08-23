package com.expedia.dealdiscovery.performance;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class DealDiscoveryKeyComponents_Factory implements InterfaceC86007c<DealDiscoveryKeyComponents> {

    public static final class InstanceHolder {
        private static final DealDiscoveryKeyComponents_Factory INSTANCE = new DealDiscoveryKeyComponents_Factory();

        private InstanceHolder() {
        }
    }

    public static DealDiscoveryKeyComponents_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DealDiscoveryKeyComponents newInstance() {
        return new DealDiscoveryKeyComponents();
    }

    @Override // xt3.InterfaceC83974a
    public DealDiscoveryKeyComponents get() {
        return newInstance();
    }
}
