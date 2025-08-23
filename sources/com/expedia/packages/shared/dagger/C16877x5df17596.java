package com.expedia.packages.shared.dagger;

import com.expedia.analytics.tracking.helpers.AnalyticsFactory;
import com.expedia.analytics.tracking.uisPrime.UISPrimeService;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.shared.dagger.PackagesSharedLibModule_ProvideAnalyticsFactory$packages_releaseFactory */
/* loaded from: classes6.dex */
public final class C16877x5df17596 implements InterfaceC86007c<AnalyticsFactory> {
    private final PackagesSharedLibModule module;
    private final InterfaceC83974a<UISPrimeService> uisPrimeServiceProvider;

    public C16877x5df17596(PackagesSharedLibModule packagesSharedLibModule, InterfaceC83974a<UISPrimeService> interfaceC83974a) {
        this.module = packagesSharedLibModule;
        this.uisPrimeServiceProvider = interfaceC83974a;
    }

    public static C16877x5df17596 create(PackagesSharedLibModule packagesSharedLibModule, InterfaceC83974a<UISPrimeService> interfaceC83974a) {
        return new C16877x5df17596(packagesSharedLibModule, interfaceC83974a);
    }

    public static AnalyticsFactory provideAnalyticsFactory$packages_release(PackagesSharedLibModule packagesSharedLibModule, UISPrimeService uISPrimeService) {
        return (AnalyticsFactory) C86010f.m270122e(packagesSharedLibModule.provideAnalyticsFactory$packages_release(uISPrimeService));
    }

    @Override // xt3.InterfaceC83974a
    public AnalyticsFactory get() {
        return provideAnalyticsFactory$packages_release(this.module, this.uisPrimeServiceProvider.get());
    }
}
