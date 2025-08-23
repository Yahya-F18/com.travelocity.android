package com.expedia.bookings.dagger;

import com.expedia.hotels.infosite.details.map.BaseHotelMapViewModel;
import com.expedia.hotels.infosite.details.map.HotelMapViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvideHotelMapViewModelFactory implements InterfaceC86007c<BaseHotelMapViewModel> {
    private final InterfaceC83974a<HotelMapViewModel> implProvider;
    private final HotelModule module;

    public HotelModule_ProvideHotelMapViewModelFactory(HotelModule hotelModule, InterfaceC83974a<HotelMapViewModel> interfaceC83974a) {
        this.module = hotelModule;
        this.implProvider = interfaceC83974a;
    }

    public static HotelModule_ProvideHotelMapViewModelFactory create(HotelModule hotelModule, InterfaceC83974a<HotelMapViewModel> interfaceC83974a) {
        return new HotelModule_ProvideHotelMapViewModelFactory(hotelModule, interfaceC83974a);
    }

    public static BaseHotelMapViewModel provideHotelMapViewModel(HotelModule hotelModule, HotelMapViewModel hotelMapViewModel) {
        return (BaseHotelMapViewModel) C86010f.m270122e(hotelModule.provideHotelMapViewModel(hotelMapViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public BaseHotelMapViewModel get() {
        return provideHotelMapViewModel(this.module, this.implProvider.get());
    }
}
