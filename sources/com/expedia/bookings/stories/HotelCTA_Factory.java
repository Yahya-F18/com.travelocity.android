package com.expedia.bookings.stories;

import com.expedia.hotels.deeplink.HotelIntentBuilder;
import com.expedia.util.LocalDateProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class HotelCTA_Factory implements InterfaceC86007c<HotelCTA> {
    private final InterfaceC83974a<LocalDateProvider> dateProvider;
    private final InterfaceC83974a<HotelIntentBuilder> hotelIntentBuilderProvider;

    public HotelCTA_Factory(InterfaceC83974a<HotelIntentBuilder> interfaceC83974a, InterfaceC83974a<LocalDateProvider> interfaceC83974a2) {
        this.hotelIntentBuilderProvider = interfaceC83974a;
        this.dateProvider = interfaceC83974a2;
    }

    public static HotelCTA_Factory create(InterfaceC83974a<HotelIntentBuilder> interfaceC83974a, InterfaceC83974a<LocalDateProvider> interfaceC83974a2) {
        return new HotelCTA_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static HotelCTA newInstance(HotelIntentBuilder hotelIntentBuilder, LocalDateProvider localDateProvider) {
        return new HotelCTA(hotelIntentBuilder, localDateProvider);
    }

    @Override // xt3.InterfaceC83974a
    public HotelCTA get() {
        return newInstance(this.hotelIntentBuilderProvider.get(), this.dateProvider.get());
    }
}
