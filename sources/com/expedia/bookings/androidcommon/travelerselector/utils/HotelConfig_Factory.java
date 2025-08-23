package com.expedia.bookings.androidcommon.travelerselector.utils;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class HotelConfig_Factory implements InterfaceC86007c<HotelConfig> {
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public HotelConfig_Factory(InterfaceC83974a<StringSource> interfaceC83974a) {
        this.stringSourceProvider = interfaceC83974a;
    }

    public static HotelConfig_Factory create(InterfaceC83974a<StringSource> interfaceC83974a) {
        return new HotelConfig_Factory(interfaceC83974a);
    }

    public static HotelConfig newInstance(StringSource stringSource) {
        return new HotelConfig(stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public HotelConfig get() {
        return newInstance(this.stringSourceProvider.get());
    }
}
