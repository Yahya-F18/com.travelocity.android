package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository;
import com.expedia.bookings.itin.tripstore.data.ItinFlight;
import java.util.List;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinConfirmationScreenModule_ProvideFlights$trips_releaseFactory implements InterfaceC86007c<List<ItinFlight>> {
    private final ItinConfirmationScreenModule module;
    private final InterfaceC83974a<ItinConfirmationRepository> repositoryProvider;

    public ItinConfirmationScreenModule_ProvideFlights$trips_releaseFactory(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a) {
        this.module = itinConfirmationScreenModule;
        this.repositoryProvider = interfaceC83974a;
    }

    public static ItinConfirmationScreenModule_ProvideFlights$trips_releaseFactory create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a) {
        return new ItinConfirmationScreenModule_ProvideFlights$trips_releaseFactory(itinConfirmationScreenModule, interfaceC83974a);
    }

    @Override // xt3.InterfaceC83974a
    public List<ItinFlight> get() {
        return this.module.provideFlights$trips_release(this.repositoryProvider.get());
    }
}
