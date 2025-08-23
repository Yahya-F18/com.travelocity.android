package com.expedia.bookings.services.template;

import com.expedia.bookings.cache.RateLimiter;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import kotlin.Pair;
import kotlin.coroutines.CoroutineContext;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class TemplateRepoImpl_Factory implements InterfaceC86007c<TemplateRepoImpl> {
    private final InterfaceC83974a<CoroutineContext> coroutineContextProvider;
    private final InterfaceC83974a<TemplateOfflineDataSource> offlineDataSourceProvider;
    private final InterfaceC83974a<RateLimiter<Pair<String, String>>> rateLimiterProvider;
    private final InterfaceC83974a<TemplateRemoteDataSource> remoteDataSourceProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;

    public TemplateRepoImpl_Factory(InterfaceC83974a<CoroutineContext> interfaceC83974a, InterfaceC83974a<TemplateOfflineDataSource> interfaceC83974a2, InterfaceC83974a<TemplateRemoteDataSource> interfaceC83974a3, InterfaceC83974a<RateLimiter<Pair<String, String>>> interfaceC83974a4, InterfaceC83974a<SystemEventLogger> interfaceC83974a5) {
        this.coroutineContextProvider = interfaceC83974a;
        this.offlineDataSourceProvider = interfaceC83974a2;
        this.remoteDataSourceProvider = interfaceC83974a3;
        this.rateLimiterProvider = interfaceC83974a4;
        this.systemEventLoggerProvider = interfaceC83974a5;
    }

    public static TemplateRepoImpl_Factory create(InterfaceC83974a<CoroutineContext> interfaceC83974a, InterfaceC83974a<TemplateOfflineDataSource> interfaceC83974a2, InterfaceC83974a<TemplateRemoteDataSource> interfaceC83974a3, InterfaceC83974a<RateLimiter<Pair<String, String>>> interfaceC83974a4, InterfaceC83974a<SystemEventLogger> interfaceC83974a5) {
        return new TemplateRepoImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static TemplateRepoImpl newInstance(CoroutineContext coroutineContext, TemplateOfflineDataSource templateOfflineDataSource, TemplateRemoteDataSource templateRemoteDataSource, RateLimiter<Pair<String, String>> rateLimiter, SystemEventLogger systemEventLogger) {
        return new TemplateRepoImpl(coroutineContext, templateOfflineDataSource, templateRemoteDataSource, rateLimiter, systemEventLogger);
    }

    @Override // xt3.InterfaceC83974a
    public TemplateRepoImpl get() {
        return newInstance(this.coroutineContextProvider.get(), this.offlineDataSourceProvider.get(), this.remoteDataSourceProvider.get(), this.rateLimiterProvider.get(), this.systemEventLoggerProvider.get());
    }
}
