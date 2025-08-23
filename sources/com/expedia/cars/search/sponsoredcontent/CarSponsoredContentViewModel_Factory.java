package com.expedia.cars.search.sponsoredcontent;

import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.bookings.androidcommon.sponsoredcontent.MesoEventCollectorDataSource;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.cars.analytics.CarsTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CarSponsoredContentViewModel_Factory implements InterfaceC86007c<CarSponsoredContentViewModel> {
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<CarSponsoredContentContextMapper> carSponsoredContentContextMapperProvider;
    private final InterfaceC83974a<CarsTracking> interstitialAdTrackingProvider;
    private final InterfaceC83974a<MesoEventCollectorDataSource> mesoEventCollectorDataSourceProvider;
    private final InterfaceC83974a<RemoteLogger> remoteLoggerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public CarSponsoredContentViewModel_Factory(InterfaceC83974a<CarSponsoredContentContextMapper> interfaceC83974a, InterfaceC83974a<BuildConfigProvider> interfaceC83974a2, InterfaceC83974a<CarsTracking> interfaceC83974a3, InterfaceC83974a<MesoEventCollectorDataSource> interfaceC83974a4, InterfaceC83974a<RemoteLogger> interfaceC83974a5, InterfaceC83974a<TnLEvaluator> interfaceC83974a6) {
        this.carSponsoredContentContextMapperProvider = interfaceC83974a;
        this.buildConfigProvider = interfaceC83974a2;
        this.interstitialAdTrackingProvider = interfaceC83974a3;
        this.mesoEventCollectorDataSourceProvider = interfaceC83974a4;
        this.remoteLoggerProvider = interfaceC83974a5;
        this.tnLEvaluatorProvider = interfaceC83974a6;
    }

    public static CarSponsoredContentViewModel_Factory create(InterfaceC83974a<CarSponsoredContentContextMapper> interfaceC83974a, InterfaceC83974a<BuildConfigProvider> interfaceC83974a2, InterfaceC83974a<CarsTracking> interfaceC83974a3, InterfaceC83974a<MesoEventCollectorDataSource> interfaceC83974a4, InterfaceC83974a<RemoteLogger> interfaceC83974a5, InterfaceC83974a<TnLEvaluator> interfaceC83974a6) {
        return new CarSponsoredContentViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static CarSponsoredContentViewModel newInstance(CarSponsoredContentContextMapper carSponsoredContentContextMapper, BuildConfigProvider buildConfigProvider, CarsTracking carsTracking, MesoEventCollectorDataSource mesoEventCollectorDataSource, RemoteLogger remoteLogger, TnLEvaluator tnLEvaluator) {
        return new CarSponsoredContentViewModel(carSponsoredContentContextMapper, buildConfigProvider, carsTracking, mesoEventCollectorDataSource, remoteLogger, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public CarSponsoredContentViewModel get() {
        return newInstance(this.carSponsoredContentContextMapperProvider.get(), this.buildConfigProvider.get(), this.interstitialAdTrackingProvider.get(), this.mesoEventCollectorDataSourceProvider.get(), this.remoteLoggerProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
