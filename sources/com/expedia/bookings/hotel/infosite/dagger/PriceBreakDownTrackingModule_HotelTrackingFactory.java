package com.expedia.bookings.hotel.infosite.dagger;

import com.expedia.hotels.reviews.tracking.IHotelTracking;
import com.expedia.hotels.tracking.HotelTracking;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PriceBreakDownTrackingModule_HotelTrackingFactory implements InterfaceC86007c<IHotelTracking> {
    private final InterfaceC83974a<HotelTracking> hotelTrackingProvider;
    private final PriceBreakDownTrackingModule module;

    public PriceBreakDownTrackingModule_HotelTrackingFactory(PriceBreakDownTrackingModule priceBreakDownTrackingModule, InterfaceC83974a<HotelTracking> interfaceC83974a) {
        this.module = priceBreakDownTrackingModule;
        this.hotelTrackingProvider = interfaceC83974a;
    }

    public static PriceBreakDownTrackingModule_HotelTrackingFactory create(PriceBreakDownTrackingModule priceBreakDownTrackingModule, InterfaceC83974a<HotelTracking> interfaceC83974a) {
        return new PriceBreakDownTrackingModule_HotelTrackingFactory(priceBreakDownTrackingModule, interfaceC83974a);
    }

    public static IHotelTracking hotelTracking(PriceBreakDownTrackingModule priceBreakDownTrackingModule, HotelTracking hotelTracking) {
        return (IHotelTracking) C86010f.m270122e(priceBreakDownTrackingModule.hotelTracking(hotelTracking));
    }

    @Override // xt3.InterfaceC83974a
    public IHotelTracking get() {
        return hotelTracking(this.module, this.hotelTrackingProvider.get());
    }
}
