package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.car.utils.CarsIntentProvider;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.navigation.CarNavUtils;
import com.google.gson.C19427e;
import sh3.C68757b;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NavModule_ProvidesCarNavUtilsFactory implements InterfaceC86007c<CarNavUtils> {
    private final InterfaceC83974a<ABTestEvaluator> abTestEvaluatorProvider;
    private final InterfaceC83974a<CarsIntentProvider> carsIntentProvider;
    private final InterfaceC83974a<FeatureSource> featureSourceProvider;
    private final InterfaceC83974a<C19427e> gsonProvider;
    private final NavModule module;
    private final InterfaceC83974a<PersistenceProvider> persistenceProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<C68757b> searchEntryRouterProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public NavModule_ProvidesCarNavUtilsFactory(NavModule navModule, InterfaceC83974a<ABTestEvaluator> interfaceC83974a, InterfaceC83974a<FeatureSource> interfaceC83974a2, InterfaceC83974a<PointOfSaleSource> interfaceC83974a3, InterfaceC83974a<StringSource> interfaceC83974a4, InterfaceC83974a<PersistenceProvider> interfaceC83974a5, InterfaceC83974a<C19427e> interfaceC83974a6, InterfaceC83974a<SystemEventLogger> interfaceC83974a7, InterfaceC83974a<CarsIntentProvider> interfaceC83974a8, InterfaceC83974a<TnLEvaluator> interfaceC83974a9, InterfaceC83974a<C68757b> interfaceC83974a10) {
        this.module = navModule;
        this.abTestEvaluatorProvider = interfaceC83974a;
        this.featureSourceProvider = interfaceC83974a2;
        this.pointOfSaleSourceProvider = interfaceC83974a3;
        this.stringSourceProvider = interfaceC83974a4;
        this.persistenceProvider = interfaceC83974a5;
        this.gsonProvider = interfaceC83974a6;
        this.systemEventLoggerProvider = interfaceC83974a7;
        this.carsIntentProvider = interfaceC83974a8;
        this.tnLEvaluatorProvider = interfaceC83974a9;
        this.searchEntryRouterProvider = interfaceC83974a10;
    }

    public static NavModule_ProvidesCarNavUtilsFactory create(NavModule navModule, InterfaceC83974a<ABTestEvaluator> interfaceC83974a, InterfaceC83974a<FeatureSource> interfaceC83974a2, InterfaceC83974a<PointOfSaleSource> interfaceC83974a3, InterfaceC83974a<StringSource> interfaceC83974a4, InterfaceC83974a<PersistenceProvider> interfaceC83974a5, InterfaceC83974a<C19427e> interfaceC83974a6, InterfaceC83974a<SystemEventLogger> interfaceC83974a7, InterfaceC83974a<CarsIntentProvider> interfaceC83974a8, InterfaceC83974a<TnLEvaluator> interfaceC83974a9, InterfaceC83974a<C68757b> interfaceC83974a10) {
        return new NavModule_ProvidesCarNavUtilsFactory(navModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10);
    }

    public static CarNavUtils providesCarNavUtils(NavModule navModule, ABTestEvaluator aBTestEvaluator, FeatureSource featureSource, PointOfSaleSource pointOfSaleSource, StringSource stringSource, PersistenceProvider persistenceProvider, C19427e c19427e, SystemEventLogger systemEventLogger, CarsIntentProvider carsIntentProvider, TnLEvaluator tnLEvaluator, C68757b c68757b) {
        return (CarNavUtils) C86010f.m270122e(navModule.providesCarNavUtils(aBTestEvaluator, featureSource, pointOfSaleSource, stringSource, persistenceProvider, c19427e, systemEventLogger, carsIntentProvider, tnLEvaluator, c68757b));
    }

    @Override // xt3.InterfaceC83974a
    public CarNavUtils get() {
        return providesCarNavUtils(this.module, this.abTestEvaluatorProvider.get(), this.featureSourceProvider.get(), this.pointOfSaleSourceProvider.get(), this.stringSourceProvider.get(), this.persistenceProvider.get(), this.gsonProvider.get(), this.systemEventLoggerProvider.get(), this.carsIntentProvider.get(), this.tnLEvaluatorProvider.get(), this.searchEntryRouterProvider.get());
    }
}
