package com.expedia.flights.postAncillaryBooking.dagger;

import com.expedia.flights.shared.launchers.FlightsLinkLauncherImpl;
import e52.InterfaceC24057e1;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class PostAncillaryMerchModule_ProvideFlightsLinkLauncherFactory implements InterfaceC86007c<InterfaceC24057e1> {
    private final InterfaceC83974a<FlightsLinkLauncherImpl> implProvider;
    private final PostAncillaryMerchModule module;

    public PostAncillaryMerchModule_ProvideFlightsLinkLauncherFactory(PostAncillaryMerchModule postAncillaryMerchModule, InterfaceC83974a<FlightsLinkLauncherImpl> interfaceC83974a) {
        this.module = postAncillaryMerchModule;
        this.implProvider = interfaceC83974a;
    }

    public static PostAncillaryMerchModule_ProvideFlightsLinkLauncherFactory create(PostAncillaryMerchModule postAncillaryMerchModule, InterfaceC83974a<FlightsLinkLauncherImpl> interfaceC83974a) {
        return new PostAncillaryMerchModule_ProvideFlightsLinkLauncherFactory(postAncillaryMerchModule, interfaceC83974a);
    }

    public static InterfaceC24057e1 provideFlightsLinkLauncher(PostAncillaryMerchModule postAncillaryMerchModule, FlightsLinkLauncherImpl flightsLinkLauncherImpl) {
        return (InterfaceC24057e1) C86010f.m270122e(postAncillaryMerchModule.provideFlightsLinkLauncher(flightsLinkLauncherImpl));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC24057e1 get() {
        return provideFlightsLinkLauncher(this.module, this.implProvider.get());
    }
}
