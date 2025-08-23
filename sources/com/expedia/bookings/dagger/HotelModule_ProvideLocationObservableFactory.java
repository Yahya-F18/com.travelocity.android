package com.expedia.bookings.dagger;

import android.content.Context;
import android.location.Location;
import ws3.AbstractC80849q;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvideLocationObservableFactory implements InterfaceC86007c<AbstractC80849q<Location>> {
    private final InterfaceC83974a<Context> contextProvider;
    private final HotelModule module;

    public HotelModule_ProvideLocationObservableFactory(HotelModule hotelModule, InterfaceC83974a<Context> interfaceC83974a) {
        this.module = hotelModule;
        this.contextProvider = interfaceC83974a;
    }

    public static HotelModule_ProvideLocationObservableFactory create(HotelModule hotelModule, InterfaceC83974a<Context> interfaceC83974a) {
        return new HotelModule_ProvideLocationObservableFactory(hotelModule, interfaceC83974a);
    }

    public static AbstractC80849q<Location> provideLocationObservable(HotelModule hotelModule, Context context) {
        return (AbstractC80849q) C86010f.m270122e(hotelModule.provideLocationObservable(context));
    }

    @Override // xt3.InterfaceC83974a
    public AbstractC80849q<Location> get() {
        return provideLocationObservable(this.module, this.contextProvider.get());
    }
}
