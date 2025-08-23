package com.expedia.bookings.dagger;

import com.expedia.analytics.tracking.uisPrime.UISPrimeAPI;
import com.expedia.analytics.tracking.uisPrime.UISPrimeService;
import com.expedia.analytics.uisprime.UISPrimeEventStorage;
import com.expedia.bookings.utils.network.NetworkConnectionManager;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UISPrimeOfflineModule_ProvideUISPrimeLoggerFactory implements InterfaceC86007c<UISPrimeService> {
    private final InterfaceC83974a<UISPrimeAPI> apiProvider;
    private final UISPrimeOfflineModule module;
    private final InterfaceC83974a<NetworkConnectionManager> networkConnectionManagerProvider;
    private final InterfaceC83974a<UISPrimeEventStorage> uisPrimeEventStorageLoggerProvider;

    public UISPrimeOfflineModule_ProvideUISPrimeLoggerFactory(UISPrimeOfflineModule uISPrimeOfflineModule, InterfaceC83974a<UISPrimeAPI> interfaceC83974a, InterfaceC83974a<UISPrimeEventStorage> interfaceC83974a2, InterfaceC83974a<NetworkConnectionManager> interfaceC83974a3) {
        this.module = uISPrimeOfflineModule;
        this.apiProvider = interfaceC83974a;
        this.uisPrimeEventStorageLoggerProvider = interfaceC83974a2;
        this.networkConnectionManagerProvider = interfaceC83974a3;
    }

    public static UISPrimeOfflineModule_ProvideUISPrimeLoggerFactory create(UISPrimeOfflineModule uISPrimeOfflineModule, InterfaceC83974a<UISPrimeAPI> interfaceC83974a, InterfaceC83974a<UISPrimeEventStorage> interfaceC83974a2, InterfaceC83974a<NetworkConnectionManager> interfaceC83974a3) {
        return new UISPrimeOfflineModule_ProvideUISPrimeLoggerFactory(uISPrimeOfflineModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static UISPrimeService provideUISPrimeLogger(UISPrimeOfflineModule uISPrimeOfflineModule, UISPrimeAPI uISPrimeAPI, UISPrimeEventStorage uISPrimeEventStorage, NetworkConnectionManager networkConnectionManager) {
        return (UISPrimeService) C86010f.m270122e(uISPrimeOfflineModule.provideUISPrimeLogger(uISPrimeAPI, uISPrimeEventStorage, networkConnectionManager));
    }

    @Override // xt3.InterfaceC83974a
    public UISPrimeService get() {
        return provideUISPrimeLogger(this.module, this.apiProvider.get(), this.uisPrimeEventStorageLoggerProvider.get(), this.networkConnectionManagerProvider.get());
    }
}
