package com.expedia.bookings.itin.utils;

import com.expedia.bookings.itin.tripstore.utils.ITripSyncManager;
import com.expedia.bookings.platformfeatures.user.AuthRefreshStatus;
import vt3.AbstractC78335e;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripsSyncOnLaunchListener_Factory implements InterfaceC86007c<TripsSyncOnLaunchListener> {
    private final InterfaceC83974a<AbstractC78335e<Integer>> abacusConfigDownloadedSubjectProvider;
    private final InterfaceC83974a<AbstractC78335e<AuthRefreshStatus>> authRefreshStatusSubjectProvider;
    private final InterfaceC83974a<ITripSyncManager> tripsSyncManagerProvider;

    public TripsSyncOnLaunchListener_Factory(InterfaceC83974a<ITripSyncManager> interfaceC83974a, InterfaceC83974a<AbstractC78335e<AuthRefreshStatus>> interfaceC83974a2, InterfaceC83974a<AbstractC78335e<Integer>> interfaceC83974a3) {
        this.tripsSyncManagerProvider = interfaceC83974a;
        this.authRefreshStatusSubjectProvider = interfaceC83974a2;
        this.abacusConfigDownloadedSubjectProvider = interfaceC83974a3;
    }

    public static TripsSyncOnLaunchListener_Factory create(InterfaceC83974a<ITripSyncManager> interfaceC83974a, InterfaceC83974a<AbstractC78335e<AuthRefreshStatus>> interfaceC83974a2, InterfaceC83974a<AbstractC78335e<Integer>> interfaceC83974a3) {
        return new TripsSyncOnLaunchListener_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static TripsSyncOnLaunchListener newInstance(ITripSyncManager iTripSyncManager, AbstractC78335e<AuthRefreshStatus> abstractC78335e, AbstractC78335e<Integer> abstractC78335e2) {
        return new TripsSyncOnLaunchListener(iTripSyncManager, abstractC78335e, abstractC78335e2);
    }

    @Override // xt3.InterfaceC83974a
    public TripsSyncOnLaunchListener get() {
        return newInstance(this.tripsSyncManagerProvider.get(), this.authRefreshStatusSubjectProvider.get(), this.abacusConfigDownloadedSubjectProvider.get());
    }
}
