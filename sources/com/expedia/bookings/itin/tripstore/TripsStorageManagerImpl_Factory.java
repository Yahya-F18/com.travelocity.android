package com.expedia.bookings.itin.tripstore;

import com.expedia.bookings.itin.tripstore.utils.FolderProvider;
import com.expedia.bookings.itin.tripstore.utils.ITripsJsonFileUtils;
import com.expedia.bookings.itin.tripstore.utils.TripFolderOfflineDataSource;
import com.expedia.bookings.itin.tripstore.utils.TripFolderOrphanHelper;
import com.expedia.bookings.itin.tripstore.utils.TripsRepository;
import com.expedia.bookings.utils.DateTimeSource;
import com.google.gson.C19427e;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripsStorageManagerImpl_Factory implements InterfaceC86007c<TripsStorageManagerImpl> {
    private final InterfaceC83974a<DateTimeSource> dateTimeSourceProvider;
    private final InterfaceC83974a<C19427e> gsonProvider;
    private final InterfaceC83974a<FolderProvider> jsonToFolderUtilProvider;
    private final InterfaceC83974a<TripFolderOrphanHelper> orphanHelperProvider;
    private final InterfaceC83974a<ITripsJsonFileUtils> tripDetailsJsonFileUtilsProvider;
    private final InterfaceC83974a<ITripsJsonFileUtils> tripFolderJsonFileUtilsProvider;
    private final InterfaceC83974a<TripFolderOfflineDataSource> tripFolderOfflineDataSourceProvider;
    private final InterfaceC83974a<TripsRepository> tripsRepoProvider;

    public TripsStorageManagerImpl_Factory(InterfaceC83974a<ITripsJsonFileUtils> interfaceC83974a, InterfaceC83974a<ITripsJsonFileUtils> interfaceC83974a2, InterfaceC83974a<TripsRepository> interfaceC83974a3, InterfaceC83974a<C19427e> interfaceC83974a4, InterfaceC83974a<FolderProvider> interfaceC83974a5, InterfaceC83974a<TripFolderOrphanHelper> interfaceC83974a6, InterfaceC83974a<DateTimeSource> interfaceC83974a7, InterfaceC83974a<TripFolderOfflineDataSource> interfaceC83974a8) {
        this.tripFolderJsonFileUtilsProvider = interfaceC83974a;
        this.tripDetailsJsonFileUtilsProvider = interfaceC83974a2;
        this.tripsRepoProvider = interfaceC83974a3;
        this.gsonProvider = interfaceC83974a4;
        this.jsonToFolderUtilProvider = interfaceC83974a5;
        this.orphanHelperProvider = interfaceC83974a6;
        this.dateTimeSourceProvider = interfaceC83974a7;
        this.tripFolderOfflineDataSourceProvider = interfaceC83974a8;
    }

    public static TripsStorageManagerImpl_Factory create(InterfaceC83974a<ITripsJsonFileUtils> interfaceC83974a, InterfaceC83974a<ITripsJsonFileUtils> interfaceC83974a2, InterfaceC83974a<TripsRepository> interfaceC83974a3, InterfaceC83974a<C19427e> interfaceC83974a4, InterfaceC83974a<FolderProvider> interfaceC83974a5, InterfaceC83974a<TripFolderOrphanHelper> interfaceC83974a6, InterfaceC83974a<DateTimeSource> interfaceC83974a7, InterfaceC83974a<TripFolderOfflineDataSource> interfaceC83974a8) {
        return new TripsStorageManagerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8);
    }

    public static TripsStorageManagerImpl newInstance(ITripsJsonFileUtils iTripsJsonFileUtils, ITripsJsonFileUtils iTripsJsonFileUtils2, TripsRepository tripsRepository, C19427e c19427e, FolderProvider folderProvider, TripFolderOrphanHelper tripFolderOrphanHelper, DateTimeSource dateTimeSource, TripFolderOfflineDataSource tripFolderOfflineDataSource) {
        return new TripsStorageManagerImpl(iTripsJsonFileUtils, iTripsJsonFileUtils2, tripsRepository, c19427e, folderProvider, tripFolderOrphanHelper, dateTimeSource, tripFolderOfflineDataSource);
    }

    @Override // xt3.InterfaceC83974a
    public TripsStorageManagerImpl get() {
        return newInstance(this.tripFolderJsonFileUtilsProvider.get(), this.tripDetailsJsonFileUtilsProvider.get(), this.tripsRepoProvider.get(), this.gsonProvider.get(), this.jsonToFolderUtilProvider.get(), this.orphanHelperProvider.get(), this.dateTimeSourceProvider.get(), this.tripFolderOfflineDataSourceProvider.get());
    }
}
