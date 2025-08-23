package com.expedia.flights.results.dagger;

import com.expedia.flights.shared.launchers.FlightsLinkLauncherImpl;
import e52.InterfaceC24057e1;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsResultModule_ProvideFlightsLinkLauncherFactory implements InterfaceC86007c<InterfaceC24057e1> {
    private final InterfaceC83974a<FlightsLinkLauncherImpl> implProvider;
    private final FlightsResultModule module;

    public FlightsResultModule_ProvideFlightsLinkLauncherFactory(FlightsResultModule flightsResultModule, InterfaceC83974a<FlightsLinkLauncherImpl> interfaceC83974a) {
        this.module = flightsResultModule;
        this.implProvider = interfaceC83974a;
    }

    public static FlightsResultModule_ProvideFlightsLinkLauncherFactory create(FlightsResultModule flightsResultModule, InterfaceC83974a<FlightsLinkLauncherImpl> interfaceC83974a) {
        return new FlightsResultModule_ProvideFlightsLinkLauncherFactory(flightsResultModule, interfaceC83974a);
    }

    public static InterfaceC24057e1 provideFlightsLinkLauncher(FlightsResultModule flightsResultModule, FlightsLinkLauncherImpl flightsLinkLauncherImpl) {
        return (InterfaceC24057e1) C86010f.m270122e(flightsResultModule.provideFlightsLinkLauncher(flightsLinkLauncherImpl));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC24057e1 get() {
        return provideFlightsLinkLauncher(this.module, this.implProvider.get());
    }
}
