package com.expedia.shopping.flights.dagger;

import com.expedia.bookings.services.stepIndicator.StepIndicatorNetworkDataSource;
import com.expedia.bookings.services.stepIndicator.StepIndicatorRepository;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.shopping.flights.dagger.FlightModule_Companion_ProvideFlightsStepIndicatorRepository$project_travelocityReleaseFactory */
/* loaded from: classes6.dex */
public final class C17901x218c5b8e implements InterfaceC86007c<StepIndicatorRepository> {
    private final InterfaceC83974a<StepIndicatorNetworkDataSource> networkDataSourceProvider;

    public C17901x218c5b8e(InterfaceC83974a<StepIndicatorNetworkDataSource> interfaceC83974a) {
        this.networkDataSourceProvider = interfaceC83974a;
    }

    public static C17901x218c5b8e create(InterfaceC83974a<StepIndicatorNetworkDataSource> interfaceC83974a) {
        return new C17901x218c5b8e(interfaceC83974a);
    }

    public static StepIndicatorRepository provideFlightsStepIndicatorRepository$project_travelocityRelease(StepIndicatorNetworkDataSource stepIndicatorNetworkDataSource) {
        return (StepIndicatorRepository) C86010f.m270122e(FlightModule.INSTANCE.provideFlightsStepIndicatorRepository$project_travelocityRelease(stepIndicatorNetworkDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public StepIndicatorRepository get() {
        return provideFlightsStepIndicatorRepository$project_travelocityRelease(this.networkDataSourceProvider.get());
    }
}
