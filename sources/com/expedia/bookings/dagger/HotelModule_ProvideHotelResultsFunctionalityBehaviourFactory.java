package com.expedia.bookings.dagger;

import com.expedia.hotels.searchresults.helpers.HotelResultsFunctionalityBehaviour;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvideHotelResultsFunctionalityBehaviourFactory implements InterfaceC86007c<HotelResultsFunctionalityBehaviour> {
    private final HotelModule module;

    public HotelModule_ProvideHotelResultsFunctionalityBehaviourFactory(HotelModule hotelModule) {
        this.module = hotelModule;
    }

    public static HotelModule_ProvideHotelResultsFunctionalityBehaviourFactory create(HotelModule hotelModule) {
        return new HotelModule_ProvideHotelResultsFunctionalityBehaviourFactory(hotelModule);
    }

    public static HotelResultsFunctionalityBehaviour provideHotelResultsFunctionalityBehaviour(HotelModule hotelModule) {
        return (HotelResultsFunctionalityBehaviour) C86010f.m270122e(hotelModule.provideHotelResultsFunctionalityBehaviour());
    }

    @Override // xt3.InterfaceC83974a
    public HotelResultsFunctionalityBehaviour get() {
        return provideHotelResultsFunctionalityBehaviour(this.module);
    }
}
