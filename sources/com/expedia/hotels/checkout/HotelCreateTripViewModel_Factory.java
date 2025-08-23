package com.expedia.hotels.checkout;

import com.expedia.bookings.services.IHotelServices;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class HotelCreateTripViewModel_Factory implements InterfaceC86007c<HotelCreateTripViewModel> {
    private final InterfaceC83974a<IHotelServices> hotelServicesProvider;

    public HotelCreateTripViewModel_Factory(InterfaceC83974a<IHotelServices> interfaceC83974a) {
        this.hotelServicesProvider = interfaceC83974a;
    }

    public static HotelCreateTripViewModel_Factory create(InterfaceC83974a<IHotelServices> interfaceC83974a) {
        return new HotelCreateTripViewModel_Factory(interfaceC83974a);
    }

    public static HotelCreateTripViewModel newInstance(IHotelServices iHotelServices) {
        return new HotelCreateTripViewModel(iHotelServices);
    }

    @Override // xt3.InterfaceC83974a
    public HotelCreateTripViewModel get() {
        return newInstance(this.hotelServicesProvider.get());
    }
}
