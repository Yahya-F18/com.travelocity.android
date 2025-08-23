package com.expedia.bookings.dagger;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.services.template.TemplateRemoteDataSource;
import com.expedia.bookings.services.template.TemplateRepo;
import com.expedia.bookings.template.TemplateOfflineDataSourceImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvideTripsTemplateRepoFactory implements InterfaceC86007c<TemplateRepo> {
    private final InterfaceC83974a<TemplateOfflineDataSourceImpl> offlineDataSourceProvider;
    private final InterfaceC83974a<TemplateRemoteDataSource> remoteDataSourceProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<Long> timeoutProvider;

    public RepoModule_ProvideTripsTemplateRepoFactory(InterfaceC83974a<TemplateOfflineDataSourceImpl> interfaceC83974a, InterfaceC83974a<TemplateRemoteDataSource> interfaceC83974a2, InterfaceC83974a<Long> interfaceC83974a3, InterfaceC83974a<SystemEventLogger> interfaceC83974a4) {
        this.offlineDataSourceProvider = interfaceC83974a;
        this.remoteDataSourceProvider = interfaceC83974a2;
        this.timeoutProvider = interfaceC83974a3;
        this.systemEventLoggerProvider = interfaceC83974a4;
    }

    public static RepoModule_ProvideTripsTemplateRepoFactory create(InterfaceC83974a<TemplateOfflineDataSourceImpl> interfaceC83974a, InterfaceC83974a<TemplateRemoteDataSource> interfaceC83974a2, InterfaceC83974a<Long> interfaceC83974a3, InterfaceC83974a<SystemEventLogger> interfaceC83974a4) {
        return new RepoModule_ProvideTripsTemplateRepoFactory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static TemplateRepo provideTripsTemplateRepo(TemplateOfflineDataSourceImpl templateOfflineDataSourceImpl, TemplateRemoteDataSource templateRemoteDataSource, long j14, SystemEventLogger systemEventLogger) {
        return (TemplateRepo) C86010f.m270122e(RepoModule.INSTANCE.provideTripsTemplateRepo(templateOfflineDataSourceImpl, templateRemoteDataSource, j14, systemEventLogger));
    }

    @Override // xt3.InterfaceC83974a
    public TemplateRepo get() {
        return provideTripsTemplateRepo(this.offlineDataSourceProvider.get(), this.remoteDataSourceProvider.get(), this.timeoutProvider.get().longValue(), this.systemEventLoggerProvider.get());
    }
}
