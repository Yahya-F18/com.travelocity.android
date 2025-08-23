package com.expedia.bookings.universallogin.arkose;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import v03.InterfaceC77012r;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ArkoseServiceImpl_Factory implements InterfaceC86007c<ArkoseServiceImpl> {
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<InterfaceC77012r> telemetryProvider;

    public ArkoseServiceImpl_Factory(InterfaceC83974a<InterfaceC77012r> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2) {
        this.telemetryProvider = interfaceC83974a;
        this.pointOfSaleSourceProvider = interfaceC83974a2;
    }

    public static ArkoseServiceImpl_Factory create(InterfaceC83974a<InterfaceC77012r> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2) {
        return new ArkoseServiceImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static ArkoseServiceImpl newInstance(InterfaceC77012r interfaceC77012r, PointOfSaleSource pointOfSaleSource) {
        return new ArkoseServiceImpl(interfaceC77012r, pointOfSaleSource);
    }

    @Override // xt3.InterfaceC83974a
    public ArkoseServiceImpl get() {
        return newInstance(this.telemetryProvider.get(), this.pointOfSaleSourceProvider.get());
    }
}
