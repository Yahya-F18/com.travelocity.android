package com.expedia.bookings.utils.navigation;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CruiseNavUtils_Factory implements InterfaceC86007c<CruiseNavUtils> {
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;

    public CruiseNavUtils_Factory(InterfaceC83974a<PointOfSaleSource> interfaceC83974a) {
        this.pointOfSaleSourceProvider = interfaceC83974a;
    }

    public static CruiseNavUtils_Factory create(InterfaceC83974a<PointOfSaleSource> interfaceC83974a) {
        return new CruiseNavUtils_Factory(interfaceC83974a);
    }

    public static CruiseNavUtils newInstance(PointOfSaleSource pointOfSaleSource) {
        return new CruiseNavUtils(pointOfSaleSource);
    }

    @Override // xt3.InterfaceC83974a
    public CruiseNavUtils get() {
        return newInstance(this.pointOfSaleSourceProvider.get());
    }
}
