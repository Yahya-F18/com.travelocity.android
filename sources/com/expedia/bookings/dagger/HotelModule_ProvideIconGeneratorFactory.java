package com.expedia.bookings.dagger;

import android.content.Context;
import com.google.maps.android.p156ui.C19453a;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvideIconGeneratorFactory implements InterfaceC86007c<C19453a> {
    private final InterfaceC83974a<Context> applicationContextProvider;
    private final HotelModule module;

    public HotelModule_ProvideIconGeneratorFactory(HotelModule hotelModule, InterfaceC83974a<Context> interfaceC83974a) {
        this.module = hotelModule;
        this.applicationContextProvider = interfaceC83974a;
    }

    public static HotelModule_ProvideIconGeneratorFactory create(HotelModule hotelModule, InterfaceC83974a<Context> interfaceC83974a) {
        return new HotelModule_ProvideIconGeneratorFactory(hotelModule, interfaceC83974a);
    }

    public static C19453a provideIconGenerator(HotelModule hotelModule, Context context) {
        return (C19453a) C86010f.m270122e(hotelModule.provideIconGenerator(context));
    }

    @Override // xt3.InterfaceC83974a
    public C19453a get() {
        return provideIconGenerator(this.module, this.applicationContextProvider.get());
    }
}
