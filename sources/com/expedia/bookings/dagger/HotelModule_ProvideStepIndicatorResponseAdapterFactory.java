package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.stepIndicator.StepIndicatorResponseAdapter;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvideStepIndicatorResponseAdapterFactory implements InterfaceC86007c<StepIndicatorResponseAdapter> {
    private final HotelModule module;

    public HotelModule_ProvideStepIndicatorResponseAdapterFactory(HotelModule hotelModule) {
        this.module = hotelModule;
    }

    public static HotelModule_ProvideStepIndicatorResponseAdapterFactory create(HotelModule hotelModule) {
        return new HotelModule_ProvideStepIndicatorResponseAdapterFactory(hotelModule);
    }

    public static StepIndicatorResponseAdapter provideStepIndicatorResponseAdapter(HotelModule hotelModule) {
        return (StepIndicatorResponseAdapter) C86010f.m270122e(hotelModule.provideStepIndicatorResponseAdapter());
    }

    @Override // xt3.InterfaceC83974a
    public StepIndicatorResponseAdapter get() {
        return provideStepIndicatorResponseAdapter(this.module);
    }
}
