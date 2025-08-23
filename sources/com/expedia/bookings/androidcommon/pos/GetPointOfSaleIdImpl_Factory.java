package com.expedia.bookings.androidcommon.pos;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class GetPointOfSaleIdImpl_Factory implements InterfaceC86007c<GetPointOfSaleIdImpl> {
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;

    public GetPointOfSaleIdImpl_Factory(InterfaceC83974a<PointOfSaleSource> interfaceC83974a) {
        this.pointOfSaleSourceProvider = interfaceC83974a;
    }

    public static GetPointOfSaleIdImpl_Factory create(InterfaceC83974a<PointOfSaleSource> interfaceC83974a) {
        return new GetPointOfSaleIdImpl_Factory(interfaceC83974a);
    }

    public static GetPointOfSaleIdImpl newInstance(PointOfSaleSource pointOfSaleSource) {
        return new GetPointOfSaleIdImpl(pointOfSaleSource);
    }

    @Override // xt3.InterfaceC83974a
    public GetPointOfSaleIdImpl get() {
        return newInstance(this.pointOfSaleSourceProvider.get());
    }
}
