package com.expedia.flights.rateDetails.dagger;

import com.expedia.flights.network.ancillary.FlightsAncillaryDetailsRepository;
import com.expedia.flights.network.ancillary.FlightsAncillaryDetailsRepositoryImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.rateDetails.dagger.FlightsRateDetailsModule_ProvideFlightAncillaryDetailsRepositoryFactory */
/* loaded from: classes5.dex */
public final class C14726xc672a096 implements InterfaceC86007c<FlightsAncillaryDetailsRepository> {
    private final InterfaceC83974a<FlightsAncillaryDetailsRepositoryImpl> flightsAncillaryDetailsRepositoryImplProvider;
    private final FlightsRateDetailsModule module;

    public C14726xc672a096(FlightsRateDetailsModule flightsRateDetailsModule, InterfaceC83974a<FlightsAncillaryDetailsRepositoryImpl> interfaceC83974a) {
        this.module = flightsRateDetailsModule;
        this.flightsAncillaryDetailsRepositoryImplProvider = interfaceC83974a;
    }

    public static C14726xc672a096 create(FlightsRateDetailsModule flightsRateDetailsModule, InterfaceC83974a<FlightsAncillaryDetailsRepositoryImpl> interfaceC83974a) {
        return new C14726xc672a096(flightsRateDetailsModule, interfaceC83974a);
    }

    public static FlightsAncillaryDetailsRepository provideFlightAncillaryDetailsRepository(FlightsRateDetailsModule flightsRateDetailsModule, FlightsAncillaryDetailsRepositoryImpl flightsAncillaryDetailsRepositoryImpl) {
        return (FlightsAncillaryDetailsRepository) C86010f.m270122e(flightsRateDetailsModule.provideFlightAncillaryDetailsRepository(flightsAncillaryDetailsRepositoryImpl));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsAncillaryDetailsRepository get() {
        return provideFlightAncillaryDetailsRepository(this.module, this.flightsAncillaryDetailsRepositoryImplProvider.get());
    }
}
