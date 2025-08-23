package com.expedia.bookings.interceptors;

import com.expedia.offline.purge.TripsCachePurgeHandler;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CacheHeaderInterceptor_Factory implements InterfaceC86007c<CacheHeaderInterceptor> {
    private final InterfaceC83974a<TripsCachePurgeHandler> tripsCachePurgeHandlerProvider;

    public CacheHeaderInterceptor_Factory(InterfaceC83974a<TripsCachePurgeHandler> interfaceC83974a) {
        this.tripsCachePurgeHandlerProvider = interfaceC83974a;
    }

    public static CacheHeaderInterceptor_Factory create(InterfaceC83974a<TripsCachePurgeHandler> interfaceC83974a) {
        return new CacheHeaderInterceptor_Factory(interfaceC83974a);
    }

    public static CacheHeaderInterceptor newInstance(TripsCachePurgeHandler tripsCachePurgeHandler) {
        return new CacheHeaderInterceptor(tripsCachePurgeHandler);
    }

    @Override // xt3.InterfaceC83974a
    public CacheHeaderInterceptor get() {
        return newInstance(this.tripsCachePurgeHandlerProvider.get());
    }
}
