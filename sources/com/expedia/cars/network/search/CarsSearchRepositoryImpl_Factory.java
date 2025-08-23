package com.expedia.cars.network.search;

import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphqlClient;
import com.expedia.cars.analytics.CarsTracking;
import com.expedia.cars.common.ReqResponseLoggingManager;
import com.expedia.cars.network.carapi.service.CarApiService;
import java.util.Map;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CarsSearchRepositoryImpl_Factory implements InterfaceC86007c<CarsSearchRepositoryImpl> {
    private final InterfaceC83974a<GraphqlClient> apolloClientProvider;
    private final InterfaceC83974a<CarBRLNetworkDataSource> carBRLNetworkDataSourceProvider;
    private final InterfaceC83974a<CarsTracking> carResultTrackingProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<Map<Component, Map<String, Object>>> extensionsProvider;
    private final InterfaceC83974a<ReqResponseLoggingManager> reqResponseLoggingManagerProvider;
    private final InterfaceC83974a<CarApiService> serviceProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public CarsSearchRepositoryImpl_Factory(InterfaceC83974a<CarBRLNetworkDataSource> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2, InterfaceC83974a<GraphqlClient> interfaceC83974a3, InterfaceC83974a<CarApiService> interfaceC83974a4, InterfaceC83974a<StringSource> interfaceC83974a5, InterfaceC83974a<CarsTracking> interfaceC83974a6, InterfaceC83974a<Map<Component, Map<String, Object>>> interfaceC83974a7, InterfaceC83974a<ReqResponseLoggingManager> interfaceC83974a8) {
        this.carBRLNetworkDataSourceProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
        this.apolloClientProvider = interfaceC83974a3;
        this.serviceProvider = interfaceC83974a4;
        this.stringSourceProvider = interfaceC83974a5;
        this.carResultTrackingProvider = interfaceC83974a6;
        this.extensionsProvider = interfaceC83974a7;
        this.reqResponseLoggingManagerProvider = interfaceC83974a8;
    }

    public static CarsSearchRepositoryImpl_Factory create(InterfaceC83974a<CarBRLNetworkDataSource> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2, InterfaceC83974a<GraphqlClient> interfaceC83974a3, InterfaceC83974a<CarApiService> interfaceC83974a4, InterfaceC83974a<StringSource> interfaceC83974a5, InterfaceC83974a<CarsTracking> interfaceC83974a6, InterfaceC83974a<Map<Component, Map<String, Object>>> interfaceC83974a7, InterfaceC83974a<ReqResponseLoggingManager> interfaceC83974a8) {
        return new CarsSearchRepositoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8);
    }

    public static CarsSearchRepositoryImpl newInstance(CarBRLNetworkDataSource carBRLNetworkDataSource, BexApiContextInputProvider bexApiContextInputProvider, GraphqlClient graphqlClient, CarApiService carApiService, StringSource stringSource, CarsTracking carsTracking, Map<Component, Map<String, Object>> map, ReqResponseLoggingManager reqResponseLoggingManager) {
        return new CarsSearchRepositoryImpl(carBRLNetworkDataSource, bexApiContextInputProvider, graphqlClient, carApiService, stringSource, carsTracking, map, reqResponseLoggingManager);
    }

    @Override // xt3.InterfaceC83974a
    public CarsSearchRepositoryImpl get() {
        return newInstance(this.carBRLNetworkDataSourceProvider.get(), this.contextInputProvider.get(), this.apolloClientProvider.get(), this.serviceProvider.get(), this.stringSourceProvider.get(), this.carResultTrackingProvider.get(), this.extensionsProvider.get(), this.reqResponseLoggingManagerProvider.get());
    }
}
