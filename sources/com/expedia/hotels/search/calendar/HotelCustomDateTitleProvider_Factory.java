package com.expedia.hotels.search.calendar;

import com.expedia.bookings.utils.LocalDateTimeSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class HotelCustomDateTitleProvider_Factory implements InterfaceC86007c<HotelCustomDateTitleProvider> {
    private final InterfaceC83974a<LocalDateTimeSource> localDateTimeSourceProvider;

    public HotelCustomDateTitleProvider_Factory(InterfaceC83974a<LocalDateTimeSource> interfaceC83974a) {
        this.localDateTimeSourceProvider = interfaceC83974a;
    }

    public static HotelCustomDateTitleProvider_Factory create(InterfaceC83974a<LocalDateTimeSource> interfaceC83974a) {
        return new HotelCustomDateTitleProvider_Factory(interfaceC83974a);
    }

    public static HotelCustomDateTitleProvider newInstance(LocalDateTimeSource localDateTimeSource) {
        return new HotelCustomDateTitleProvider(localDateTimeSource);
    }

    @Override // xt3.InterfaceC83974a
    public HotelCustomDateTitleProvider get() {
        return newInstance(this.localDateTimeSourceProvider.get());
    }
}
