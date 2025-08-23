package com.expedia.bookings.services.lastActivitySignal;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import kotlin.coroutines.CoroutineContext;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class LastActivitySignalRepoImpl_Factory implements InterfaceC86007c<LastActivitySignalRepoImpl> {
    private final InterfaceC83974a<CoroutineContext> coroutineContextProvider;
    private final InterfaceC83974a<LastActivitySignalDataParser> lastActivitySignalDataParserProvider;
    private final InterfaceC83974a<LastActivitySignalOfflineDataSource> lastActivitySignalOfflineDataSourceProvider;
    private final InterfaceC83974a<LastActivitySignalRemoteDataSource> lastActivitySignalRemoteDataSourceProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;

    public LastActivitySignalRepoImpl_Factory(InterfaceC83974a<CoroutineContext> interfaceC83974a, InterfaceC83974a<LastActivitySignalDataParser> interfaceC83974a2, InterfaceC83974a<LastActivitySignalOfflineDataSource> interfaceC83974a3, InterfaceC83974a<LastActivitySignalRemoteDataSource> interfaceC83974a4, InterfaceC83974a<SystemEventLogger> interfaceC83974a5) {
        this.coroutineContextProvider = interfaceC83974a;
        this.lastActivitySignalDataParserProvider = interfaceC83974a2;
        this.lastActivitySignalOfflineDataSourceProvider = interfaceC83974a3;
        this.lastActivitySignalRemoteDataSourceProvider = interfaceC83974a4;
        this.systemEventLoggerProvider = interfaceC83974a5;
    }

    public static LastActivitySignalRepoImpl_Factory create(InterfaceC83974a<CoroutineContext> interfaceC83974a, InterfaceC83974a<LastActivitySignalDataParser> interfaceC83974a2, InterfaceC83974a<LastActivitySignalOfflineDataSource> interfaceC83974a3, InterfaceC83974a<LastActivitySignalRemoteDataSource> interfaceC83974a4, InterfaceC83974a<SystemEventLogger> interfaceC83974a5) {
        return new LastActivitySignalRepoImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static LastActivitySignalRepoImpl newInstance(CoroutineContext coroutineContext, LastActivitySignalDataParser lastActivitySignalDataParser, LastActivitySignalOfflineDataSource lastActivitySignalOfflineDataSource, LastActivitySignalRemoteDataSource lastActivitySignalRemoteDataSource, SystemEventLogger systemEventLogger) {
        return new LastActivitySignalRepoImpl(coroutineContext, lastActivitySignalDataParser, lastActivitySignalOfflineDataSource, lastActivitySignalRemoteDataSource, systemEventLogger);
    }

    @Override // xt3.InterfaceC83974a
    public LastActivitySignalRepoImpl get() {
        return newInstance(this.coroutineContextProvider.get(), this.lastActivitySignalDataParserProvider.get(), this.lastActivitySignalOfflineDataSourceProvider.get(), this.lastActivitySignalRemoteDataSourceProvider.get(), this.systemEventLoggerProvider.get());
    }
}
