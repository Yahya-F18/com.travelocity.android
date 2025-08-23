package com.expedia.bookings.itin.tripstore.utils;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripFolderStateHelperImpl_Factory implements InterfaceC86007c<TripFolderStateHelperImpl> {
    private final InterfaceC83974a<TripFolderFilterUtil> folderFilterProvider;

    public TripFolderStateHelperImpl_Factory(InterfaceC83974a<TripFolderFilterUtil> interfaceC83974a) {
        this.folderFilterProvider = interfaceC83974a;
    }

    public static TripFolderStateHelperImpl_Factory create(InterfaceC83974a<TripFolderFilterUtil> interfaceC83974a) {
        return new TripFolderStateHelperImpl_Factory(interfaceC83974a);
    }

    public static TripFolderStateHelperImpl newInstance(TripFolderFilterUtil tripFolderFilterUtil) {
        return new TripFolderStateHelperImpl(tripFolderFilterUtil);
    }

    @Override // xt3.InterfaceC83974a
    public TripFolderStateHelperImpl get() {
        return newInstance(this.folderFilterProvider.get());
    }
}
