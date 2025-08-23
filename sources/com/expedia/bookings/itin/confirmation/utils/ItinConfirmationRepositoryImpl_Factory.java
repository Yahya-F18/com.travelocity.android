package com.expedia.bookings.itin.confirmation.utils;

import com.expedia.bookings.androidcommon.itin.ItinSource;
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.itin.helpers.FindTripFolderHelper;
import com.expedia.bookings.itin.tripstore.utils.FolderProvider;
import com.expedia.bookings.itin.tripstore.utils.ITripSyncManager;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.utils.DateTimeSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinConfirmationRepositoryImpl_Factory implements InterfaceC86007c<ItinConfirmationRepositoryImpl> {
    private final InterfaceC83974a<DateTimeSource> dateTimeSourceProvider;
    private final InterfaceC83974a<String> itinErrorIdProvider;
    private final InterfaceC83974a<ItinIdentifier> itinIdentifierProvider;
    private final InterfaceC83974a<FolderProvider> jsonToFoldersUtilProvider;
    private final InterfaceC83974a<ItinSource> jsonToItinUtilProvider;
    private final InterfaceC83974a<PageUsableData> pageUsableDataProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<SystemEvent> systemEventProvider;
    private final InterfaceC83974a<FindTripFolderHelper> tripFolderHelperProvider;
    private final InterfaceC83974a<ITripSyncManager> tripSyncManagerProvider;

    public ItinConfirmationRepositoryImpl_Factory(InterfaceC83974a<ItinIdentifier> interfaceC83974a, InterfaceC83974a<ItinSource> interfaceC83974a2, InterfaceC83974a<FolderProvider> interfaceC83974a3, InterfaceC83974a<ITripSyncManager> interfaceC83974a4, InterfaceC83974a<FindTripFolderHelper> interfaceC83974a5, InterfaceC83974a<SystemEventLogger> interfaceC83974a6, InterfaceC83974a<PageUsableData> interfaceC83974a7, InterfaceC83974a<DateTimeSource> interfaceC83974a8, InterfaceC83974a<SystemEvent> interfaceC83974a9, InterfaceC83974a<String> interfaceC83974a10) {
        this.itinIdentifierProvider = interfaceC83974a;
        this.jsonToItinUtilProvider = interfaceC83974a2;
        this.jsonToFoldersUtilProvider = interfaceC83974a3;
        this.tripSyncManagerProvider = interfaceC83974a4;
        this.tripFolderHelperProvider = interfaceC83974a5;
        this.systemEventLoggerProvider = interfaceC83974a6;
        this.pageUsableDataProvider = interfaceC83974a7;
        this.dateTimeSourceProvider = interfaceC83974a8;
        this.systemEventProvider = interfaceC83974a9;
        this.itinErrorIdProvider = interfaceC83974a10;
    }

    public static ItinConfirmationRepositoryImpl_Factory create(InterfaceC83974a<ItinIdentifier> interfaceC83974a, InterfaceC83974a<ItinSource> interfaceC83974a2, InterfaceC83974a<FolderProvider> interfaceC83974a3, InterfaceC83974a<ITripSyncManager> interfaceC83974a4, InterfaceC83974a<FindTripFolderHelper> interfaceC83974a5, InterfaceC83974a<SystemEventLogger> interfaceC83974a6, InterfaceC83974a<PageUsableData> interfaceC83974a7, InterfaceC83974a<DateTimeSource> interfaceC83974a8, InterfaceC83974a<SystemEvent> interfaceC83974a9, InterfaceC83974a<String> interfaceC83974a10) {
        return new ItinConfirmationRepositoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10);
    }

    public static ItinConfirmationRepositoryImpl newInstance(ItinIdentifier itinIdentifier, ItinSource itinSource, FolderProvider folderProvider, ITripSyncManager iTripSyncManager, FindTripFolderHelper findTripFolderHelper, SystemEventLogger systemEventLogger, PageUsableData pageUsableData, DateTimeSource dateTimeSource, SystemEvent systemEvent, String str) {
        return new ItinConfirmationRepositoryImpl(itinIdentifier, itinSource, folderProvider, iTripSyncManager, findTripFolderHelper, systemEventLogger, pageUsableData, dateTimeSource, systemEvent, str);
    }

    @Override // xt3.InterfaceC83974a
    public ItinConfirmationRepositoryImpl get() {
        return newInstance(this.itinIdentifierProvider.get(), this.jsonToItinUtilProvider.get(), this.jsonToFoldersUtilProvider.get(), this.tripSyncManagerProvider.get(), this.tripFolderHelperProvider.get(), this.systemEventLoggerProvider.get(), this.pageUsableDataProvider.get(), this.dateTimeSourceProvider.get(), this.systemEventProvider.get(), this.itinErrorIdProvider.get());
    }
}
