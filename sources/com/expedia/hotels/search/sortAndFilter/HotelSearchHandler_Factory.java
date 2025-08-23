package com.expedia.hotels.search.sortAndFilter;

import com.expedia.hotels.utils.HotelSortAndFilterManager;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class HotelSearchHandler_Factory implements InterfaceC86007c<HotelSearchHandler> {
    private final InterfaceC83974a<HotelSortAndFilterManager> sortAndFilterManagerProvider;

    public HotelSearchHandler_Factory(InterfaceC83974a<HotelSortAndFilterManager> interfaceC83974a) {
        this.sortAndFilterManagerProvider = interfaceC83974a;
    }

    public static HotelSearchHandler_Factory create(InterfaceC83974a<HotelSortAndFilterManager> interfaceC83974a) {
        return new HotelSearchHandler_Factory(interfaceC83974a);
    }

    public static HotelSearchHandler newInstance(HotelSortAndFilterManager hotelSortAndFilterManager) {
        return new HotelSearchHandler(hotelSortAndFilterManager);
    }

    @Override // xt3.InterfaceC83974a
    public HotelSearchHandler get() {
        return newInstance(this.sortAndFilterManagerProvider.get());
    }
}
