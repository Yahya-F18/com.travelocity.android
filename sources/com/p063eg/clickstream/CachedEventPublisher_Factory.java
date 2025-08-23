package com.p063eg.clickstream;

import com.google.gson.C19427e;
import com.p063eg.clickstream.android.ClickstreamApi;
import com.p063eg.clickstream.android.ConnectivityObserver;
import com.p063eg.clickstream.debugger.EventValidator;
import com.p063eg.clickstream.storage.Persistence;
import com.p063eg.clickstream.time.DateTimeSource;
import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.InterfaceC86007c;

/* loaded from: classes12.dex */
public final class CachedEventPublisher_Factory implements InterfaceC86007c<CachedEventPublisher> {
    private final InterfaceC83974a<ClickstreamApi> apiProvider;
    private final InterfaceC83974a<CachedWorkRequester> cachedWorkRequesterProvider;
    private final InterfaceC83974a<Clickstream> clickstreamProvider;
    private final InterfaceC83974a<ConnectivityObserver> connectivityObserverProvider;
    private final InterfaceC83974a<InterfaceC84103o0> coroutineScopeProvider;
    private final InterfaceC83974a<DateTimeSource> dateTimeSourceProvider;
    private final InterfaceC83974a<EventValidator> eventValidatorProvider;
    private final InterfaceC83974a<C19427e> gsonProvider;
    private final InterfaceC83974a<Persistence<Long, String>> persistentCacheProvider;
    private final InterfaceC83974a<Integer> retriesProvider;
    private final InterfaceC83974a<Long> retryDelayProvider;

    public CachedEventPublisher_Factory(InterfaceC83974a<ClickstreamApi> interfaceC83974a, InterfaceC83974a<Persistence<Long, String>> interfaceC83974a2, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a3, InterfaceC83974a<Integer> interfaceC83974a4, InterfaceC83974a<Long> interfaceC83974a5, InterfaceC83974a<Clickstream> interfaceC83974a6, InterfaceC83974a<C19427e> interfaceC83974a7, InterfaceC83974a<EventValidator> interfaceC83974a8, InterfaceC83974a<DateTimeSource> interfaceC83974a9, InterfaceC83974a<CachedWorkRequester> interfaceC83974a10, InterfaceC83974a<ConnectivityObserver> interfaceC83974a11) {
        this.apiProvider = interfaceC83974a;
        this.persistentCacheProvider = interfaceC83974a2;
        this.coroutineScopeProvider = interfaceC83974a3;
        this.retriesProvider = interfaceC83974a4;
        this.retryDelayProvider = interfaceC83974a5;
        this.clickstreamProvider = interfaceC83974a6;
        this.gsonProvider = interfaceC83974a7;
        this.eventValidatorProvider = interfaceC83974a8;
        this.dateTimeSourceProvider = interfaceC83974a9;
        this.cachedWorkRequesterProvider = interfaceC83974a10;
        this.connectivityObserverProvider = interfaceC83974a11;
    }

    public static CachedEventPublisher_Factory create(InterfaceC83974a<ClickstreamApi> interfaceC83974a, InterfaceC83974a<Persistence<Long, String>> interfaceC83974a2, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a3, InterfaceC83974a<Integer> interfaceC83974a4, InterfaceC83974a<Long> interfaceC83974a5, InterfaceC83974a<Clickstream> interfaceC83974a6, InterfaceC83974a<C19427e> interfaceC83974a7, InterfaceC83974a<EventValidator> interfaceC83974a8, InterfaceC83974a<DateTimeSource> interfaceC83974a9, InterfaceC83974a<CachedWorkRequester> interfaceC83974a10, InterfaceC83974a<ConnectivityObserver> interfaceC83974a11) {
        return new CachedEventPublisher_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11);
    }

    public static CachedEventPublisher newInstance(ClickstreamApi clickstreamApi, Persistence<Long, String> persistence, InterfaceC84103o0 interfaceC84103o0, int i14, long j14, Clickstream clickstream, C19427e c19427e, EventValidator eventValidator, DateTimeSource dateTimeSource, CachedWorkRequester cachedWorkRequester, ConnectivityObserver connectivityObserver) {
        return new CachedEventPublisher(clickstreamApi, persistence, interfaceC84103o0, i14, j14, clickstream, c19427e, eventValidator, dateTimeSource, cachedWorkRequester, connectivityObserver);
    }

    @Override // xt3.InterfaceC83974a
    public CachedEventPublisher get() {
        return newInstance(this.apiProvider.get(), this.persistentCacheProvider.get(), this.coroutineScopeProvider.get(), this.retriesProvider.get().intValue(), this.retryDelayProvider.get().longValue(), this.clickstreamProvider.get(), this.gsonProvider.get(), this.eventValidatorProvider.get(), this.dateTimeSourceProvider.get(), this.cachedWorkRequesterProvider.get(), this.connectivityObserverProvider.get());
    }
}
