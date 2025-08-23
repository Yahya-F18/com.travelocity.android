package com.expedia.bookings.services.abandonedCheckout;

import com.expedia.bookings.cache.RateLimiter;
import com.expedia.bookings.services.repo.EGOfflineDataSource;
import kotlin.coroutines.CoroutineContext;
import ss.AbandonedCheckoutQuery;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class AbandonedCheckoutRepoImpl_Factory implements InterfaceC86007c<AbandonedCheckoutRepoImpl> {
    private final InterfaceC83974a<CoroutineContext> coroutineContextProvider;
    private final InterfaceC83974a<AbandonedCheckoutDataSource> networkDataSourceProvider;
    private final InterfaceC83974a<EGOfflineDataSource<String, AbandonedCheckoutQuery.Data>> offlineDataSourceProvider;
    private final InterfaceC83974a<RateLimiter<String>> rateLimiterProvider;

    public AbandonedCheckoutRepoImpl_Factory(InterfaceC83974a<CoroutineContext> interfaceC83974a, InterfaceC83974a<EGOfflineDataSource<String, AbandonedCheckoutQuery.Data>> interfaceC83974a2, InterfaceC83974a<AbandonedCheckoutDataSource> interfaceC83974a3, InterfaceC83974a<RateLimiter<String>> interfaceC83974a4) {
        this.coroutineContextProvider = interfaceC83974a;
        this.offlineDataSourceProvider = interfaceC83974a2;
        this.networkDataSourceProvider = interfaceC83974a3;
        this.rateLimiterProvider = interfaceC83974a4;
    }

    public static AbandonedCheckoutRepoImpl_Factory create(InterfaceC83974a<CoroutineContext> interfaceC83974a, InterfaceC83974a<EGOfflineDataSource<String, AbandonedCheckoutQuery.Data>> interfaceC83974a2, InterfaceC83974a<AbandonedCheckoutDataSource> interfaceC83974a3, InterfaceC83974a<RateLimiter<String>> interfaceC83974a4) {
        return new AbandonedCheckoutRepoImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static AbandonedCheckoutRepoImpl newInstance(CoroutineContext coroutineContext, EGOfflineDataSource<String, AbandonedCheckoutQuery.Data> eGOfflineDataSource, AbandonedCheckoutDataSource abandonedCheckoutDataSource, RateLimiter<String> rateLimiter) {
        return new AbandonedCheckoutRepoImpl(coroutineContext, eGOfflineDataSource, abandonedCheckoutDataSource, rateLimiter);
    }

    @Override // xt3.InterfaceC83974a
    public AbandonedCheckoutRepoImpl get() {
        return newInstance(this.coroutineContextProvider.get(), this.offlineDataSourceProvider.get(), this.networkDataSourceProvider.get(), this.rateLimiterProvider.get());
    }
}
