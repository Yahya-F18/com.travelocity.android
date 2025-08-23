package com.expedia.bookings.itin.common;

import com.expedia.bookings.itin.tripstore.utils.FolderProvider;
import com.expedia.bookings.itin.tripstore.utils.TripFolderFilterUtil;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinLaunchScreenUtil_Factory implements InterfaceC86007c<ItinLaunchScreenUtil> {
    private final InterfaceC83974a<FolderProvider> folderProvider;
    private final InterfaceC83974a<TripFolderFilterUtil> tripFolderFilterUtilProvider;

    public ItinLaunchScreenUtil_Factory(InterfaceC83974a<TripFolderFilterUtil> interfaceC83974a, InterfaceC83974a<FolderProvider> interfaceC83974a2) {
        this.tripFolderFilterUtilProvider = interfaceC83974a;
        this.folderProvider = interfaceC83974a2;
    }

    public static ItinLaunchScreenUtil_Factory create(InterfaceC83974a<TripFolderFilterUtil> interfaceC83974a, InterfaceC83974a<FolderProvider> interfaceC83974a2) {
        return new ItinLaunchScreenUtil_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static ItinLaunchScreenUtil newInstance(TripFolderFilterUtil tripFolderFilterUtil, FolderProvider folderProvider) {
        return new ItinLaunchScreenUtil(tripFolderFilterUtil, folderProvider);
    }

    @Override // xt3.InterfaceC83974a
    public ItinLaunchScreenUtil get() {
        return newInstance(this.tripFolderFilterUtilProvider.get(), this.folderProvider.get());
    }
}
