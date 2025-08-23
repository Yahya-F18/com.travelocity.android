package com.expedia.bookings.services.trips;

import com.expedia.bookings.cache.RateLimiter;
import com.expedia.bookings.services.repo.EGOfflineDataSource;
import kotlin.coroutines.CoroutineContext;
import p703wg.DeleteRecentSearchMutation;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class DeleteRecentSearchRepoImpl_Factory implements InterfaceC86007c<DeleteRecentSearchRepoImpl> {
    private final InterfaceC83974a<CoroutineContext> coroutineContextProvider;
    private final InterfaceC83974a<DeleteRecentSearchDataSource> networkDataSourceProvider;
    private final InterfaceC83974a<EGOfflineDataSource<String, DeleteRecentSearchMutation.Data>> offlineDataSourceProvider;
    private final InterfaceC83974a<RateLimiter<String>> rateLimiterProvider;

    public DeleteRecentSearchRepoImpl_Factory(InterfaceC83974a<CoroutineContext> interfaceC83974a, InterfaceC83974a<EGOfflineDataSource<String, DeleteRecentSearchMutation.Data>> interfaceC83974a2, InterfaceC83974a<DeleteRecentSearchDataSource> interfaceC83974a3, InterfaceC83974a<RateLimiter<String>> interfaceC83974a4) {
        this.coroutineContextProvider = interfaceC83974a;
        this.offlineDataSourceProvider = interfaceC83974a2;
        this.networkDataSourceProvider = interfaceC83974a3;
        this.rateLimiterProvider = interfaceC83974a4;
    }

    public static DeleteRecentSearchRepoImpl_Factory create(InterfaceC83974a<CoroutineContext> interfaceC83974a, InterfaceC83974a<EGOfflineDataSource<String, DeleteRecentSearchMutation.Data>> interfaceC83974a2, InterfaceC83974a<DeleteRecentSearchDataSource> interfaceC83974a3, InterfaceC83974a<RateLimiter<String>> interfaceC83974a4) {
        return new DeleteRecentSearchRepoImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static DeleteRecentSearchRepoImpl newInstance(CoroutineContext coroutineContext, EGOfflineDataSource<String, DeleteRecentSearchMutation.Data> eGOfflineDataSource, DeleteRecentSearchDataSource deleteRecentSearchDataSource, RateLimiter<String> rateLimiter) {
        return new DeleteRecentSearchRepoImpl(coroutineContext, eGOfflineDataSource, deleteRecentSearchDataSource, rateLimiter);
    }

    @Override // xt3.InterfaceC83974a
    public DeleteRecentSearchRepoImpl get() {
        return newInstance(this.coroutineContextProvider.get(), this.offlineDataSourceProvider.get(), this.networkDataSourceProvider.get(), this.rateLimiterProvider.get());
    }
}
