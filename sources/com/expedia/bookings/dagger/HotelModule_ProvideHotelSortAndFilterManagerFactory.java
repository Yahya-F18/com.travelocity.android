package com.expedia.bookings.dagger;

import com.expedia.hotels.utils.HotelSearchManager;
import com.expedia.hotels.utils.HotelSortAndFilterManager;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvideHotelSortAndFilterManagerFactory implements InterfaceC86007c<HotelSortAndFilterManager> {
    private final InterfaceC83974a<HotelSearchManager> hotelSearchManagerProvider;
    private final HotelModule module;

    public HotelModule_ProvideHotelSortAndFilterManagerFactory(HotelModule hotelModule, InterfaceC83974a<HotelSearchManager> interfaceC83974a) {
        this.module = hotelModule;
        this.hotelSearchManagerProvider = interfaceC83974a;
    }

    public static HotelModule_ProvideHotelSortAndFilterManagerFactory create(HotelModule hotelModule, InterfaceC83974a<HotelSearchManager> interfaceC83974a) {
        return new HotelModule_ProvideHotelSortAndFilterManagerFactory(hotelModule, interfaceC83974a);
    }

    public static HotelSortAndFilterManager provideHotelSortAndFilterManager(HotelModule hotelModule, HotelSearchManager hotelSearchManager) {
        return (HotelSortAndFilterManager) C86010f.m270122e(hotelModule.provideHotelSortAndFilterManager(hotelSearchManager));
    }

    @Override // xt3.InterfaceC83974a
    public HotelSortAndFilterManager get() {
        return provideHotelSortAndFilterManager(this.module, this.hotelSearchManagerProvider.get());
    }
}
