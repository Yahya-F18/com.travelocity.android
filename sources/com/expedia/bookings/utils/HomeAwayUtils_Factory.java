package com.expedia.bookings.utils;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class HomeAwayUtils_Factory implements InterfaceC86007c<HomeAwayUtils> {
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;

    public HomeAwayUtils_Factory(InterfaceC83974a<PointOfSaleSource> interfaceC83974a) {
        this.pointOfSaleSourceProvider = interfaceC83974a;
    }

    public static HomeAwayUtils_Factory create(InterfaceC83974a<PointOfSaleSource> interfaceC83974a) {
        return new HomeAwayUtils_Factory(interfaceC83974a);
    }

    public static HomeAwayUtils newInstance(PointOfSaleSource pointOfSaleSource) {
        return new HomeAwayUtils(pointOfSaleSource);
    }

    @Override // xt3.InterfaceC83974a
    public HomeAwayUtils get() {
        return newInstance(this.pointOfSaleSourceProvider.get());
    }
}
