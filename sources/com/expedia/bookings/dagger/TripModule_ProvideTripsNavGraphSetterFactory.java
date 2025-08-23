package com.expedia.bookings.dagger;

import com.expedia.trips.common.navigation.TripsNavGraphSetter;
import com.expedia.trips.common.navigation.TripsNavGraphSetterImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripModule_ProvideTripsNavGraphSetterFactory implements InterfaceC86007c<TripsNavGraphSetter> {
    private final InterfaceC83974a<TripsNavGraphSetterImpl> implProvider;
    private final TripModule module;

    public TripModule_ProvideTripsNavGraphSetterFactory(TripModule tripModule, InterfaceC83974a<TripsNavGraphSetterImpl> interfaceC83974a) {
        this.module = tripModule;
        this.implProvider = interfaceC83974a;
    }

    public static TripModule_ProvideTripsNavGraphSetterFactory create(TripModule tripModule, InterfaceC83974a<TripsNavGraphSetterImpl> interfaceC83974a) {
        return new TripModule_ProvideTripsNavGraphSetterFactory(tripModule, interfaceC83974a);
    }

    public static TripsNavGraphSetter provideTripsNavGraphSetter(TripModule tripModule, TripsNavGraphSetterImpl tripsNavGraphSetterImpl) {
        return (TripsNavGraphSetter) C86010f.m270122e(tripModule.provideTripsNavGraphSetter(tripsNavGraphSetterImpl));
    }

    @Override // xt3.InterfaceC83974a
    public TripsNavGraphSetter get() {
        return provideTripsNavGraphSetter(this.module, this.implProvider.get());
    }
}
