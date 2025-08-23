package com.expedia.bookings.dagger;

import com.expedia.bookings.navigation.TripsNavigatorImpl;
import com.expedia.trips.common.navigation.TripsNavigator;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripModule_ProvideTripNavigatorFactory implements InterfaceC86007c<TripsNavigator> {
    private final InterfaceC83974a<TripsNavigatorImpl> implProvider;
    private final TripModule module;

    public TripModule_ProvideTripNavigatorFactory(TripModule tripModule, InterfaceC83974a<TripsNavigatorImpl> interfaceC83974a) {
        this.module = tripModule;
        this.implProvider = interfaceC83974a;
    }

    public static TripModule_ProvideTripNavigatorFactory create(TripModule tripModule, InterfaceC83974a<TripsNavigatorImpl> interfaceC83974a) {
        return new TripModule_ProvideTripNavigatorFactory(tripModule, interfaceC83974a);
    }

    public static TripsNavigator provideTripNavigator(TripModule tripModule, TripsNavigatorImpl tripsNavigatorImpl) {
        return (TripsNavigator) C86010f.m270122e(tripModule.provideTripNavigator(tripsNavigatorImpl));
    }

    @Override // xt3.InterfaceC83974a
    public TripsNavigator get() {
        return provideTripNavigator(this.module, this.implProvider.get());
    }
}
