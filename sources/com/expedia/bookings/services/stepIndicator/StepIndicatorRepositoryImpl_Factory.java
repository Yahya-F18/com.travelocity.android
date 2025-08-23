package com.expedia.bookings.services.stepIndicator;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class StepIndicatorRepositoryImpl_Factory implements InterfaceC86007c<StepIndicatorRepositoryImpl> {
    private final InterfaceC83974a<StepIndicatorNetworkDataSource> networkDataSourceProvider;

    public StepIndicatorRepositoryImpl_Factory(InterfaceC83974a<StepIndicatorNetworkDataSource> interfaceC83974a) {
        this.networkDataSourceProvider = interfaceC83974a;
    }

    public static StepIndicatorRepositoryImpl_Factory create(InterfaceC83974a<StepIndicatorNetworkDataSource> interfaceC83974a) {
        return new StepIndicatorRepositoryImpl_Factory(interfaceC83974a);
    }

    public static StepIndicatorRepositoryImpl newInstance(StepIndicatorNetworkDataSource stepIndicatorNetworkDataSource) {
        return new StepIndicatorRepositoryImpl(stepIndicatorNetworkDataSource);
    }

    @Override // xt3.InterfaceC83974a
    public StepIndicatorRepositoryImpl get() {
        return newInstance(this.networkDataSourceProvider.get());
    }
}
