package com.expedia.flights.shared.dagger;

import com.expedia.bookings.services.stepIndicator.StepIndicatorNetworkDataSource;
import com.expedia.bookings.services.stepIndicator.StepIndicatorRepository;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.shared.dagger.FlightsLibSharedModule_ProvideFlightsStepIndicatorRepositoryFactory */
/* loaded from: classes5.dex */
public final class C15164xeedb5bab implements InterfaceC86007c<StepIndicatorRepository> {
    private final FlightsLibSharedModule module;
    private final InterfaceC83974a<StepIndicatorNetworkDataSource> networkDataSourceProvider;

    public C15164xeedb5bab(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<StepIndicatorNetworkDataSource> interfaceC83974a) {
        this.module = flightsLibSharedModule;
        this.networkDataSourceProvider = interfaceC83974a;
    }

    public static C15164xeedb5bab create(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<StepIndicatorNetworkDataSource> interfaceC83974a) {
        return new C15164xeedb5bab(flightsLibSharedModule, interfaceC83974a);
    }

    public static StepIndicatorRepository provideFlightsStepIndicatorRepository(FlightsLibSharedModule flightsLibSharedModule, StepIndicatorNetworkDataSource stepIndicatorNetworkDataSource) {
        return (StepIndicatorRepository) C86010f.m270122e(flightsLibSharedModule.provideFlightsStepIndicatorRepository(stepIndicatorNetworkDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public StepIndicatorRepository get() {
        return provideFlightsStepIndicatorRepository(this.module, this.networkDataSourceProvider.get());
    }
}
