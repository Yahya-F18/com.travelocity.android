package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.itin.FetchTripSource;
import com.expedia.bookings.itin.tripstore.utils.TripSyncManager;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvideFetchTripSourceFactory implements InterfaceC86007c<FetchTripSource> {
    private final InterfaceC83974a<TripSyncManager> implProvider;

    public RepoModule_ProvideFetchTripSourceFactory(InterfaceC83974a<TripSyncManager> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static RepoModule_ProvideFetchTripSourceFactory create(InterfaceC83974a<TripSyncManager> interfaceC83974a) {
        return new RepoModule_ProvideFetchTripSourceFactory(interfaceC83974a);
    }

    public static FetchTripSource provideFetchTripSource(TripSyncManager tripSyncManager) {
        return (FetchTripSource) C86010f.m270122e(RepoModule.INSTANCE.provideFetchTripSource(tripSyncManager));
    }

    @Override // xt3.InterfaceC83974a
    public FetchTripSource get() {
        return provideFetchTripSource(this.implProvider.get());
    }
}
