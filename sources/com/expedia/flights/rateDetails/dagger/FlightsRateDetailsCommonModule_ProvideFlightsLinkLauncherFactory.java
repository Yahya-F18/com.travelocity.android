package com.expedia.flights.rateDetails.dagger;

import com.expedia.flights.shared.launchers.FlightsLinkLauncherImpl;
import e52.InterfaceC24057e1;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsRateDetailsCommonModule_ProvideFlightsLinkLauncherFactory implements InterfaceC86007c<InterfaceC24057e1> {
    private final InterfaceC83974a<FlightsLinkLauncherImpl> implProvider;
    private final FlightsRateDetailsCommonModule module;

    public FlightsRateDetailsCommonModule_ProvideFlightsLinkLauncherFactory(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule, InterfaceC83974a<FlightsLinkLauncherImpl> interfaceC83974a) {
        this.module = flightsRateDetailsCommonModule;
        this.implProvider = interfaceC83974a;
    }

    public static FlightsRateDetailsCommonModule_ProvideFlightsLinkLauncherFactory create(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule, InterfaceC83974a<FlightsLinkLauncherImpl> interfaceC83974a) {
        return new FlightsRateDetailsCommonModule_ProvideFlightsLinkLauncherFactory(flightsRateDetailsCommonModule, interfaceC83974a);
    }

    public static InterfaceC24057e1 provideFlightsLinkLauncher(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule, FlightsLinkLauncherImpl flightsLinkLauncherImpl) {
        return (InterfaceC24057e1) C86010f.m270122e(flightsRateDetailsCommonModule.provideFlightsLinkLauncher(flightsLinkLauncherImpl));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC24057e1 get() {
        return provideFlightsLinkLauncher(this.module, this.implProvider.get());
    }
}
