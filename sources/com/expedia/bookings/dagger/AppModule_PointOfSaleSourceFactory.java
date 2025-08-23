package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.data.pos.PointOfSaleProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_PointOfSaleSourceFactory implements InterfaceC86007c<PointOfSaleSource> {
    private final InterfaceC83974a<PointOfSaleProvider> pointOfSaleProvider;

    public AppModule_PointOfSaleSourceFactory(InterfaceC83974a<PointOfSaleProvider> interfaceC83974a) {
        this.pointOfSaleProvider = interfaceC83974a;
    }

    public static AppModule_PointOfSaleSourceFactory create(InterfaceC83974a<PointOfSaleProvider> interfaceC83974a) {
        return new AppModule_PointOfSaleSourceFactory(interfaceC83974a);
    }

    public static PointOfSaleSource pointOfSaleSource(PointOfSaleProvider pointOfSaleProvider) {
        return (PointOfSaleSource) C86010f.m270122e(AppModule.INSTANCE.pointOfSaleSource(pointOfSaleProvider));
    }

    @Override // xt3.InterfaceC83974a
    public PointOfSaleSource get() {
        return pointOfSaleSource(this.pointOfSaleProvider.get());
    }
}
