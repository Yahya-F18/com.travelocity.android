package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.itin.ItinSource;
import com.expedia.bookings.itin.helpers.FindTripFolderHelper;
import com.expedia.bookings.itin.tripstore.ItinSyncUtil;
import com.expedia.bookings.itin.tripstore.utils.ITripSyncManager;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvideItinSyncUtilFactory implements InterfaceC86007c<ItinSyncUtil> {
    private final InterfaceC83974a<FindTripFolderHelper> findTripFolderHelperProvider;
    private final InterfaceC83974a<ItinSource> jsonToItinUtilProvider;
    private final InterfaceC83974a<ITripSyncManager> tripSyncManagerProvider;

    public RepoModule_ProvideItinSyncUtilFactory(InterfaceC83974a<ItinSource> interfaceC83974a, InterfaceC83974a<ITripSyncManager> interfaceC83974a2, InterfaceC83974a<FindTripFolderHelper> interfaceC83974a3) {
        this.jsonToItinUtilProvider = interfaceC83974a;
        this.tripSyncManagerProvider = interfaceC83974a2;
        this.findTripFolderHelperProvider = interfaceC83974a3;
    }

    public static RepoModule_ProvideItinSyncUtilFactory create(InterfaceC83974a<ItinSource> interfaceC83974a, InterfaceC83974a<ITripSyncManager> interfaceC83974a2, InterfaceC83974a<FindTripFolderHelper> interfaceC83974a3) {
        return new RepoModule_ProvideItinSyncUtilFactory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static ItinSyncUtil provideItinSyncUtil(ItinSource itinSource, ITripSyncManager iTripSyncManager, FindTripFolderHelper findTripFolderHelper) {
        return (ItinSyncUtil) C86010f.m270122e(RepoModule.INSTANCE.provideItinSyncUtil(itinSource, iTripSyncManager, findTripFolderHelper));
    }

    @Override // xt3.InterfaceC83974a
    public ItinSyncUtil get() {
        return provideItinSyncUtil(this.jsonToItinUtilProvider.get(), this.tripSyncManagerProvider.get(), this.findTripFolderHelperProvider.get());
    }
}
