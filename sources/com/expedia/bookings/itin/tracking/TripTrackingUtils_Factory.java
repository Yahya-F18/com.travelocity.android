package com.expedia.bookings.itin.tracking;

import com.expedia.bookings.itin.tripstore.utils.InMemoryItins;
import com.expedia.bookings.utils.DateTimeSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripTrackingUtils_Factory implements InterfaceC86007c<TripTrackingUtils> {
    private final InterfaceC83974a<DateTimeSource> dateTimeSourceProvider;
    private final InterfaceC83974a<InMemoryItins> inMemoryItinsProvider;

    public TripTrackingUtils_Factory(InterfaceC83974a<InMemoryItins> interfaceC83974a, InterfaceC83974a<DateTimeSource> interfaceC83974a2) {
        this.inMemoryItinsProvider = interfaceC83974a;
        this.dateTimeSourceProvider = interfaceC83974a2;
    }

    public static TripTrackingUtils_Factory create(InterfaceC83974a<InMemoryItins> interfaceC83974a, InterfaceC83974a<DateTimeSource> interfaceC83974a2) {
        return new TripTrackingUtils_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static TripTrackingUtils newInstance(InMemoryItins inMemoryItins, DateTimeSource dateTimeSource) {
        return new TripTrackingUtils(inMemoryItins, dateTimeSource);
    }

    @Override // xt3.InterfaceC83974a
    public TripTrackingUtils get() {
        return newInstance(this.inMemoryItinsProvider.get(), this.dateTimeSourceProvider.get());
    }
}
