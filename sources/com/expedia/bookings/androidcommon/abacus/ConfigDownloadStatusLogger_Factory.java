package com.expedia.bookings.androidcommon.abacus;

import com.expedia.bookings.androidcommon.connectivity.NetworkConnectivity;
import com.expedia.bookings.androidcommon.data.C10185Db;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.services.NonFatalLogger;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class ConfigDownloadStatusLogger_Factory implements InterfaceC86007c<ConfigDownloadStatusLogger> {
    private final InterfaceC83974a<SystemEventLogger> configLoggerProvider;
    private final InterfaceC83974a<C10185Db> dbProvider;
    private final InterfaceC83974a<NonFatalLogger> exceptionLoggingProvider;
    private final InterfaceC83974a<NetworkConnectivity> networkConnectivityProvider;
    private final InterfaceC83974a<NonFatalLogger> nonFatalLoggerProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;

    public ConfigDownloadStatusLogger_Factory(InterfaceC83974a<SystemEventLogger> interfaceC83974a, InterfaceC83974a<NonFatalLogger> interfaceC83974a2, InterfaceC83974a<NetworkConnectivity> interfaceC83974a3, InterfaceC83974a<NonFatalLogger> interfaceC83974a4, InterfaceC83974a<C10185Db> interfaceC83974a5, InterfaceC83974a<PointOfSaleSource> interfaceC83974a6) {
        this.configLoggerProvider = interfaceC83974a;
        this.exceptionLoggingProvider = interfaceC83974a2;
        this.networkConnectivityProvider = interfaceC83974a3;
        this.nonFatalLoggerProvider = interfaceC83974a4;
        this.dbProvider = interfaceC83974a5;
        this.pointOfSaleSourceProvider = interfaceC83974a6;
    }

    public static ConfigDownloadStatusLogger_Factory create(InterfaceC83974a<SystemEventLogger> interfaceC83974a, InterfaceC83974a<NonFatalLogger> interfaceC83974a2, InterfaceC83974a<NetworkConnectivity> interfaceC83974a3, InterfaceC83974a<NonFatalLogger> interfaceC83974a4, InterfaceC83974a<C10185Db> interfaceC83974a5, InterfaceC83974a<PointOfSaleSource> interfaceC83974a6) {
        return new ConfigDownloadStatusLogger_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static ConfigDownloadStatusLogger newInstance(SystemEventLogger systemEventLogger, NonFatalLogger nonFatalLogger, NetworkConnectivity networkConnectivity, NonFatalLogger nonFatalLogger2, C10185Db c10185Db, PointOfSaleSource pointOfSaleSource) {
        return new ConfigDownloadStatusLogger(systemEventLogger, nonFatalLogger, networkConnectivity, nonFatalLogger2, c10185Db, pointOfSaleSource);
    }

    @Override // xt3.InterfaceC83974a
    public ConfigDownloadStatusLogger get() {
        return newInstance(this.configLoggerProvider.get(), this.exceptionLoggingProvider.get(), this.networkConnectivityProvider.get(), this.nonFatalLoggerProvider.get(), this.dbProvider.get(), this.pointOfSaleSourceProvider.get());
    }
}
