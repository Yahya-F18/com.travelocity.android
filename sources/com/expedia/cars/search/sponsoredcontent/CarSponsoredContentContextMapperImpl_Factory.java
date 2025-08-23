package com.expedia.cars.search.sponsoredcontent;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CarSponsoredContentContextMapperImpl_Factory implements InterfaceC86007c<CarSponsoredContentContextMapperImpl> {

    public static final class InstanceHolder {
        private static final CarSponsoredContentContextMapperImpl_Factory INSTANCE = new CarSponsoredContentContextMapperImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static CarSponsoredContentContextMapperImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CarSponsoredContentContextMapperImpl newInstance() {
        return new CarSponsoredContentContextMapperImpl();
    }

    @Override // xt3.InterfaceC83974a
    public CarSponsoredContentContextMapperImpl get() {
        return newInstance();
    }
}
