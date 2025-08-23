package com.expedia.bookings.storefront.airattach;

import com.expedia.bookings.itin.tripstore.utils.BookedTripFilter;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class AirAttachCardFactoryImpl_Factory implements InterfaceC86007c<AirAttachCardFactoryImpl> {
    private final InterfaceC83974a<BookedTripFilter> bookedTripFilterProvider;

    public AirAttachCardFactoryImpl_Factory(InterfaceC83974a<BookedTripFilter> interfaceC83974a) {
        this.bookedTripFilterProvider = interfaceC83974a;
    }

    public static AirAttachCardFactoryImpl_Factory create(InterfaceC83974a<BookedTripFilter> interfaceC83974a) {
        return new AirAttachCardFactoryImpl_Factory(interfaceC83974a);
    }

    public static AirAttachCardFactoryImpl newInstance(BookedTripFilter bookedTripFilter) {
        return new AirAttachCardFactoryImpl(bookedTripFilter);
    }

    @Override // xt3.InterfaceC83974a
    public AirAttachCardFactoryImpl get() {
        return newInstance(this.bookedTripFilterProvider.get());
    }
}
