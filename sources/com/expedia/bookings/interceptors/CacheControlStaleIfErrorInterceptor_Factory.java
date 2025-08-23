package com.expedia.bookings.interceptors;

import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CacheControlStaleIfErrorInterceptor_Factory implements InterfaceC86007c<CacheControlStaleIfErrorInterceptor> {
    private final InterfaceC83974a<PersistenceProvider> persistenceProvider;

    public CacheControlStaleIfErrorInterceptor_Factory(InterfaceC83974a<PersistenceProvider> interfaceC83974a) {
        this.persistenceProvider = interfaceC83974a;
    }

    public static CacheControlStaleIfErrorInterceptor_Factory create(InterfaceC83974a<PersistenceProvider> interfaceC83974a) {
        return new CacheControlStaleIfErrorInterceptor_Factory(interfaceC83974a);
    }

    public static CacheControlStaleIfErrorInterceptor newInstance(PersistenceProvider persistenceProvider) {
        return new CacheControlStaleIfErrorInterceptor(persistenceProvider);
    }

    @Override // xt3.InterfaceC83974a
    public CacheControlStaleIfErrorInterceptor get() {
        return newInstance(this.persistenceProvider.get());
    }
}
