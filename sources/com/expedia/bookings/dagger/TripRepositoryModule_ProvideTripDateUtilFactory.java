package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.tripstore.utils.TripFoldersLastUpdatedTimeUtil;
import com.expedia.bookings.itin.tripstore.utils.TripFoldersLastUpdatedTimeUtilImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripRepositoryModule_ProvideTripDateUtilFactory implements InterfaceC86007c<TripFoldersLastUpdatedTimeUtil> {
    private final TripRepositoryModule module;
    private final InterfaceC83974a<TripFoldersLastUpdatedTimeUtilImpl> utilProvider;

    public TripRepositoryModule_ProvideTripDateUtilFactory(TripRepositoryModule tripRepositoryModule, InterfaceC83974a<TripFoldersLastUpdatedTimeUtilImpl> interfaceC83974a) {
        this.module = tripRepositoryModule;
        this.utilProvider = interfaceC83974a;
    }

    public static TripRepositoryModule_ProvideTripDateUtilFactory create(TripRepositoryModule tripRepositoryModule, InterfaceC83974a<TripFoldersLastUpdatedTimeUtilImpl> interfaceC83974a) {
        return new TripRepositoryModule_ProvideTripDateUtilFactory(tripRepositoryModule, interfaceC83974a);
    }

    public static TripFoldersLastUpdatedTimeUtil provideTripDateUtil(TripRepositoryModule tripRepositoryModule, TripFoldersLastUpdatedTimeUtilImpl tripFoldersLastUpdatedTimeUtilImpl) {
        return (TripFoldersLastUpdatedTimeUtil) C86010f.m270122e(tripRepositoryModule.provideTripDateUtil(tripFoldersLastUpdatedTimeUtilImpl));
    }

    @Override // xt3.InterfaceC83974a
    public TripFoldersLastUpdatedTimeUtil get() {
        return provideTripDateUtil(this.module, this.utilProvider.get());
    }
}
