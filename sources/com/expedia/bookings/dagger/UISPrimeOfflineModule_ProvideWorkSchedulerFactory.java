package com.expedia.bookings.dagger;

import androidx.work.AbstractC4905h0;
import com.expedia.analytics.uisprime.UISPrimeWorkScheduler;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UISPrimeOfflineModule_ProvideWorkSchedulerFactory implements InterfaceC86007c<UISPrimeWorkScheduler> {
    private final UISPrimeOfflineModule module;
    private final InterfaceC83974a<AbstractC4905h0> workManagerProvider;

    public UISPrimeOfflineModule_ProvideWorkSchedulerFactory(UISPrimeOfflineModule uISPrimeOfflineModule, InterfaceC83974a<AbstractC4905h0> interfaceC83974a) {
        this.module = uISPrimeOfflineModule;
        this.workManagerProvider = interfaceC83974a;
    }

    public static UISPrimeOfflineModule_ProvideWorkSchedulerFactory create(UISPrimeOfflineModule uISPrimeOfflineModule, InterfaceC83974a<AbstractC4905h0> interfaceC83974a) {
        return new UISPrimeOfflineModule_ProvideWorkSchedulerFactory(uISPrimeOfflineModule, interfaceC83974a);
    }

    public static UISPrimeWorkScheduler provideWorkScheduler(UISPrimeOfflineModule uISPrimeOfflineModule, AbstractC4905h0 abstractC4905h0) {
        return (UISPrimeWorkScheduler) C86010f.m270122e(uISPrimeOfflineModule.provideWorkScheduler(abstractC4905h0));
    }

    @Override // xt3.InterfaceC83974a
    public UISPrimeWorkScheduler get() {
        return provideWorkScheduler(this.module, this.workManagerProvider.get());
    }
}
