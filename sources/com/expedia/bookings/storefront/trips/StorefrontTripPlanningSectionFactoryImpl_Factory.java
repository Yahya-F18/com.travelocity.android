package com.expedia.bookings.storefront.trips;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class StorefrontTripPlanningSectionFactoryImpl_Factory implements InterfaceC86007c<StorefrontTripPlanningSectionFactoryImpl> {
    private final InterfaceC83974a<TripPlanningFullBleedImageItemFactory> fullBleedImageItemFactoryProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public StorefrontTripPlanningSectionFactoryImpl_Factory(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<TripPlanningFullBleedImageItemFactory> interfaceC83974a2) {
        this.stringSourceProvider = interfaceC83974a;
        this.fullBleedImageItemFactoryProvider = interfaceC83974a2;
    }

    public static StorefrontTripPlanningSectionFactoryImpl_Factory create(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<TripPlanningFullBleedImageItemFactory> interfaceC83974a2) {
        return new StorefrontTripPlanningSectionFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static StorefrontTripPlanningSectionFactoryImpl newInstance(StringSource stringSource, TripPlanningFullBleedImageItemFactory tripPlanningFullBleedImageItemFactory) {
        return new StorefrontTripPlanningSectionFactoryImpl(stringSource, tripPlanningFullBleedImageItemFactory);
    }

    @Override // xt3.InterfaceC83974a
    public StorefrontTripPlanningSectionFactoryImpl get() {
        return newInstance(this.stringSourceProvider.get(), this.fullBleedImageItemFactoryProvider.get());
    }
}
