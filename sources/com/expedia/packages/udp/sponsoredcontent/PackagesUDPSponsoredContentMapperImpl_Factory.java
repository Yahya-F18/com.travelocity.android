package com.expedia.packages.udp.sponsoredcontent;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesUDPSponsoredContentMapperImpl_Factory implements InterfaceC86007c<PackagesUDPSponsoredContentMapperImpl> {

    public static final class InstanceHolder {
        private static final PackagesUDPSponsoredContentMapperImpl_Factory INSTANCE = new PackagesUDPSponsoredContentMapperImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static PackagesUDPSponsoredContentMapperImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PackagesUDPSponsoredContentMapperImpl newInstance() {
        return new PackagesUDPSponsoredContentMapperImpl();
    }

    @Override // xt3.InterfaceC83974a
    public PackagesUDPSponsoredContentMapperImpl get() {
        return newInstance();
    }
}
