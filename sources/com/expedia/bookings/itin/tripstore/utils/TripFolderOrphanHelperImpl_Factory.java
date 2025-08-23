package com.expedia.bookings.itin.tripstore.utils;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripFolderOrphanHelperImpl_Factory implements InterfaceC86007c<TripFolderOrphanHelperImpl> {
    private final InterfaceC83974a<FolderProvider> jsonToFolderUtilProvider;
    private final InterfaceC83974a<ITripsJsonFileUtils> tripDetailsJsonFileUtilsProvider;
    private final InterfaceC83974a<ITripsJsonFileUtils> tripFolderJsonFileUtilsProvider;

    public TripFolderOrphanHelperImpl_Factory(InterfaceC83974a<FolderProvider> interfaceC83974a, InterfaceC83974a<ITripsJsonFileUtils> interfaceC83974a2, InterfaceC83974a<ITripsJsonFileUtils> interfaceC83974a3) {
        this.jsonToFolderUtilProvider = interfaceC83974a;
        this.tripFolderJsonFileUtilsProvider = interfaceC83974a2;
        this.tripDetailsJsonFileUtilsProvider = interfaceC83974a3;
    }

    public static TripFolderOrphanHelperImpl_Factory create(InterfaceC83974a<FolderProvider> interfaceC83974a, InterfaceC83974a<ITripsJsonFileUtils> interfaceC83974a2, InterfaceC83974a<ITripsJsonFileUtils> interfaceC83974a3) {
        return new TripFolderOrphanHelperImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static TripFolderOrphanHelperImpl newInstance(FolderProvider folderProvider, ITripsJsonFileUtils iTripsJsonFileUtils, ITripsJsonFileUtils iTripsJsonFileUtils2) {
        return new TripFolderOrphanHelperImpl(folderProvider, iTripsJsonFileUtils, iTripsJsonFileUtils2);
    }

    @Override // xt3.InterfaceC83974a
    public TripFolderOrphanHelperImpl get() {
        return newInstance(this.jsonToFolderUtilProvider.get(), this.tripFolderJsonFileUtilsProvider.get(), this.tripDetailsJsonFileUtilsProvider.get());
    }
}
