package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.tripstore.utils.TripFolderOrphanHelper;
import com.expedia.bookings.itin.tripstore.utils.TripFolderOrphanHelperImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripRepositoryModule_ProvideTripFolderOrphanHelperFactory implements InterfaceC86007c<TripFolderOrphanHelper> {
    private final InterfaceC83974a<TripFolderOrphanHelperImpl> helperProvider;
    private final TripRepositoryModule module;

    public TripRepositoryModule_ProvideTripFolderOrphanHelperFactory(TripRepositoryModule tripRepositoryModule, InterfaceC83974a<TripFolderOrphanHelperImpl> interfaceC83974a) {
        this.module = tripRepositoryModule;
        this.helperProvider = interfaceC83974a;
    }

    public static TripRepositoryModule_ProvideTripFolderOrphanHelperFactory create(TripRepositoryModule tripRepositoryModule, InterfaceC83974a<TripFolderOrphanHelperImpl> interfaceC83974a) {
        return new TripRepositoryModule_ProvideTripFolderOrphanHelperFactory(tripRepositoryModule, interfaceC83974a);
    }

    public static TripFolderOrphanHelper provideTripFolderOrphanHelper(TripRepositoryModule tripRepositoryModule, TripFolderOrphanHelperImpl tripFolderOrphanHelperImpl) {
        return (TripFolderOrphanHelper) C86010f.m270122e(tripRepositoryModule.provideTripFolderOrphanHelper(tripFolderOrphanHelperImpl));
    }

    @Override // xt3.InterfaceC83974a
    public TripFolderOrphanHelper get() {
        return provideTripFolderOrphanHelper(this.module, this.helperProvider.get());
    }
}
