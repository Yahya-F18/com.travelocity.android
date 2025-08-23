package com.expedia.bookings.engagement.appUpgrade;

import com.expedia.analytics.tracking.trace.BexTraceProvider;
import com.expedia.bookings.services.appUpgrade.AppUpgradeRemoteDataSource;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppUpgradeSessionStore_Factory implements InterfaceC86007c<AppUpgradeSessionStore> {
    private final InterfaceC83974a<AppUpgradeRemoteDataSource> appUpgradeRemoteDataSourceProvider;
    private final InterfaceC83974a<AbstractC84087k0> ioDispatcherProvider;
    private final InterfaceC83974a<AppUpgradeDataMapper> mapperProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<BexTraceProvider> traceProvider;

    public AppUpgradeSessionStore_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<AbstractC84087k0> interfaceC83974a2, InterfaceC83974a<AppUpgradeRemoteDataSource> interfaceC83974a3, InterfaceC83974a<AppUpgradeDataMapper> interfaceC83974a4, InterfaceC83974a<BexTraceProvider> interfaceC83974a5) {
        this.tnLEvaluatorProvider = interfaceC83974a;
        this.ioDispatcherProvider = interfaceC83974a2;
        this.appUpgradeRemoteDataSourceProvider = interfaceC83974a3;
        this.mapperProvider = interfaceC83974a4;
        this.traceProvider = interfaceC83974a5;
    }

    public static AppUpgradeSessionStore_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<AbstractC84087k0> interfaceC83974a2, InterfaceC83974a<AppUpgradeRemoteDataSource> interfaceC83974a3, InterfaceC83974a<AppUpgradeDataMapper> interfaceC83974a4, InterfaceC83974a<BexTraceProvider> interfaceC83974a5) {
        return new AppUpgradeSessionStore_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static AppUpgradeSessionStore newInstance(TnLEvaluator tnLEvaluator, AbstractC84087k0 abstractC84087k0, AppUpgradeRemoteDataSource appUpgradeRemoteDataSource, AppUpgradeDataMapper appUpgradeDataMapper, BexTraceProvider bexTraceProvider) {
        return new AppUpgradeSessionStore(tnLEvaluator, abstractC84087k0, appUpgradeRemoteDataSource, appUpgradeDataMapper, bexTraceProvider);
    }

    @Override // xt3.InterfaceC83974a
    public AppUpgradeSessionStore get() {
        return newInstance(this.tnLEvaluatorProvider.get(), this.ioDispatcherProvider.get(), this.appUpgradeRemoteDataSourceProvider.get(), this.mapperProvider.get(), this.traceProvider.get());
    }
}
