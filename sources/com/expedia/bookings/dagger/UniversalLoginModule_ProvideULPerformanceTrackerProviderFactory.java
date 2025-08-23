package com.expedia.bookings.dagger;

import d23.InterfaceC21207i;
import tj0.InterfaceC72640c0;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UniversalLoginModule_ProvideULPerformanceTrackerProviderFactory implements InterfaceC86007c<InterfaceC21207i> {
    private final UniversalLoginModule module;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackerProvider;

    public UniversalLoginModule_ProvideULPerformanceTrackerProviderFactory(UniversalLoginModule universalLoginModule, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a) {
        this.module = universalLoginModule;
        this.rumTrackerProvider = interfaceC83974a;
    }

    public static UniversalLoginModule_ProvideULPerformanceTrackerProviderFactory create(UniversalLoginModule universalLoginModule, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a) {
        return new UniversalLoginModule_ProvideULPerformanceTrackerProviderFactory(universalLoginModule, interfaceC83974a);
    }

    public static InterfaceC21207i provideULPerformanceTrackerProvider(UniversalLoginModule universalLoginModule, InterfaceC72640c0 interfaceC72640c0) {
        return (InterfaceC21207i) C86010f.m270122e(universalLoginModule.provideULPerformanceTrackerProvider(interfaceC72640c0));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC21207i get() {
        return provideULPerformanceTrackerProvider(this.module, this.rumTrackerProvider.get());
    }
}
