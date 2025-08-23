package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.error.legacy.BaseErrorViewModel;
import com.expedia.hotels.error.HotelErrorViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvideHotelErrorViewModelFactory implements InterfaceC86007c<BaseErrorViewModel> {
    private final InterfaceC83974a<HotelErrorViewModel> implProvider;
    private final HotelModule module;

    public HotelModule_ProvideHotelErrorViewModelFactory(HotelModule hotelModule, InterfaceC83974a<HotelErrorViewModel> interfaceC83974a) {
        this.module = hotelModule;
        this.implProvider = interfaceC83974a;
    }

    public static HotelModule_ProvideHotelErrorViewModelFactory create(HotelModule hotelModule, InterfaceC83974a<HotelErrorViewModel> interfaceC83974a) {
        return new HotelModule_ProvideHotelErrorViewModelFactory(hotelModule, interfaceC83974a);
    }

    public static BaseErrorViewModel provideHotelErrorViewModel(HotelModule hotelModule, HotelErrorViewModel hotelErrorViewModel) {
        return (BaseErrorViewModel) C86010f.m270122e(hotelModule.provideHotelErrorViewModel(hotelErrorViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public BaseErrorViewModel get() {
        return provideHotelErrorViewModel(this.module, this.implProvider.get());
    }
}
