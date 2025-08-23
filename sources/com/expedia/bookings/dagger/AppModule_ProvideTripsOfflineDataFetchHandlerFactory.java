package com.expedia.bookings.dagger;

import com.expedia.offline.TripsInitiateOfflineResultRefreshHandler;
import com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideTripsOfflineDataFetchHandlerFactory implements InterfaceC86007c<TripsInitiateOfflineResultRefreshHandler> {
    private final InterfaceC83974a<TripsInitiateOfflineResultRefreshHandlerImpl> implProvider;

    public AppModule_ProvideTripsOfflineDataFetchHandlerFactory(InterfaceC83974a<TripsInitiateOfflineResultRefreshHandlerImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideTripsOfflineDataFetchHandlerFactory create(InterfaceC83974a<TripsInitiateOfflineResultRefreshHandlerImpl> interfaceC83974a) {
        return new AppModule_ProvideTripsOfflineDataFetchHandlerFactory(interfaceC83974a);
    }

    public static TripsInitiateOfflineResultRefreshHandler provideTripsOfflineDataFetchHandler(TripsInitiateOfflineResultRefreshHandlerImpl tripsInitiateOfflineResultRefreshHandlerImpl) {
        return (TripsInitiateOfflineResultRefreshHandler) C86010f.m270122e(AppModule.INSTANCE.provideTripsOfflineDataFetchHandler(tripsInitiateOfflineResultRefreshHandlerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public TripsInitiateOfflineResultRefreshHandler get() {
        return provideTripsOfflineDataFetchHandler(this.implProvider.get());
    }
}
