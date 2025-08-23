package com.expedia.hotels.infosite.pricebreakdown;

import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.hotels.reviews.tracking.IHotelTracking;
import vt3.C78332b;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class PriceBreakDownActivityVMImpl_Factory implements InterfaceC86007c<PriceBreakDownActivityVMImpl> {
    private final InterfaceC83974a<IHotelTracking> hotelTrackingProvider;
    private final InterfaceC83974a<NamedDrawableFinder> namedDrawableFinderProvider;
    private final InterfaceC83974a<C78332b<PriceDetailData>> roomOptionSelectedSubjectProvider;

    public PriceBreakDownActivityVMImpl_Factory(InterfaceC83974a<NamedDrawableFinder> interfaceC83974a, InterfaceC83974a<C78332b<PriceDetailData>> interfaceC83974a2, InterfaceC83974a<IHotelTracking> interfaceC83974a3) {
        this.namedDrawableFinderProvider = interfaceC83974a;
        this.roomOptionSelectedSubjectProvider = interfaceC83974a2;
        this.hotelTrackingProvider = interfaceC83974a3;
    }

    public static PriceBreakDownActivityVMImpl_Factory create(InterfaceC83974a<NamedDrawableFinder> interfaceC83974a, InterfaceC83974a<C78332b<PriceDetailData>> interfaceC83974a2, InterfaceC83974a<IHotelTracking> interfaceC83974a3) {
        return new PriceBreakDownActivityVMImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static PriceBreakDownActivityVMImpl newInstance(NamedDrawableFinder namedDrawableFinder, C78332b<PriceDetailData> c78332b, IHotelTracking iHotelTracking) {
        return new PriceBreakDownActivityVMImpl(namedDrawableFinder, c78332b, iHotelTracking);
    }

    @Override // xt3.InterfaceC83974a
    public PriceBreakDownActivityVMImpl get() {
        return newInstance(this.namedDrawableFinderProvider.get(), this.roomOptionSelectedSubjectProvider.get(), this.hotelTrackingProvider.get());
    }
}
