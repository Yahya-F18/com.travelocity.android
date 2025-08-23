package com.expedia.bookings.dagger;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.services.template.TemplateRemoteDataSourceImpl;
import com.expedia.bookings.services.template.TemplateRepo;
import com.expedia.bookings.template.TemplateOfflineDataSourceImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvidesTemplateRepoFactory implements InterfaceC86007c<TemplateRepo> {
    private final InterfaceC83974a<TemplateOfflineDataSourceImpl> offlineDataSourceProvider;
    private final InterfaceC83974a<TemplateRemoteDataSourceImpl> remoteDataSourceProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;

    public RepoModule_ProvidesTemplateRepoFactory(InterfaceC83974a<TemplateOfflineDataSourceImpl> interfaceC83974a, InterfaceC83974a<TemplateRemoteDataSourceImpl> interfaceC83974a2, InterfaceC83974a<SystemEventLogger> interfaceC83974a3) {
        this.offlineDataSourceProvider = interfaceC83974a;
        this.remoteDataSourceProvider = interfaceC83974a2;
        this.systemEventLoggerProvider = interfaceC83974a3;
    }

    public static RepoModule_ProvidesTemplateRepoFactory create(InterfaceC83974a<TemplateOfflineDataSourceImpl> interfaceC83974a, InterfaceC83974a<TemplateRemoteDataSourceImpl> interfaceC83974a2, InterfaceC83974a<SystemEventLogger> interfaceC83974a3) {
        return new RepoModule_ProvidesTemplateRepoFactory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static TemplateRepo providesTemplateRepo(TemplateOfflineDataSourceImpl templateOfflineDataSourceImpl, TemplateRemoteDataSourceImpl templateRemoteDataSourceImpl, SystemEventLogger systemEventLogger) {
        return (TemplateRepo) C86010f.m270122e(RepoModule.INSTANCE.providesTemplateRepo(templateOfflineDataSourceImpl, templateRemoteDataSourceImpl, systemEventLogger));
    }

    @Override // xt3.InterfaceC83974a
    public TemplateRepo get() {
        return providesTemplateRepo(this.offlineDataSourceProvider.get(), this.remoteDataSourceProvider.get(), this.systemEventLoggerProvider.get());
    }
}
