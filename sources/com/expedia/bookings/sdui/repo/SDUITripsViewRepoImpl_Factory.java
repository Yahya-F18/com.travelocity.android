package com.expedia.bookings.sdui.repo;

import com.expedia.bookings.data.sdui.trips.SDUITripsDrawerFactory;
import com.expedia.bookings.data.sdui.trips.SDUITripsToastFactory;
import com.expedia.bookings.data.sdui.trips.SDUITripsViewCancelSideEffectFactory;
import com.expedia.bookings.data.sdui.trips.SDUITripsViewFactory;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSource;
import com.expedia.bookings.services.NonFatalLogger;
import com.expedia.bookings.services.trips.TripsRemoteDataSource;
import md0.TripItemInput;
import o33.InterfaceC56960g;
import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class SDUITripsViewRepoImpl_Factory implements InterfaceC86007c<SDUITripsViewRepoImpl> {
    private final InterfaceC83974a<InterfaceC56960g<TripItemInput>> egItemCacheProvider;
    private final InterfaceC83974a<InterfaceC84103o0> ioScopeProvider;
    private final InterfaceC83974a<NonFatalLogger> nonFatalLoggerProvider;
    private final InterfaceC83974a<TripsViewOfflineDataSource> offlineDataSourceProvider;
    private final InterfaceC83974a<TripsRemoteDataSource> remoteDataSourceProvider;
    private final InterfaceC83974a<SDUITripsViewCancelSideEffectFactory> sduiTripsViewCancelSideEffectFactoryProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<SDUITripsDrawerFactory> tripsDrawerFactoryProvider;
    private final InterfaceC83974a<SDUITripsToastFactory> tripsToastFactoryProvider;
    private final InterfaceC83974a<SDUITripsViewFactory> tripsViewFactoryProvider;
    private final InterfaceC83974a<UserState> userStateProvider;

    public SDUITripsViewRepoImpl_Factory(InterfaceC83974a<TripsRemoteDataSource> interfaceC83974a, InterfaceC83974a<TripsViewOfflineDataSource> interfaceC83974a2, InterfaceC83974a<UserState> interfaceC83974a3, InterfaceC83974a<SDUITripsViewFactory> interfaceC83974a4, InterfaceC83974a<SDUITripsToastFactory> interfaceC83974a5, InterfaceC83974a<SDUITripsDrawerFactory> interfaceC83974a6, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a7, InterfaceC83974a<NonFatalLogger> interfaceC83974a8, InterfaceC83974a<SDUITripsViewCancelSideEffectFactory> interfaceC83974a9, InterfaceC83974a<InterfaceC56960g<TripItemInput>> interfaceC83974a10, InterfaceC83974a<SystemEventLogger> interfaceC83974a11) {
        this.remoteDataSourceProvider = interfaceC83974a;
        this.offlineDataSourceProvider = interfaceC83974a2;
        this.userStateProvider = interfaceC83974a3;
        this.tripsViewFactoryProvider = interfaceC83974a4;
        this.tripsToastFactoryProvider = interfaceC83974a5;
        this.tripsDrawerFactoryProvider = interfaceC83974a6;
        this.ioScopeProvider = interfaceC83974a7;
        this.nonFatalLoggerProvider = interfaceC83974a8;
        this.sduiTripsViewCancelSideEffectFactoryProvider = interfaceC83974a9;
        this.egItemCacheProvider = interfaceC83974a10;
        this.systemEventLoggerProvider = interfaceC83974a11;
    }

    public static SDUITripsViewRepoImpl_Factory create(InterfaceC83974a<TripsRemoteDataSource> interfaceC83974a, InterfaceC83974a<TripsViewOfflineDataSource> interfaceC83974a2, InterfaceC83974a<UserState> interfaceC83974a3, InterfaceC83974a<SDUITripsViewFactory> interfaceC83974a4, InterfaceC83974a<SDUITripsToastFactory> interfaceC83974a5, InterfaceC83974a<SDUITripsDrawerFactory> interfaceC83974a6, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a7, InterfaceC83974a<NonFatalLogger> interfaceC83974a8, InterfaceC83974a<SDUITripsViewCancelSideEffectFactory> interfaceC83974a9, InterfaceC83974a<InterfaceC56960g<TripItemInput>> interfaceC83974a10, InterfaceC83974a<SystemEventLogger> interfaceC83974a11) {
        return new SDUITripsViewRepoImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11);
    }

    public static SDUITripsViewRepoImpl newInstance(TripsRemoteDataSource tripsRemoteDataSource, TripsViewOfflineDataSource tripsViewOfflineDataSource, UserState userState, SDUITripsViewFactory sDUITripsViewFactory, SDUITripsToastFactory sDUITripsToastFactory, SDUITripsDrawerFactory sDUITripsDrawerFactory, InterfaceC84103o0 interfaceC84103o0, NonFatalLogger nonFatalLogger, SDUITripsViewCancelSideEffectFactory sDUITripsViewCancelSideEffectFactory, InterfaceC56960g<TripItemInput> interfaceC56960g, SystemEventLogger systemEventLogger) {
        return new SDUITripsViewRepoImpl(tripsRemoteDataSource, tripsViewOfflineDataSource, userState, sDUITripsViewFactory, sDUITripsToastFactory, sDUITripsDrawerFactory, interfaceC84103o0, nonFatalLogger, sDUITripsViewCancelSideEffectFactory, interfaceC56960g, systemEventLogger);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsViewRepoImpl get() {
        return newInstance(this.remoteDataSourceProvider.get(), this.offlineDataSourceProvider.get(), this.userStateProvider.get(), this.tripsViewFactoryProvider.get(), this.tripsToastFactoryProvider.get(), this.tripsDrawerFactoryProvider.get(), this.ioScopeProvider.get(), this.nonFatalLoggerProvider.get(), this.sduiTripsViewCancelSideEffectFactoryProvider.get(), this.egItemCacheProvider.get(), this.systemEventLoggerProvider.get());
    }
}
