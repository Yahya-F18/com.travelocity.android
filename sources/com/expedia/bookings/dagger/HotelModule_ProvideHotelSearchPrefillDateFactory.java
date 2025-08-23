package com.expedia.bookings.dagger;

import com.expedia.hotels.utils.HotelSearchPrefillDateProvider;
import com.expedia.hotels.utils.HotelSearchPrefillDateProviderImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvideHotelSearchPrefillDateFactory implements InterfaceC86007c<HotelSearchPrefillDateProvider> {
    private final InterfaceC83974a<HotelSearchPrefillDateProviderImpl> implProvider;
    private final HotelModule module;

    public HotelModule_ProvideHotelSearchPrefillDateFactory(HotelModule hotelModule, InterfaceC83974a<HotelSearchPrefillDateProviderImpl> interfaceC83974a) {
        this.module = hotelModule;
        this.implProvider = interfaceC83974a;
    }

    public static HotelModule_ProvideHotelSearchPrefillDateFactory create(HotelModule hotelModule, InterfaceC83974a<HotelSearchPrefillDateProviderImpl> interfaceC83974a) {
        return new HotelModule_ProvideHotelSearchPrefillDateFactory(hotelModule, interfaceC83974a);
    }

    public static HotelSearchPrefillDateProvider provideHotelSearchPrefillDate(HotelModule hotelModule, HotelSearchPrefillDateProviderImpl hotelSearchPrefillDateProviderImpl) {
        return (HotelSearchPrefillDateProvider) C86010f.m270122e(hotelModule.provideHotelSearchPrefillDate(hotelSearchPrefillDateProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public HotelSearchPrefillDateProvider get() {
        return provideHotelSearchPrefillDate(this.module, this.implProvider.get());
    }
}
