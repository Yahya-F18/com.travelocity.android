package com.expedia.cars.network.search;

import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.bookings.services.graphql.GraphqlClient;
import com.expedia.cars.analytics.CarsTracking;
import com.expedia.cars.common.ReqResponseLoggingManager;
import java.util.Map;
import p579rl.CarsSearchResultsQuery;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CarSearchResultsPagingDataSource_Factory implements InterfaceC86007c<CarSearchResultsPagingDataSource> {
    private final InterfaceC83974a<GraphqlClient> apolloClientProvider;
    private final InterfaceC83974a<CarsTracking> carResultTrackingProvider;
    private final InterfaceC83974a<Map<Component, Map<String, Object>>> extensionsProvider;
    private final InterfaceC83974a<CarsSearchResultsQuery> queryProvider;
    private final InterfaceC83974a<ReqResponseLoggingManager> reqResponseLoggingManagerProvider;

    public CarSearchResultsPagingDataSource_Factory(InterfaceC83974a<CarsSearchResultsQuery> interfaceC83974a, InterfaceC83974a<GraphqlClient> interfaceC83974a2, InterfaceC83974a<CarsTracking> interfaceC83974a3, InterfaceC83974a<Map<Component, Map<String, Object>>> interfaceC83974a4, InterfaceC83974a<ReqResponseLoggingManager> interfaceC83974a5) {
        this.queryProvider = interfaceC83974a;
        this.apolloClientProvider = interfaceC83974a2;
        this.carResultTrackingProvider = interfaceC83974a3;
        this.extensionsProvider = interfaceC83974a4;
        this.reqResponseLoggingManagerProvider = interfaceC83974a5;
    }

    public static CarSearchResultsPagingDataSource_Factory create(InterfaceC83974a<CarsSearchResultsQuery> interfaceC83974a, InterfaceC83974a<GraphqlClient> interfaceC83974a2, InterfaceC83974a<CarsTracking> interfaceC83974a3, InterfaceC83974a<Map<Component, Map<String, Object>>> interfaceC83974a4, InterfaceC83974a<ReqResponseLoggingManager> interfaceC83974a5) {
        return new CarSearchResultsPagingDataSource_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static CarSearchResultsPagingDataSource newInstance(CarsSearchResultsQuery carsSearchResultsQuery, GraphqlClient graphqlClient, CarsTracking carsTracking, Map<Component, Map<String, Object>> map, ReqResponseLoggingManager reqResponseLoggingManager) {
        return new CarSearchResultsPagingDataSource(carsSearchResultsQuery, graphqlClient, carsTracking, map, reqResponseLoggingManager);
    }

    @Override // xt3.InterfaceC83974a
    public CarSearchResultsPagingDataSource get() {
        return newInstance(this.queryProvider.get(), this.apolloClientProvider.get(), this.carResultTrackingProvider.get(), this.extensionsProvider.get(), this.reqResponseLoggingManagerProvider.get());
    }
}
