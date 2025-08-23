package com.expedia.bookings.androidcommon.travelerselector.utils;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class FlightConfig_Factory implements InterfaceC86007c<FlightConfig> {
    private final InterfaceC83974a<PointOfSaleSource> posProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public FlightConfig_Factory(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2) {
        this.stringSourceProvider = interfaceC83974a;
        this.posProvider = interfaceC83974a2;
    }

    public static FlightConfig_Factory create(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2) {
        return new FlightConfig_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static FlightConfig newInstance(StringSource stringSource, PointOfSaleSource pointOfSaleSource) {
        return new FlightConfig(stringSource, pointOfSaleSource);
    }

    @Override // xt3.InterfaceC83974a
    public FlightConfig get() {
        return newInstance(this.stringSourceProvider.get(), this.posProvider.get());
    }
}
