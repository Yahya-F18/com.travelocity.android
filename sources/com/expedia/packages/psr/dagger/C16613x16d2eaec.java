package com.expedia.packages.psr.dagger;

import com.expedia.flights.shared.launchers.FlightsLinkLauncherImpl;
import e52.InterfaceC24057e1;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.psr.dagger.PackagesSearchResultsFragmentModule_ProvideFlightsLinkLauncherFactory */
/* loaded from: classes6.dex */
public final class C16613x16d2eaec implements InterfaceC86007c<InterfaceC24057e1> {
    private final InterfaceC83974a<FlightsLinkLauncherImpl> implProvider;
    private final PackagesSearchResultsFragmentModule module;

    public C16613x16d2eaec(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<FlightsLinkLauncherImpl> interfaceC83974a) {
        this.module = packagesSearchResultsFragmentModule;
        this.implProvider = interfaceC83974a;
    }

    public static C16613x16d2eaec create(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<FlightsLinkLauncherImpl> interfaceC83974a) {
        return new C16613x16d2eaec(packagesSearchResultsFragmentModule, interfaceC83974a);
    }

    public static InterfaceC24057e1 provideFlightsLinkLauncher(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, FlightsLinkLauncherImpl flightsLinkLauncherImpl) {
        return (InterfaceC24057e1) C86010f.m270122e(packagesSearchResultsFragmentModule.provideFlightsLinkLauncher(flightsLinkLauncherImpl));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC24057e1 get() {
        return provideFlightsLinkLauncher(this.module, this.implProvider.get());
    }
}
