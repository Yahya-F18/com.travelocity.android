package com.expedia.bookings.dagger;

import com.expedia.bookings.hotel.dagger.HotelViewInjectorImpl;
import com.expedia.hotels.dagger.HotelViewInjector;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvideHotelViewInjectorFactory implements InterfaceC86007c<HotelViewInjector> {
    private final InterfaceC83974a<HotelViewInjectorImpl> injectorProvider;
    private final HotelModule module;

    public HotelModule_ProvideHotelViewInjectorFactory(HotelModule hotelModule, InterfaceC83974a<HotelViewInjectorImpl> interfaceC83974a) {
        this.module = hotelModule;
        this.injectorProvider = interfaceC83974a;
    }

    public static HotelModule_ProvideHotelViewInjectorFactory create(HotelModule hotelModule, InterfaceC83974a<HotelViewInjectorImpl> interfaceC83974a) {
        return new HotelModule_ProvideHotelViewInjectorFactory(hotelModule, interfaceC83974a);
    }

    public static HotelViewInjector provideHotelViewInjector(HotelModule hotelModule, HotelViewInjectorImpl hotelViewInjectorImpl) {
        return (HotelViewInjector) C86010f.m270122e(hotelModule.provideHotelViewInjector(hotelViewInjectorImpl));
    }

    @Override // xt3.InterfaceC83974a
    public HotelViewInjector get() {
        return provideHotelViewInjector(this.module, this.injectorProvider.get());
    }
}
