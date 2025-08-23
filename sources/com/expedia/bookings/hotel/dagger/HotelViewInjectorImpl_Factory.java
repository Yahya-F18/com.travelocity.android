package com.expedia.bookings.hotel.dagger;

import com.expedia.bookings.dagger.HotelComponent;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelViewInjectorImpl_Factory implements InterfaceC86007c<HotelViewInjectorImpl> {
    private final InterfaceC83974a<HotelComponent> hotelComponentProvider;

    public HotelViewInjectorImpl_Factory(InterfaceC83974a<HotelComponent> interfaceC83974a) {
        this.hotelComponentProvider = interfaceC83974a;
    }

    public static HotelViewInjectorImpl_Factory create(InterfaceC83974a<HotelComponent> interfaceC83974a) {
        return new HotelViewInjectorImpl_Factory(interfaceC83974a);
    }

    public static HotelViewInjectorImpl newInstance(HotelComponent hotelComponent) {
        return new HotelViewInjectorImpl(hotelComponent);
    }

    @Override // xt3.InterfaceC83974a
    public HotelViewInjectorImpl get() {
        return newInstance(this.hotelComponentProvider.get());
    }
}
