package com.expedia.bookings.car.utils;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CarDateTimeFormatterImpl_Factory implements InterfaceC86007c<CarDateTimeFormatterImpl> {
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;

    public CarDateTimeFormatterImpl_Factory(InterfaceC83974a<PointOfSaleSource> interfaceC83974a) {
        this.pointOfSaleSourceProvider = interfaceC83974a;
    }

    public static CarDateTimeFormatterImpl_Factory create(InterfaceC83974a<PointOfSaleSource> interfaceC83974a) {
        return new CarDateTimeFormatterImpl_Factory(interfaceC83974a);
    }

    public static CarDateTimeFormatterImpl newInstance(PointOfSaleSource pointOfSaleSource) {
        return new CarDateTimeFormatterImpl(pointOfSaleSource);
    }

    @Override // xt3.InterfaceC83974a
    public CarDateTimeFormatterImpl get() {
        return newInstance(this.pointOfSaleSourceProvider.get());
    }
}
