package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.confirmation.flight.FlightItinConfirmationTimingInfoViewModelImpl;
import com.expedia.bookings.itin.tripstore.data.ItinFlight;
import java.util.List;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideFlightTimingsViewModels$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10846x33a94cef implements InterfaceC86007c<List<FlightItinConfirmationTimingInfoViewModelImpl>> {
    private final InterfaceC83974a<List<ItinFlight>> flightsProvider;
    private final ItinConfirmationScreenModule module;
    private final InterfaceC83974a<IFetchResources> resourceSourceProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public C10846x33a94cef(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<List<ItinFlight>> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<IFetchResources> interfaceC83974a3) {
        this.module = itinConfirmationScreenModule;
        this.flightsProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
        this.resourceSourceProvider = interfaceC83974a3;
    }

    public static C10846x33a94cef create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<List<ItinFlight>> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<IFetchResources> interfaceC83974a3) {
        return new C10846x33a94cef(itinConfirmationScreenModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static List<FlightItinConfirmationTimingInfoViewModelImpl> provideFlightTimingsViewModels$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule, List<ItinFlight> list, StringSource stringSource, IFetchResources iFetchResources) {
        return (List) C86010f.m270122e(itinConfirmationScreenModule.provideFlightTimingsViewModels$trips_release(list, stringSource, iFetchResources));
    }

    @Override // xt3.InterfaceC83974a
    public List<FlightItinConfirmationTimingInfoViewModelImpl> get() {
        return provideFlightTimingsViewModels$trips_release(this.module, this.flightsProvider.get(), this.stringSourceProvider.get(), this.resourceSourceProvider.get());
    }
}
