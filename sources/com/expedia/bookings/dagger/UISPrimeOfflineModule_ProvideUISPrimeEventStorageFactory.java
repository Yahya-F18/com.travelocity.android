package com.expedia.bookings.dagger;

import com.expedia.analytics.uisprime.UISPrimeEventStorage;
import com.expedia.analytics.uisprime.UISPrimeStreamProvider;
import com.expedia.analytics.uisprime.UISPrimeWorkScheduler;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UISPrimeOfflineModule_ProvideUISPrimeEventStorageFactory implements InterfaceC86007c<UISPrimeEventStorage> {
    private final UISPrimeOfflineModule module;
    private final InterfaceC83974a<UISPrimeStreamProvider> streamProvider;
    private final InterfaceC83974a<UISPrimeWorkScheduler> workSchedulerProvider;

    public UISPrimeOfflineModule_ProvideUISPrimeEventStorageFactory(UISPrimeOfflineModule uISPrimeOfflineModule, InterfaceC83974a<UISPrimeStreamProvider> interfaceC83974a, InterfaceC83974a<UISPrimeWorkScheduler> interfaceC83974a2) {
        this.module = uISPrimeOfflineModule;
        this.streamProvider = interfaceC83974a;
        this.workSchedulerProvider = interfaceC83974a2;
    }

    public static UISPrimeOfflineModule_ProvideUISPrimeEventStorageFactory create(UISPrimeOfflineModule uISPrimeOfflineModule, InterfaceC83974a<UISPrimeStreamProvider> interfaceC83974a, InterfaceC83974a<UISPrimeWorkScheduler> interfaceC83974a2) {
        return new UISPrimeOfflineModule_ProvideUISPrimeEventStorageFactory(uISPrimeOfflineModule, interfaceC83974a, interfaceC83974a2);
    }

    public static UISPrimeEventStorage provideUISPrimeEventStorage(UISPrimeOfflineModule uISPrimeOfflineModule, UISPrimeStreamProvider uISPrimeStreamProvider, UISPrimeWorkScheduler uISPrimeWorkScheduler) {
        return (UISPrimeEventStorage) C86010f.m270122e(uISPrimeOfflineModule.provideUISPrimeEventStorage(uISPrimeStreamProvider, uISPrimeWorkScheduler));
    }

    @Override // xt3.InterfaceC83974a
    public UISPrimeEventStorage get() {
        return provideUISPrimeEventStorage(this.module, this.streamProvider.get(), this.workSchedulerProvider.get());
    }
}
