package com.expedia.packages.hotels.details.sponsoredcontent;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackageHotelDetailsSponsoredContentMapperImpl_Factory implements InterfaceC86007c<PackageHotelDetailsSponsoredContentMapperImpl> {

    public static final class InstanceHolder {
        private static final PackageHotelDetailsSponsoredContentMapperImpl_Factory INSTANCE = new PackageHotelDetailsSponsoredContentMapperImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static PackageHotelDetailsSponsoredContentMapperImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PackageHotelDetailsSponsoredContentMapperImpl newInstance() {
        return new PackageHotelDetailsSponsoredContentMapperImpl();
    }

    @Override // xt3.InterfaceC83974a
    public PackageHotelDetailsSponsoredContentMapperImpl get() {
        return newInstance();
    }
}
