package com.expedia.bookings.dagger;

import com.expedia.android.design.component.datepicker.CustomDateTitleProvider;
import com.expedia.hotels.search.calendar.HotelCustomDateTitleProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvideHotelCustomDateTitleProviderFactory implements InterfaceC86007c<CustomDateTitleProvider> {
    private final InterfaceC83974a<HotelCustomDateTitleProvider> hotelCustomDateTitleProvider;
    private final HotelModule module;

    public HotelModule_ProvideHotelCustomDateTitleProviderFactory(HotelModule hotelModule, InterfaceC83974a<HotelCustomDateTitleProvider> interfaceC83974a) {
        this.module = hotelModule;
        this.hotelCustomDateTitleProvider = interfaceC83974a;
    }

    public static HotelModule_ProvideHotelCustomDateTitleProviderFactory create(HotelModule hotelModule, InterfaceC83974a<HotelCustomDateTitleProvider> interfaceC83974a) {
        return new HotelModule_ProvideHotelCustomDateTitleProviderFactory(hotelModule, interfaceC83974a);
    }

    public static CustomDateTitleProvider provideHotelCustomDateTitleProvider(HotelModule hotelModule, HotelCustomDateTitleProvider hotelCustomDateTitleProvider) {
        return (CustomDateTitleProvider) C86010f.m270122e(hotelModule.provideHotelCustomDateTitleProvider(hotelCustomDateTitleProvider));
    }

    @Override // xt3.InterfaceC83974a
    public CustomDateTitleProvider get() {
        return provideHotelCustomDateTitleProvider(this.module, this.hotelCustomDateTitleProvider.get());
    }
}
