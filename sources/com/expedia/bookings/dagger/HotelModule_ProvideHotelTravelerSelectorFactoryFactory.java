package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.travelerselector.utils.TravelerSelectorFactory;
import com.expedia.bookings.androidcommon.travelerselector.utils.TravelerSelectorFactoryImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvideHotelTravelerSelectorFactoryFactory implements InterfaceC86007c<TravelerSelectorFactory> {
    private final InterfaceC83974a<TravelerSelectorFactoryImpl> implProvider;
    private final HotelModule module;

    public HotelModule_ProvideHotelTravelerSelectorFactoryFactory(HotelModule hotelModule, InterfaceC83974a<TravelerSelectorFactoryImpl> interfaceC83974a) {
        this.module = hotelModule;
        this.implProvider = interfaceC83974a;
    }

    public static HotelModule_ProvideHotelTravelerSelectorFactoryFactory create(HotelModule hotelModule, InterfaceC83974a<TravelerSelectorFactoryImpl> interfaceC83974a) {
        return new HotelModule_ProvideHotelTravelerSelectorFactoryFactory(hotelModule, interfaceC83974a);
    }

    public static TravelerSelectorFactory provideHotelTravelerSelectorFactory(HotelModule hotelModule, TravelerSelectorFactoryImpl travelerSelectorFactoryImpl) {
        return (TravelerSelectorFactory) C86010f.m270122e(hotelModule.provideHotelTravelerSelectorFactory(travelerSelectorFactoryImpl));
    }

    @Override // xt3.InterfaceC83974a
    public TravelerSelectorFactory get() {
        return provideHotelTravelerSelectorFactory(this.module, this.implProvider.get());
    }
}
