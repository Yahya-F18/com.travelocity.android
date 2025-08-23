package com.expedia.bookings.dagger;

import com.expedia.hotels.infosite.details.BaseHotelDetailViewModel;
import com.expedia.hotels.infosite.details.viewModel.HotelDetailViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvideHotelDetailViewModelFactory implements InterfaceC86007c<BaseHotelDetailViewModel> {
    private final InterfaceC83974a<HotelDetailViewModel> implProvider;
    private final HotelModule module;

    public HotelModule_ProvideHotelDetailViewModelFactory(HotelModule hotelModule, InterfaceC83974a<HotelDetailViewModel> interfaceC83974a) {
        this.module = hotelModule;
        this.implProvider = interfaceC83974a;
    }

    public static HotelModule_ProvideHotelDetailViewModelFactory create(HotelModule hotelModule, InterfaceC83974a<HotelDetailViewModel> interfaceC83974a) {
        return new HotelModule_ProvideHotelDetailViewModelFactory(hotelModule, interfaceC83974a);
    }

    public static BaseHotelDetailViewModel provideHotelDetailViewModel(HotelModule hotelModule, HotelDetailViewModel hotelDetailViewModel) {
        return (BaseHotelDetailViewModel) C86010f.m270122e(hotelModule.provideHotelDetailViewModel(hotelDetailViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public BaseHotelDetailViewModel get() {
        return provideHotelDetailViewModel(this.module, this.implProvider.get());
    }
}
