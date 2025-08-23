package com.expedia.bookings.offline;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.expedia.bookings.offline.foregroundinfo.ForegroundNotificationProvider;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.offline.TripsInitiateOfflineResultRefreshHandler;
import com.expedia.offline.util.DeviceStateProvider;
import xt3.InterfaceC83974a;

/* loaded from: classes4.dex */
public final class TripsOfflineDataFetchWorker_Factory {
    private final InterfaceC83974a<DeviceStateProvider> deviceStateProvider;
    private final InterfaceC83974a<ForegroundNotificationProvider> foregroundNotificationProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<TripsInitiateOfflineResultRefreshHandler> tripsOfflineDataFetchHandlerProvider;

    public TripsOfflineDataFetchWorker_Factory(InterfaceC83974a<TripsInitiateOfflineResultRefreshHandler> interfaceC83974a, InterfaceC83974a<SystemEventLogger> interfaceC83974a2, InterfaceC83974a<DeviceStateProvider> interfaceC83974a3, InterfaceC83974a<ForegroundNotificationProvider> interfaceC83974a4) {
        this.tripsOfflineDataFetchHandlerProvider = interfaceC83974a;
        this.systemEventLoggerProvider = interfaceC83974a2;
        this.deviceStateProvider = interfaceC83974a3;
        this.foregroundNotificationProvider = interfaceC83974a4;
    }

    public static TripsOfflineDataFetchWorker_Factory create(InterfaceC83974a<TripsInitiateOfflineResultRefreshHandler> interfaceC83974a, InterfaceC83974a<SystemEventLogger> interfaceC83974a2, InterfaceC83974a<DeviceStateProvider> interfaceC83974a3, InterfaceC83974a<ForegroundNotificationProvider> interfaceC83974a4) {
        return new TripsOfflineDataFetchWorker_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static TripsOfflineDataFetchWorker newInstance(Context context, WorkerParameters workerParameters, TripsInitiateOfflineResultRefreshHandler tripsInitiateOfflineResultRefreshHandler, SystemEventLogger systemEventLogger, DeviceStateProvider deviceStateProvider, ForegroundNotificationProvider foregroundNotificationProvider) {
        return new TripsOfflineDataFetchWorker(context, workerParameters, tripsInitiateOfflineResultRefreshHandler, systemEventLogger, deviceStateProvider, foregroundNotificationProvider);
    }

    public TripsOfflineDataFetchWorker get(Context context, WorkerParameters workerParameters) {
        return newInstance(context, workerParameters, this.tripsOfflineDataFetchHandlerProvider.get(), this.systemEventLoggerProvider.get(), this.deviceStateProvider.get(), this.foregroundNotificationProvider.get());
    }
}
