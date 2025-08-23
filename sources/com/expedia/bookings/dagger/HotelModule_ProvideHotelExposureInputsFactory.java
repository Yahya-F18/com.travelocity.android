package com.expedia.bookings.dagger;

import com.expedia.bookings.utils.ExposureInputs;
import com.expedia.hotels.utils.HotelExposureInputs;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvideHotelExposureInputsFactory implements InterfaceC86007c<ExposureInputs> {
    private final InterfaceC83974a<HotelExposureInputs> implProvider;
    private final HotelModule module;

    public HotelModule_ProvideHotelExposureInputsFactory(HotelModule hotelModule, InterfaceC83974a<HotelExposureInputs> interfaceC83974a) {
        this.module = hotelModule;
        this.implProvider = interfaceC83974a;
    }

    public static HotelModule_ProvideHotelExposureInputsFactory create(HotelModule hotelModule, InterfaceC83974a<HotelExposureInputs> interfaceC83974a) {
        return new HotelModule_ProvideHotelExposureInputsFactory(hotelModule, interfaceC83974a);
    }

    public static ExposureInputs provideHotelExposureInputs(HotelModule hotelModule, HotelExposureInputs hotelExposureInputs) {
        return (ExposureInputs) C86010f.m270122e(hotelModule.provideHotelExposureInputs(hotelExposureInputs));
    }

    @Override // xt3.InterfaceC83974a
    public ExposureInputs get() {
        return provideHotelExposureInputs(this.module, this.implProvider.get());
    }
}
