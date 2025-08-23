package com.expedia.bookings.androidcommon.composer;

import com.expedia.bookings.androidcommon.tracking.TravelShopTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TravelShopBlockComposer_Factory implements InterfaceC86007c<TravelShopBlockComposer> {
    private final InterfaceC83974a<TravelShopTracking> travelShopTrackingProvider;

    public TravelShopBlockComposer_Factory(InterfaceC83974a<TravelShopTracking> interfaceC83974a) {
        this.travelShopTrackingProvider = interfaceC83974a;
    }

    public static TravelShopBlockComposer_Factory create(InterfaceC83974a<TravelShopTracking> interfaceC83974a) {
        return new TravelShopBlockComposer_Factory(interfaceC83974a);
    }

    public static TravelShopBlockComposer newInstance(TravelShopTracking travelShopTracking) {
        return new TravelShopBlockComposer(travelShopTracking);
    }

    @Override // xt3.InterfaceC83974a
    public TravelShopBlockComposer get() {
        return newInstance(this.travelShopTrackingProvider.get());
    }
}
