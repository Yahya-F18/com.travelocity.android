package com.expedia.bookings.itin.tripstore.utils;

import com.expedia.bookings.itin.helpers.FindTripFolderHelper;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NotificationTripObserverUtil_Factory implements InterfaceC86007c<NotificationTripObserverUtil> {
    private final InterfaceC83974a<FindTripFolderHelper> findTripFolderHelperProvider;
    private final InterfaceC83974a<ITripSyncManager> tripSyncManagerProvider;

    public NotificationTripObserverUtil_Factory(InterfaceC83974a<ITripSyncManager> interfaceC83974a, InterfaceC83974a<FindTripFolderHelper> interfaceC83974a2) {
        this.tripSyncManagerProvider = interfaceC83974a;
        this.findTripFolderHelperProvider = interfaceC83974a2;
    }

    public static NotificationTripObserverUtil_Factory create(InterfaceC83974a<ITripSyncManager> interfaceC83974a, InterfaceC83974a<FindTripFolderHelper> interfaceC83974a2) {
        return new NotificationTripObserverUtil_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static NotificationTripObserverUtil newInstance(ITripSyncManager iTripSyncManager, FindTripFolderHelper findTripFolderHelper) {
        return new NotificationTripObserverUtil(iTripSyncManager, findTripFolderHelper);
    }

    @Override // xt3.InterfaceC83974a
    public NotificationTripObserverUtil get() {
        return newInstance(this.tripSyncManagerProvider.get(), this.findTripFolderHelperProvider.get());
    }
}
