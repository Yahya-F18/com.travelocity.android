package com.expedia.bookings.dagger;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.services.lastActivitySignal.LastActivitySignalDataParser;
import com.expedia.bookings.services.lastActivitySignal.LastActivitySignalOfflineDataSourceImpl;
import com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRemoteDataSource;
import com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRepo;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvidesLastActivitySignalRepoFactory implements InterfaceC86007c<LastActivitySignalRepo> {
    private final InterfaceC83974a<LastActivitySignalDataParser> lastActivitySignalDataParserProvider;
    private final InterfaceC83974a<LastActivitySignalOfflineDataSourceImpl> lastActivitySignalOfflineDataSourceProvider;
    private final InterfaceC83974a<LastActivitySignalRemoteDataSource> lastActivitySignalRemoteDataSourceProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;

    public RepoModule_ProvidesLastActivitySignalRepoFactory(InterfaceC83974a<LastActivitySignalRemoteDataSource> interfaceC83974a, InterfaceC83974a<LastActivitySignalDataParser> interfaceC83974a2, InterfaceC83974a<LastActivitySignalOfflineDataSourceImpl> interfaceC83974a3, InterfaceC83974a<SystemEventLogger> interfaceC83974a4) {
        this.lastActivitySignalRemoteDataSourceProvider = interfaceC83974a;
        this.lastActivitySignalDataParserProvider = interfaceC83974a2;
        this.lastActivitySignalOfflineDataSourceProvider = interfaceC83974a3;
        this.systemEventLoggerProvider = interfaceC83974a4;
    }

    public static RepoModule_ProvidesLastActivitySignalRepoFactory create(InterfaceC83974a<LastActivitySignalRemoteDataSource> interfaceC83974a, InterfaceC83974a<LastActivitySignalDataParser> interfaceC83974a2, InterfaceC83974a<LastActivitySignalOfflineDataSourceImpl> interfaceC83974a3, InterfaceC83974a<SystemEventLogger> interfaceC83974a4) {
        return new RepoModule_ProvidesLastActivitySignalRepoFactory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static LastActivitySignalRepo providesLastActivitySignalRepo(LastActivitySignalRemoteDataSource lastActivitySignalRemoteDataSource, LastActivitySignalDataParser lastActivitySignalDataParser, LastActivitySignalOfflineDataSourceImpl lastActivitySignalOfflineDataSourceImpl, SystemEventLogger systemEventLogger) {
        return (LastActivitySignalRepo) C86010f.m270122e(RepoModule.INSTANCE.providesLastActivitySignalRepo(lastActivitySignalRemoteDataSource, lastActivitySignalDataParser, lastActivitySignalOfflineDataSourceImpl, systemEventLogger));
    }

    @Override // xt3.InterfaceC83974a
    public LastActivitySignalRepo get() {
        return providesLastActivitySignalRepo(this.lastActivitySignalRemoteDataSourceProvider.get(), this.lastActivitySignalDataParserProvider.get(), this.lastActivitySignalOfflineDataSourceProvider.get(), this.systemEventLoggerProvider.get());
    }
}
