package com.expedia.packages.psr.dagger;

import com.expedia.flights.shared.navigation.FlightsNavigationSource;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.psr.dagger.PackagesSearchResultsFragmentModule_ProvideFlightsNavigationSourceFactory */
/* loaded from: classes6.dex */
public final class C16614xc17495b7 implements InterfaceC86007c<FlightsNavigationSource> {
    private final PackagesSearchResultsFragmentModule module;

    public C16614xc17495b7(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule) {
        this.module = packagesSearchResultsFragmentModule;
    }

    public static C16614xc17495b7 create(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule) {
        return new C16614xc17495b7(packagesSearchResultsFragmentModule);
    }

    public static FlightsNavigationSource provideFlightsNavigationSource(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule) {
        return (FlightsNavigationSource) C86010f.m270122e(packagesSearchResultsFragmentModule.provideFlightsNavigationSource());
    }

    @Override // xt3.InterfaceC83974a
    public FlightsNavigationSource get() {
        return provideFlightsNavigationSource(this.module);
    }
}
