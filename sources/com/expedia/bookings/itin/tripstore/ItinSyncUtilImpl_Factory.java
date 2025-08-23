package com.expedia.bookings.itin.tripstore;

import com.expedia.bookings.androidcommon.itin.ItinSource;
import com.expedia.bookings.itin.helpers.FindTripFolderHelper;
import com.expedia.bookings.itin.tripstore.utils.ITripSyncManager;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinSyncUtilImpl_Factory implements InterfaceC86007c<ItinSyncUtilImpl> {
    private final InterfaceC83974a<FindTripFolderHelper> findTripFolderHelperProvider;
    private final InterfaceC83974a<ItinSource> jsonUtilProvider;
    private final InterfaceC83974a<ITripSyncManager> tripSyncManagerProvider;

    public ItinSyncUtilImpl_Factory(InterfaceC83974a<ItinSource> interfaceC83974a, InterfaceC83974a<ITripSyncManager> interfaceC83974a2, InterfaceC83974a<FindTripFolderHelper> interfaceC83974a3) {
        this.jsonUtilProvider = interfaceC83974a;
        this.tripSyncManagerProvider = interfaceC83974a2;
        this.findTripFolderHelperProvider = interfaceC83974a3;
    }

    public static ItinSyncUtilImpl_Factory create(InterfaceC83974a<ItinSource> interfaceC83974a, InterfaceC83974a<ITripSyncManager> interfaceC83974a2, InterfaceC83974a<FindTripFolderHelper> interfaceC83974a3) {
        return new ItinSyncUtilImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static ItinSyncUtilImpl newInstance(ItinSource itinSource, ITripSyncManager iTripSyncManager, FindTripFolderHelper findTripFolderHelper) {
        return new ItinSyncUtilImpl(itinSource, iTripSyncManager, findTripFolderHelper);
    }

    @Override // xt3.InterfaceC83974a
    public ItinSyncUtilImpl get() {
        return newInstance(this.jsonUtilProvider.get(), this.tripSyncManagerProvider.get(), this.findTripFolderHelperProvider.get());
    }
}
