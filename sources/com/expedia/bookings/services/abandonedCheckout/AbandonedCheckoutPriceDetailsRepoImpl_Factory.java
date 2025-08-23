package com.expedia.bookings.services.abandonedCheckout;

import com.expedia.bookings.cache.RateLimiter;
import com.expedia.bookings.services.repo.EGOfflineDataSource;
import kotlin.coroutines.CoroutineContext;
import ss.AbandonedCheckoutPriceDetailsQuery;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class AbandonedCheckoutPriceDetailsRepoImpl_Factory implements InterfaceC86007c<AbandonedCheckoutPriceDetailsRepoImpl> {
    private final InterfaceC83974a<CoroutineContext> coroutineContextProvider;
    private final InterfaceC83974a<AbandonedCheckoutPriceDetailsDataSource> networkDataSourceProvider;
    private final InterfaceC83974a<EGOfflineDataSource<String, AbandonedCheckoutPriceDetailsQuery.Data>> offlineDataSourceProvider;
    private final InterfaceC83974a<RateLimiter<String>> rateLimiterProvider;

    public AbandonedCheckoutPriceDetailsRepoImpl_Factory(InterfaceC83974a<CoroutineContext> interfaceC83974a, InterfaceC83974a<EGOfflineDataSource<String, AbandonedCheckoutPriceDetailsQuery.Data>> interfaceC83974a2, InterfaceC83974a<AbandonedCheckoutPriceDetailsDataSource> interfaceC83974a3, InterfaceC83974a<RateLimiter<String>> interfaceC83974a4) {
        this.coroutineContextProvider = interfaceC83974a;
        this.offlineDataSourceProvider = interfaceC83974a2;
        this.networkDataSourceProvider = interfaceC83974a3;
        this.rateLimiterProvider = interfaceC83974a4;
    }

    public static AbandonedCheckoutPriceDetailsRepoImpl_Factory create(InterfaceC83974a<CoroutineContext> interfaceC83974a, InterfaceC83974a<EGOfflineDataSource<String, AbandonedCheckoutPriceDetailsQuery.Data>> interfaceC83974a2, InterfaceC83974a<AbandonedCheckoutPriceDetailsDataSource> interfaceC83974a3, InterfaceC83974a<RateLimiter<String>> interfaceC83974a4) {
        return new AbandonedCheckoutPriceDetailsRepoImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static AbandonedCheckoutPriceDetailsRepoImpl newInstance(CoroutineContext coroutineContext, EGOfflineDataSource<String, AbandonedCheckoutPriceDetailsQuery.Data> eGOfflineDataSource, AbandonedCheckoutPriceDetailsDataSource abandonedCheckoutPriceDetailsDataSource, RateLimiter<String> rateLimiter) {
        return new AbandonedCheckoutPriceDetailsRepoImpl(coroutineContext, eGOfflineDataSource, abandonedCheckoutPriceDetailsDataSource, rateLimiter);
    }

    @Override // xt3.InterfaceC83974a
    public AbandonedCheckoutPriceDetailsRepoImpl get() {
        return newInstance(this.coroutineContextProvider.get(), this.offlineDataSourceProvider.get(), this.networkDataSourceProvider.get(), this.rateLimiterProvider.get());
    }
}
