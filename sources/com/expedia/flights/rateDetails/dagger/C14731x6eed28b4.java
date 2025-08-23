package com.expedia.flights.rateDetails.dagger;

import com.expedia.flights.network.details.FlightsRateDetailsRepository;
import com.expedia.flights.network.details.FlightsRateDetailsRepositoryImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.rateDetails.dagger.FlightsRateDetailsModule_ProvideFlightsRateDetailsRepositoryFactory */
/* loaded from: classes5.dex */
public final class C14731x6eed28b4 implements InterfaceC86007c<FlightsRateDetailsRepository> {
    private final InterfaceC83974a<FlightsRateDetailsRepositoryImpl> implProvider;
    private final FlightsRateDetailsModule module;

    public C14731x6eed28b4(FlightsRateDetailsModule flightsRateDetailsModule, InterfaceC83974a<FlightsRateDetailsRepositoryImpl> interfaceC83974a) {
        this.module = flightsRateDetailsModule;
        this.implProvider = interfaceC83974a;
    }

    public static C14731x6eed28b4 create(FlightsRateDetailsModule flightsRateDetailsModule, InterfaceC83974a<FlightsRateDetailsRepositoryImpl> interfaceC83974a) {
        return new C14731x6eed28b4(flightsRateDetailsModule, interfaceC83974a);
    }

    public static FlightsRateDetailsRepository provideFlightsRateDetailsRepository(FlightsRateDetailsModule flightsRateDetailsModule, FlightsRateDetailsRepositoryImpl flightsRateDetailsRepositoryImpl) {
        return (FlightsRateDetailsRepository) C86010f.m270122e(flightsRateDetailsModule.provideFlightsRateDetailsRepository(flightsRateDetailsRepositoryImpl));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsRateDetailsRepository get() {
        return provideFlightsRateDetailsRepository(this.module, this.implProvider.get());
    }
}
