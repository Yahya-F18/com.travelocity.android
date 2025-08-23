package com.expedia.bookings.dagger;

import com.expedia.bookings.services.stepIndicator.StepIndicatorRepository;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvideFlightsStepIndicatorRepositoryFactory implements InterfaceC86007c<StepIndicatorRepository> {
    private final HotelModule module;

    public HotelModule_ProvideFlightsStepIndicatorRepositoryFactory(HotelModule hotelModule) {
        this.module = hotelModule;
    }

    public static HotelModule_ProvideFlightsStepIndicatorRepositoryFactory create(HotelModule hotelModule) {
        return new HotelModule_ProvideFlightsStepIndicatorRepositoryFactory(hotelModule);
    }

    public static StepIndicatorRepository provideFlightsStepIndicatorRepository(HotelModule hotelModule) {
        return (StepIndicatorRepository) C86010f.m270122e(hotelModule.provideFlightsStepIndicatorRepository());
    }

    @Override // xt3.InterfaceC83974a
    public StepIndicatorRepository get() {
        return provideFlightsStepIndicatorRepository(this.module);
    }
}
