package com.expedia.flights.flightsInfoSite.p116di;

import com.expedia.flights.shared.launchers.FlightsLinkLauncherImpl;
import e52.InterfaceC24057e1;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsInfoSiteModule_FlightsLinkLauncherFactory implements InterfaceC86007c<InterfaceC24057e1> {
    private final InterfaceC83974a<FlightsLinkLauncherImpl> flightsLinkLauncherImplProvider;
    private final FlightsInfoSiteModule module;

    public FlightsInfoSiteModule_FlightsLinkLauncherFactory(FlightsInfoSiteModule flightsInfoSiteModule, InterfaceC83974a<FlightsLinkLauncherImpl> interfaceC83974a) {
        this.module = flightsInfoSiteModule;
        this.flightsLinkLauncherImplProvider = interfaceC83974a;
    }

    public static FlightsInfoSiteModule_FlightsLinkLauncherFactory create(FlightsInfoSiteModule flightsInfoSiteModule, InterfaceC83974a<FlightsLinkLauncherImpl> interfaceC83974a) {
        return new FlightsInfoSiteModule_FlightsLinkLauncherFactory(flightsInfoSiteModule, interfaceC83974a);
    }

    public static InterfaceC24057e1 flightsLinkLauncher(FlightsInfoSiteModule flightsInfoSiteModule, FlightsLinkLauncherImpl flightsLinkLauncherImpl) {
        return (InterfaceC24057e1) C86010f.m270122e(flightsInfoSiteModule.flightsLinkLauncher(flightsLinkLauncherImpl));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC24057e1 get() {
        return flightsLinkLauncher(this.module, this.flightsLinkLauncherImplProvider.get());
    }
}
