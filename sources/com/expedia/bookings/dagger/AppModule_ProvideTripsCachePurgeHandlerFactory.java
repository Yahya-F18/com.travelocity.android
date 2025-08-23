package com.expedia.bookings.dagger;

import com.expedia.offline.purge.TripsCachePurgeHandler;
import com.expedia.offline.purge.TripsCachePurgeHandlerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideTripsCachePurgeHandlerFactory implements InterfaceC86007c<TripsCachePurgeHandler> {
    private final InterfaceC83974a<TripsCachePurgeHandlerImpl> implProvider;

    public AppModule_ProvideTripsCachePurgeHandlerFactory(InterfaceC83974a<TripsCachePurgeHandlerImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideTripsCachePurgeHandlerFactory create(InterfaceC83974a<TripsCachePurgeHandlerImpl> interfaceC83974a) {
        return new AppModule_ProvideTripsCachePurgeHandlerFactory(interfaceC83974a);
    }

    public static TripsCachePurgeHandler provideTripsCachePurgeHandler(TripsCachePurgeHandlerImpl tripsCachePurgeHandlerImpl) {
        return (TripsCachePurgeHandler) C86010f.m270122e(AppModule.INSTANCE.provideTripsCachePurgeHandler(tripsCachePurgeHandlerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public TripsCachePurgeHandler get() {
        return provideTripsCachePurgeHandler(this.implProvider.get());
    }
}
