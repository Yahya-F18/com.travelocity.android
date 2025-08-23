package com.expedia.legacy.utils;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class PackageTitleProvider_Factory implements InterfaceC86007c<PackageTitleProvider> {
    private final InterfaceC83974a<TnLEvaluator> egTnLEvaluatorProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;

    public PackageTitleProvider_Factory(InterfaceC83974a<PointOfSaleSource> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        this.pointOfSaleSourceProvider = interfaceC83974a;
        this.egTnLEvaluatorProvider = interfaceC83974a2;
    }

    public static PackageTitleProvider_Factory create(InterfaceC83974a<PointOfSaleSource> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        return new PackageTitleProvider_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static PackageTitleProvider newInstance(PointOfSaleSource pointOfSaleSource, TnLEvaluator tnLEvaluator) {
        return new PackageTitleProvider(pointOfSaleSource, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public PackageTitleProvider get() {
        return newInstance(this.pointOfSaleSourceProvider.get(), this.egTnLEvaluatorProvider.get());
    }
}
