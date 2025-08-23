package com.expedia.bookings.itin.tripstore.utils;

import com.expedia.bookings.androidcommon.utils.network.NetworkUtil;
import com.expedia.bookings.itin.tripstore.TripsStorageManager;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.services.TripFolderService;
import com.expedia.bookings.utils.DateTimeSource;
import com.google.gson.C19427e;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripSyncManager_Factory implements InterfaceC86007c<TripSyncManager> {
    private final InterfaceC83974a<TripFixedThreadPoolSchedulerFactory> computeAndStorageThreadPoolFactoryProvider;
    private final InterfaceC83974a<DateTimeSource> dateTimeProvider;
    private final InterfaceC83974a<C19427e> gsonProvider;
    private final InterfaceC83974a<TripFixedThreadPoolSchedulerFactory> guestAndSharedThreadPoolFactoryProvider;
    private final InterfaceC83974a<FolderProvider> jsonToFolderUtilProvider;
    private final InterfaceC83974a<TripFixedThreadPoolSchedulerFactory> networkThreadPoolFactoryProvider;
    private final InterfaceC83974a<NetworkUtil> networkUtilProvider;
    private final InterfaceC83974a<TripsStorageManager> storageManagerProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<TripFolderFilterUtil> tripFolderFilterUtilProvider;
    private final InterfaceC83974a<TripFolderService> tripFolderServiceProvider;
    private final InterfaceC83974a<TripFoldersLastUpdatedTimeUtil> tripFoldersLastUpdatedTimeUtilProvider;
    private final InterfaceC83974a<TripSyncStateModel> tripSyncStateModelProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;
    private final InterfaceC83974a<UserState> userStateProvider;

    public TripSyncManager_Factory(InterfaceC83974a<FolderProvider> interfaceC83974a, InterfaceC83974a<TripFolderService> interfaceC83974a2, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a3, InterfaceC83974a<UserState> interfaceC83974a4, InterfaceC83974a<TripSyncStateModel> interfaceC83974a5, InterfaceC83974a<NetworkUtil> interfaceC83974a6, InterfaceC83974a<TripFoldersLastUpdatedTimeUtil> interfaceC83974a7, InterfaceC83974a<TripFixedThreadPoolSchedulerFactory> interfaceC83974a8, InterfaceC83974a<TripFixedThreadPoolSchedulerFactory> interfaceC83974a9, InterfaceC83974a<TripFixedThreadPoolSchedulerFactory> interfaceC83974a10, InterfaceC83974a<SystemEventLogger> interfaceC83974a11, InterfaceC83974a<DateTimeSource> interfaceC83974a12, InterfaceC83974a<TripFolderFilterUtil> interfaceC83974a13, InterfaceC83974a<TripsStorageManager> interfaceC83974a14, InterfaceC83974a<C19427e> interfaceC83974a15) {
        this.jsonToFolderUtilProvider = interfaceC83974a;
        this.tripFolderServiceProvider = interfaceC83974a2;
        this.userLoginStateChangeListenerProvider = interfaceC83974a3;
        this.userStateProvider = interfaceC83974a4;
        this.tripSyncStateModelProvider = interfaceC83974a5;
        this.networkUtilProvider = interfaceC83974a6;
        this.tripFoldersLastUpdatedTimeUtilProvider = interfaceC83974a7;
        this.networkThreadPoolFactoryProvider = interfaceC83974a8;
        this.computeAndStorageThreadPoolFactoryProvider = interfaceC83974a9;
        this.guestAndSharedThreadPoolFactoryProvider = interfaceC83974a10;
        this.systemEventLoggerProvider = interfaceC83974a11;
        this.dateTimeProvider = interfaceC83974a12;
        this.tripFolderFilterUtilProvider = interfaceC83974a13;
        this.storageManagerProvider = interfaceC83974a14;
        this.gsonProvider = interfaceC83974a15;
    }

    public static TripSyncManager_Factory create(InterfaceC83974a<FolderProvider> interfaceC83974a, InterfaceC83974a<TripFolderService> interfaceC83974a2, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a3, InterfaceC83974a<UserState> interfaceC83974a4, InterfaceC83974a<TripSyncStateModel> interfaceC83974a5, InterfaceC83974a<NetworkUtil> interfaceC83974a6, InterfaceC83974a<TripFoldersLastUpdatedTimeUtil> interfaceC83974a7, InterfaceC83974a<TripFixedThreadPoolSchedulerFactory> interfaceC83974a8, InterfaceC83974a<TripFixedThreadPoolSchedulerFactory> interfaceC83974a9, InterfaceC83974a<TripFixedThreadPoolSchedulerFactory> interfaceC83974a10, InterfaceC83974a<SystemEventLogger> interfaceC83974a11, InterfaceC83974a<DateTimeSource> interfaceC83974a12, InterfaceC83974a<TripFolderFilterUtil> interfaceC83974a13, InterfaceC83974a<TripsStorageManager> interfaceC83974a14, InterfaceC83974a<C19427e> interfaceC83974a15) {
        return new TripSyncManager_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15);
    }

    public static TripSyncManager newInstance(FolderProvider folderProvider, TripFolderService tripFolderService, UserLoginStateChangeListener userLoginStateChangeListener, UserState userState, TripSyncStateModel tripSyncStateModel, NetworkUtil networkUtil, TripFoldersLastUpdatedTimeUtil tripFoldersLastUpdatedTimeUtil, TripFixedThreadPoolSchedulerFactory tripFixedThreadPoolSchedulerFactory, TripFixedThreadPoolSchedulerFactory tripFixedThreadPoolSchedulerFactory2, TripFixedThreadPoolSchedulerFactory tripFixedThreadPoolSchedulerFactory3, SystemEventLogger systemEventLogger, DateTimeSource dateTimeSource, TripFolderFilterUtil tripFolderFilterUtil, TripsStorageManager tripsStorageManager, C19427e c19427e) {
        return new TripSyncManager(folderProvider, tripFolderService, userLoginStateChangeListener, userState, tripSyncStateModel, networkUtil, tripFoldersLastUpdatedTimeUtil, tripFixedThreadPoolSchedulerFactory, tripFixedThreadPoolSchedulerFactory2, tripFixedThreadPoolSchedulerFactory3, systemEventLogger, dateTimeSource, tripFolderFilterUtil, tripsStorageManager, c19427e);
    }

    @Override // xt3.InterfaceC83974a
    public TripSyncManager get() {
        return newInstance(this.jsonToFolderUtilProvider.get(), this.tripFolderServiceProvider.get(), this.userLoginStateChangeListenerProvider.get(), this.userStateProvider.get(), this.tripSyncStateModelProvider.get(), this.networkUtilProvider.get(), this.tripFoldersLastUpdatedTimeUtilProvider.get(), this.networkThreadPoolFactoryProvider.get(), this.computeAndStorageThreadPoolFactoryProvider.get(), this.guestAndSharedThreadPoolFactoryProvider.get(), this.systemEventLoggerProvider.get(), this.dateTimeProvider.get(), this.tripFolderFilterUtilProvider.get(), this.storageManagerProvider.get(), this.gsonProvider.get());
    }
}
