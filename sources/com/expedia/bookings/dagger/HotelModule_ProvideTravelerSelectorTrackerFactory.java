package com.expedia.bookings.dagger;

import com.expedia.analytics.tracking.HotelTravelerSelectorTracker;
import com.expedia.bookings.androidcommon.travelerselector.analytics.TravelerSelectorTracker;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvideTravelerSelectorTrackerFactory implements InterfaceC86007c<TravelerSelectorTracker> {
    private final InterfaceC83974a<HotelTravelerSelectorTracker> implProvider;
    private final HotelModule module;

    public HotelModule_ProvideTravelerSelectorTrackerFactory(HotelModule hotelModule, InterfaceC83974a<HotelTravelerSelectorTracker> interfaceC83974a) {
        this.module = hotelModule;
        this.implProvider = interfaceC83974a;
    }

    public static HotelModule_ProvideTravelerSelectorTrackerFactory create(HotelModule hotelModule, InterfaceC83974a<HotelTravelerSelectorTracker> interfaceC83974a) {
        return new HotelModule_ProvideTravelerSelectorTrackerFactory(hotelModule, interfaceC83974a);
    }

    public static TravelerSelectorTracker provideTravelerSelectorTracker(HotelModule hotelModule, HotelTravelerSelectorTracker hotelTravelerSelectorTracker) {
        return (TravelerSelectorTracker) C86010f.m270122e(hotelModule.provideTravelerSelectorTracker(hotelTravelerSelectorTracker));
    }

    @Override // xt3.InterfaceC83974a
    public TravelerSelectorTracker get() {
        return provideTravelerSelectorTracker(this.module, this.implProvider.get());
    }
}
