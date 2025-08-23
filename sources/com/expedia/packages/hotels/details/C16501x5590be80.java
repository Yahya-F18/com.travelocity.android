package com.expedia.packages.hotels.details;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import uz2.InterfaceC76873n;
import vj0.InterfaceC77835d;
import wb2.InterfaceC79132l;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.hotels.details.PackagesHotelDetailFragmentModule_ProvideLodgingPriceAlertsViewModelFactory */
/* loaded from: classes6.dex */
public final class C16501x5590be80 implements InterfaceC86007c<InterfaceC79132l> {
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final PackagesHotelDetailFragmentModule module;
    private final InterfaceC83974a<InterfaceC76873n> sharedUIRepoProvider;
    private final InterfaceC83974a<InterfaceC77835d> signalProvider;

    public C16501x5590be80(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, InterfaceC83974a<InterfaceC76873n> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2, InterfaceC83974a<InterfaceC77835d> interfaceC83974a3) {
        this.module = packagesHotelDetailFragmentModule;
        this.sharedUIRepoProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
        this.signalProvider = interfaceC83974a3;
    }

    public static C16501x5590be80 create(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, InterfaceC83974a<InterfaceC76873n> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2, InterfaceC83974a<InterfaceC77835d> interfaceC83974a3) {
        return new C16501x5590be80(packagesHotelDetailFragmentModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static InterfaceC79132l provideLodgingPriceAlertsViewModel(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, InterfaceC76873n interfaceC76873n, BexApiContextInputProvider bexApiContextInputProvider, InterfaceC77835d interfaceC77835d) {
        return (InterfaceC79132l) C86010f.m270122e(packagesHotelDetailFragmentModule.provideLodgingPriceAlertsViewModel(interfaceC76873n, bexApiContextInputProvider, interfaceC77835d));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC79132l get() {
        return provideLodgingPriceAlertsViewModel(this.module, this.sharedUIRepoProvider.get(), this.contextInputProvider.get(), this.signalProvider.get());
    }
}
