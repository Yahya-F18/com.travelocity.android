package com.expedia.bookings.dagger;

import com.expedia.bookings.data.HotelMediaProvider;
import com.expedia.bookings.data.HotelMediaSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideHotelMediaSourceFactory implements InterfaceC86007c<HotelMediaSource> {
    private final InterfaceC83974a<HotelMediaProvider> hotelMediaProvider;

    public AppModule_ProvideHotelMediaSourceFactory(InterfaceC83974a<HotelMediaProvider> interfaceC83974a) {
        this.hotelMediaProvider = interfaceC83974a;
    }

    public static AppModule_ProvideHotelMediaSourceFactory create(InterfaceC83974a<HotelMediaProvider> interfaceC83974a) {
        return new AppModule_ProvideHotelMediaSourceFactory(interfaceC83974a);
    }

    public static HotelMediaSource provideHotelMediaSource(HotelMediaProvider hotelMediaProvider) {
        return (HotelMediaSource) C86010f.m270122e(AppModule.INSTANCE.provideHotelMediaSource(hotelMediaProvider));
    }

    @Override // xt3.InterfaceC83974a
    public HotelMediaSource get() {
        return provideHotelMediaSource(this.hotelMediaProvider.get());
    }
}
