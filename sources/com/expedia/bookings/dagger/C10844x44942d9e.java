package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.confirmation.flight.factory.FlightItinConfirmationViewModelFactory;
import com.expedia.bookings.itin.confirmation.flight.factory.FlightItinConfirmationViewModelFactoryImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideFlightItinConfirmationViewModelFactory$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10844x44942d9e implements InterfaceC86007c<FlightItinConfirmationViewModelFactory> {
    private final InterfaceC83974a<FlightItinConfirmationViewModelFactoryImpl> factoryProvider;
    private final ItinConfirmationScreenModule module;

    public C10844x44942d9e(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<FlightItinConfirmationViewModelFactoryImpl> interfaceC83974a) {
        this.module = itinConfirmationScreenModule;
        this.factoryProvider = interfaceC83974a;
    }

    public static C10844x44942d9e create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<FlightItinConfirmationViewModelFactoryImpl> interfaceC83974a) {
        return new C10844x44942d9e(itinConfirmationScreenModule, interfaceC83974a);
    }

    public static FlightItinConfirmationViewModelFactory provideFlightItinConfirmationViewModelFactory$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule, FlightItinConfirmationViewModelFactoryImpl flightItinConfirmationViewModelFactoryImpl) {
        return (FlightItinConfirmationViewModelFactory) C86010f.m270122e(itinConfirmationScreenModule.provideFlightItinConfirmationViewModelFactory$trips_release(flightItinConfirmationViewModelFactoryImpl));
    }

    @Override // xt3.InterfaceC83974a
    public FlightItinConfirmationViewModelFactory get() {
        return provideFlightItinConfirmationViewModelFactory$trips_release(this.module, this.factoryProvider.get());
    }
}
