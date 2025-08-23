package com.expedia.packages.cars.results.dagger;

import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphqlClient;
import com.expedia.cars.analytics.CarsTracking;
import com.expedia.cars.common.ReqResponseLoggingManager;
import com.expedia.cars.network.search.CarsSearchRepository;
import java.util.Map;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.cars.results.dagger.PackagesCarResultsModule_ProvidePackagesCarsSearchRepositoryFactory */
/* loaded from: classes6.dex */
public final class C16394x5fd7890f implements InterfaceC86007c<CarsSearchRepository> {
    private final InterfaceC83974a<GraphqlClient> apolloClientProvider;
    private final InterfaceC83974a<CarsTracking> carsTrackingProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<Map<Component, Map<String, Object>>> extensionsProvider;
    private final PackagesCarResultsModule module;
    private final InterfaceC83974a<ReqResponseLoggingManager> reqResponseLoggingManagerProvider;

    public C16394x5fd7890f(PackagesCarResultsModule packagesCarResultsModule, InterfaceC83974a<GraphqlClient> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2, InterfaceC83974a<CarsTracking> interfaceC83974a3, InterfaceC83974a<Map<Component, Map<String, Object>>> interfaceC83974a4, InterfaceC83974a<ReqResponseLoggingManager> interfaceC83974a5) {
        this.module = packagesCarResultsModule;
        this.apolloClientProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
        this.carsTrackingProvider = interfaceC83974a3;
        this.extensionsProvider = interfaceC83974a4;
        this.reqResponseLoggingManagerProvider = interfaceC83974a5;
    }

    public static C16394x5fd7890f create(PackagesCarResultsModule packagesCarResultsModule, InterfaceC83974a<GraphqlClient> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2, InterfaceC83974a<CarsTracking> interfaceC83974a3, InterfaceC83974a<Map<Component, Map<String, Object>>> interfaceC83974a4, InterfaceC83974a<ReqResponseLoggingManager> interfaceC83974a5) {
        return new C16394x5fd7890f(packagesCarResultsModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static CarsSearchRepository providePackagesCarsSearchRepository(PackagesCarResultsModule packagesCarResultsModule, GraphqlClient graphqlClient, BexApiContextInputProvider bexApiContextInputProvider, CarsTracking carsTracking, Map<Component, Map<String, Object>> map, ReqResponseLoggingManager reqResponseLoggingManager) {
        return (CarsSearchRepository) C86010f.m270122e(packagesCarResultsModule.providePackagesCarsSearchRepository(graphqlClient, bexApiContextInputProvider, carsTracking, map, reqResponseLoggingManager));
    }

    @Override // xt3.InterfaceC83974a
    public CarsSearchRepository get() {
        return providePackagesCarsSearchRepository(this.module, this.apolloClientProvider.get(), this.contextInputProvider.get(), this.carsTrackingProvider.get(), this.extensionsProvider.get(), this.reqResponseLoggingManagerProvider.get());
    }
}
