package com.expedia.offline.dagger;

import com.expedia.offline.TripsOfflineDataFetchHandler;
import com.expedia.offline.sdui.TripsOfflineDataFetchHandlerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class TripsOfflineModule_ProvideSDUIDataFetchHandlerFactory implements InterfaceC86007c<TripsOfflineDataFetchHandler> {
    private final InterfaceC83974a<TripsOfflineDataFetchHandlerImpl> implProvider;
    private final TripsOfflineModule module;

    public TripsOfflineModule_ProvideSDUIDataFetchHandlerFactory(TripsOfflineModule tripsOfflineModule, InterfaceC83974a<TripsOfflineDataFetchHandlerImpl> interfaceC83974a) {
        this.module = tripsOfflineModule;
        this.implProvider = interfaceC83974a;
    }

    public static TripsOfflineModule_ProvideSDUIDataFetchHandlerFactory create(TripsOfflineModule tripsOfflineModule, InterfaceC83974a<TripsOfflineDataFetchHandlerImpl> interfaceC83974a) {
        return new TripsOfflineModule_ProvideSDUIDataFetchHandlerFactory(tripsOfflineModule, interfaceC83974a);
    }

    public static TripsOfflineDataFetchHandler provideSDUIDataFetchHandler(TripsOfflineModule tripsOfflineModule, TripsOfflineDataFetchHandlerImpl tripsOfflineDataFetchHandlerImpl) {
        return (TripsOfflineDataFetchHandler) C86010f.m270122e(tripsOfflineModule.provideSDUIDataFetchHandler(tripsOfflineDataFetchHandlerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public TripsOfflineDataFetchHandler get() {
        return provideSDUIDataFetchHandler(this.module, this.implProvider.get());
    }
}
