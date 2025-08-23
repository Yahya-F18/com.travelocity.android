package com.expedia.cars.recommendation;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.cars.analytics.CarsTracking;
import com.expedia.cars.domain.CarApiUseCase;
import com.expedia.cars.shared.CarsDetailSharedState;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CustomerRecommendationViewModelImpl_Factory implements InterfaceC86007c<CustomerRecommendationViewModelImpl> {
    private final InterfaceC83974a<CarApiUseCase> carApiUseCaseProvider;
    private final InterfaceC83974a<CarsDetailSharedState> carsDetailSharedStateProvider;
    private final InterfaceC83974a<CarsTracking> carsTrackingProvider;
    private final InterfaceC83974a<DeviceUserAgentIdProvider> deviceUserAgentIdProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<UserState> userStateManagerProvider;

    public CustomerRecommendationViewModelImpl_Factory(InterfaceC83974a<UserState> interfaceC83974a, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a2, InterfaceC83974a<CarApiUseCase> interfaceC83974a3, InterfaceC83974a<CarsTracking> interfaceC83974a4, InterfaceC83974a<PointOfSaleSource> interfaceC83974a5, InterfaceC83974a<CarsDetailSharedState> interfaceC83974a6) {
        this.userStateManagerProvider = interfaceC83974a;
        this.deviceUserAgentIdProvider = interfaceC83974a2;
        this.carApiUseCaseProvider = interfaceC83974a3;
        this.carsTrackingProvider = interfaceC83974a4;
        this.pointOfSaleSourceProvider = interfaceC83974a5;
        this.carsDetailSharedStateProvider = interfaceC83974a6;
    }

    public static CustomerRecommendationViewModelImpl_Factory create(InterfaceC83974a<UserState> interfaceC83974a, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a2, InterfaceC83974a<CarApiUseCase> interfaceC83974a3, InterfaceC83974a<CarsTracking> interfaceC83974a4, InterfaceC83974a<PointOfSaleSource> interfaceC83974a5, InterfaceC83974a<CarsDetailSharedState> interfaceC83974a6) {
        return new CustomerRecommendationViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static CustomerRecommendationViewModelImpl newInstance(UserState userState, DeviceUserAgentIdProvider deviceUserAgentIdProvider, CarApiUseCase carApiUseCase, CarsTracking carsTracking, PointOfSaleSource pointOfSaleSource, CarsDetailSharedState carsDetailSharedState) {
        return new CustomerRecommendationViewModelImpl(userState, deviceUserAgentIdProvider, carApiUseCase, carsTracking, pointOfSaleSource, carsDetailSharedState);
    }

    @Override // xt3.InterfaceC83974a
    public CustomerRecommendationViewModelImpl get() {
        return newInstance(this.userStateManagerProvider.get(), this.deviceUserAgentIdProvider.get(), this.carApiUseCaseProvider.get(), this.carsTrackingProvider.get(), this.pointOfSaleSourceProvider.get(), this.carsDetailSharedStateProvider.get());
    }
}
