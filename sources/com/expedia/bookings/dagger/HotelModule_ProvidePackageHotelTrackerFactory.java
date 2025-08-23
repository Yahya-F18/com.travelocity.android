package com.expedia.bookings.dagger;

import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTrackingImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvidePackageHotelTrackerFactory implements InterfaceC86007c<UISPrimeTracking> {
    private final InterfaceC83974a<UISPrimeTrackingImpl> implProvider;
    private final HotelModule module;

    public HotelModule_ProvidePackageHotelTrackerFactory(HotelModule hotelModule, InterfaceC83974a<UISPrimeTrackingImpl> interfaceC83974a) {
        this.module = hotelModule;
        this.implProvider = interfaceC83974a;
    }

    public static HotelModule_ProvidePackageHotelTrackerFactory create(HotelModule hotelModule, InterfaceC83974a<UISPrimeTrackingImpl> interfaceC83974a) {
        return new HotelModule_ProvidePackageHotelTrackerFactory(hotelModule, interfaceC83974a);
    }

    public static UISPrimeTracking providePackageHotelTracker(HotelModule hotelModule, UISPrimeTrackingImpl uISPrimeTrackingImpl) {
        return (UISPrimeTracking) C86010f.m270122e(hotelModule.providePackageHotelTracker(uISPrimeTrackingImpl));
    }

    @Override // xt3.InterfaceC83974a
    public UISPrimeTracking get() {
        return providePackageHotelTracker(this.module, this.implProvider.get());
    }
}
