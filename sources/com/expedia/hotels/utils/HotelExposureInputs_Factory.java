package com.expedia.hotels.utils;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class HotelExposureInputs_Factory implements InterfaceC86007c<HotelExposureInputs> {
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public HotelExposureInputs_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnLEvaluatorProvider = interfaceC83974a;
    }

    public static HotelExposureInputs_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new HotelExposureInputs_Factory(interfaceC83974a);
    }

    public static HotelExposureInputs newInstance(TnLEvaluator tnLEvaluator) {
        return new HotelExposureInputs(tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public HotelExposureInputs get() {
        return newInstance(this.tnLEvaluatorProvider.get());
    }
}
