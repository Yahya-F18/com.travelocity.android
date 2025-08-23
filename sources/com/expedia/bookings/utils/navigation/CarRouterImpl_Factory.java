package com.expedia.bookings.utils.navigation;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.car.utils.CarsIntentProvider;
import com.expedia.bookings.features.FeatureSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CarRouterImpl_Factory implements InterfaceC86007c<CarRouterImpl> {
    private final InterfaceC83974a<CarsIntentProvider> carsIntentProvider;
    private final InterfaceC83974a<FeatureSource> featureSourceProvider;
    private final InterfaceC83974a<PointOfSaleSource> posSourceProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public CarRouterImpl_Factory(InterfaceC83974a<PointOfSaleSource> interfaceC83974a, InterfaceC83974a<FeatureSource> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3, InterfaceC83974a<CarsIntentProvider> interfaceC83974a4) {
        this.posSourceProvider = interfaceC83974a;
        this.featureSourceProvider = interfaceC83974a2;
        this.stringSourceProvider = interfaceC83974a3;
        this.carsIntentProvider = interfaceC83974a4;
    }

    public static CarRouterImpl_Factory create(InterfaceC83974a<PointOfSaleSource> interfaceC83974a, InterfaceC83974a<FeatureSource> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3, InterfaceC83974a<CarsIntentProvider> interfaceC83974a4) {
        return new CarRouterImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static CarRouterImpl newInstance(PointOfSaleSource pointOfSaleSource, FeatureSource featureSource, StringSource stringSource, CarsIntentProvider carsIntentProvider) {
        return new CarRouterImpl(pointOfSaleSource, featureSource, stringSource, carsIntentProvider);
    }

    @Override // xt3.InterfaceC83974a
    public CarRouterImpl get() {
        return newInstance(this.posSourceProvider.get(), this.featureSourceProvider.get(), this.stringSourceProvider.get(), this.carsIntentProvider.get());
    }
}
