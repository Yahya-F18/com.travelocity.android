package com.expedia.bookings.data;

import android.content.Context;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelMediaProvider_Factory implements InterfaceC86007c<HotelMediaProvider> {
    private final InterfaceC83974a<Context> contextProvider;

    public HotelMediaProvider_Factory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static HotelMediaProvider_Factory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new HotelMediaProvider_Factory(interfaceC83974a);
    }

    public static HotelMediaProvider newInstance(Context context) {
        return new HotelMediaProvider(context);
    }

    @Override // xt3.InterfaceC83974a
    public HotelMediaProvider get() {
        return newInstance(this.contextProvider.get());
    }
}
