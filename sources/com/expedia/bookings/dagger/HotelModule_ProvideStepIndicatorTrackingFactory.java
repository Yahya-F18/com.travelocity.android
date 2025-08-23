package com.expedia.bookings.dagger;

import com.expedia.analytics.tracking.stepIndicator.StepIndicatorTracking;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvideStepIndicatorTrackingFactory implements InterfaceC86007c<StepIndicatorTracking> {
    private final HotelModule module;

    public HotelModule_ProvideStepIndicatorTrackingFactory(HotelModule hotelModule) {
        this.module = hotelModule;
    }

    public static HotelModule_ProvideStepIndicatorTrackingFactory create(HotelModule hotelModule) {
        return new HotelModule_ProvideStepIndicatorTrackingFactory(hotelModule);
    }

    public static StepIndicatorTracking provideStepIndicatorTracking(HotelModule hotelModule) {
        return hotelModule.provideStepIndicatorTracking();
    }

    @Override // xt3.InterfaceC83974a
    public StepIndicatorTracking get() {
        return provideStepIndicatorTracking(this.module);
    }
}
