package com.expedia.offline.purge;

import android.content.SharedPreferences;
import com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSource;
import com.expedia.bookings.tnl.TnLEvaluator;
import okhttp3.Cache;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class TripsCachePurgeHandlerImpl_Factory implements InterfaceC86007c<TripsCachePurgeHandlerImpl> {
    private final InterfaceC83974a<AbstractC84087k0> coroutineDispatcherProvider;
    private final InterfaceC83974a<TripsViewOfflineDataSource> offlineDataSourceProvider;
    private final InterfaceC83974a<Cache> okHttpCacheProvider;
    private final InterfaceC83974a<SharedPreferences> sharedPreferencesProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public TripsCachePurgeHandlerImpl_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<SharedPreferences> interfaceC83974a2, InterfaceC83974a<AbstractC84087k0> interfaceC83974a3, InterfaceC83974a<TripsViewOfflineDataSource> interfaceC83974a4, InterfaceC83974a<Cache> interfaceC83974a5) {
        this.tnLEvaluatorProvider = interfaceC83974a;
        this.sharedPreferencesProvider = interfaceC83974a2;
        this.coroutineDispatcherProvider = interfaceC83974a3;
        this.offlineDataSourceProvider = interfaceC83974a4;
        this.okHttpCacheProvider = interfaceC83974a5;
    }

    public static TripsCachePurgeHandlerImpl_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<SharedPreferences> interfaceC83974a2, InterfaceC83974a<AbstractC84087k0> interfaceC83974a3, InterfaceC83974a<TripsViewOfflineDataSource> interfaceC83974a4, InterfaceC83974a<Cache> interfaceC83974a5) {
        return new TripsCachePurgeHandlerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static TripsCachePurgeHandlerImpl newInstance(TnLEvaluator tnLEvaluator, SharedPreferences sharedPreferences, AbstractC84087k0 abstractC84087k0, TripsViewOfflineDataSource tripsViewOfflineDataSource, Cache cache) {
        return new TripsCachePurgeHandlerImpl(tnLEvaluator, sharedPreferences, abstractC84087k0, tripsViewOfflineDataSource, cache);
    }

    @Override // xt3.InterfaceC83974a
    public TripsCachePurgeHandlerImpl get() {
        return newInstance(this.tnLEvaluatorProvider.get(), this.sharedPreferencesProvider.get(), this.coroutineDispatcherProvider.get(), this.offlineDataSourceProvider.get(), this.okHttpCacheProvider.get());
    }
}
