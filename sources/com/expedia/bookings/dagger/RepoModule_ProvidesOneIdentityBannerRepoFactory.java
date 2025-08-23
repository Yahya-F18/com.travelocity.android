package com.expedia.bookings.dagger;

import com.expedia.bookings.data.oneidentity.InlineNotificationQueryParams;
import com.expedia.bookings.services.onekey.InlineNotificationOneIdentityDataSource;
import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import p809zf.InlineNotificationQuery;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvidesOneIdentityBannerRepoFactory implements InterfaceC86007c<RefreshableEGResultRepo<InlineNotificationQueryParams, InlineNotificationQuery.Data>> {
    private final InterfaceC83974a<InlineNotificationOneIdentityDataSource> remoteDataSourceProvider;

    public RepoModule_ProvidesOneIdentityBannerRepoFactory(InterfaceC83974a<InlineNotificationOneIdentityDataSource> interfaceC83974a) {
        this.remoteDataSourceProvider = interfaceC83974a;
    }

    public static RepoModule_ProvidesOneIdentityBannerRepoFactory create(InterfaceC83974a<InlineNotificationOneIdentityDataSource> interfaceC83974a) {
        return new RepoModule_ProvidesOneIdentityBannerRepoFactory(interfaceC83974a);
    }

    public static RefreshableEGResultRepo<InlineNotificationQueryParams, InlineNotificationQuery.Data> providesOneIdentityBannerRepo(InlineNotificationOneIdentityDataSource inlineNotificationOneIdentityDataSource) {
        return (RefreshableEGResultRepo) C86010f.m270122e(RepoModule.INSTANCE.providesOneIdentityBannerRepo(inlineNotificationOneIdentityDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public RefreshableEGResultRepo<InlineNotificationQueryParams, InlineNotificationQuery.Data> get() {
        return providesOneIdentityBannerRepo(this.remoteDataSourceProvider.get());
    }
}
