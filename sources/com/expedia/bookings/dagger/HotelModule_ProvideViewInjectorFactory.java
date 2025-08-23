package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.dagger.ViewInjector;
import com.expedia.bookings.hotel.dagger.HotelViewInjectorImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvideViewInjectorFactory implements InterfaceC86007c<ViewInjector> {
    private final InterfaceC83974a<HotelViewInjectorImpl> injectorProvider;
    private final HotelModule module;

    public HotelModule_ProvideViewInjectorFactory(HotelModule hotelModule, InterfaceC83974a<HotelViewInjectorImpl> interfaceC83974a) {
        this.module = hotelModule;
        this.injectorProvider = interfaceC83974a;
    }

    public static HotelModule_ProvideViewInjectorFactory create(HotelModule hotelModule, InterfaceC83974a<HotelViewInjectorImpl> interfaceC83974a) {
        return new HotelModule_ProvideViewInjectorFactory(hotelModule, interfaceC83974a);
    }

    public static ViewInjector provideViewInjector(HotelModule hotelModule, HotelViewInjectorImpl hotelViewInjectorImpl) {
        return (ViewInjector) C86010f.m270122e(hotelModule.provideViewInjector(hotelViewInjectorImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ViewInjector get() {
        return provideViewInjector(this.module, this.injectorProvider.get());
    }
}
