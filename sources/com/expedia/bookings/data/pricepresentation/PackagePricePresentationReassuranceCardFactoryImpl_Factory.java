package com.expedia.bookings.data.pricepresentation;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PackagePricePresentationReassuranceCardFactoryImpl_Factory implements InterfaceC86007c<PackagePricePresentationReassuranceCardFactoryImpl> {

    public static final class InstanceHolder {
        private static final PackagePricePresentationReassuranceCardFactoryImpl_Factory INSTANCE = new PackagePricePresentationReassuranceCardFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static PackagePricePresentationReassuranceCardFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PackagePricePresentationReassuranceCardFactoryImpl newInstance() {
        return new PackagePricePresentationReassuranceCardFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public PackagePricePresentationReassuranceCardFactoryImpl get() {
        return newInstance();
    }
}
