package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.tripstore.utils.ITripSyncManager;
import com.expedia.bookings.itin.tripstore.utils.TripSyncManager;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvideTripSyncManagerFactory implements InterfaceC86007c<ITripSyncManager> {
    private final InterfaceC83974a<TripSyncManager> implProvider;

    public RepoModule_ProvideTripSyncManagerFactory(InterfaceC83974a<TripSyncManager> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static RepoModule_ProvideTripSyncManagerFactory create(InterfaceC83974a<TripSyncManager> interfaceC83974a) {
        return new RepoModule_ProvideTripSyncManagerFactory(interfaceC83974a);
    }

    public static ITripSyncManager provideTripSyncManager(TripSyncManager tripSyncManager) {
        return (ITripSyncManager) C86010f.m270122e(RepoModule.INSTANCE.provideTripSyncManager(tripSyncManager));
    }

    @Override // xt3.InterfaceC83974a
    public ITripSyncManager get() {
        return provideTripSyncManager(this.implProvider.get());
    }
}
