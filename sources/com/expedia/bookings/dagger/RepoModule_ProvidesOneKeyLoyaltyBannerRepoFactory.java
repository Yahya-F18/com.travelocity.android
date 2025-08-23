package com.expedia.bookings.dagger;

import com.expedia.bookings.services.onekey.OneKeyLoyaltyBannerQueryParams;
import com.expedia.bookings.services.onekey.OneKeyLoyaltyBannerRemoteDataSource;
import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import p604sw.AndroidOneKeyLoyaltyBannerQuery;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvidesOneKeyLoyaltyBannerRepoFactory implements InterfaceC86007c<RefreshableEGResultRepo<OneKeyLoyaltyBannerQueryParams, AndroidOneKeyLoyaltyBannerQuery.Data>> {
    private final InterfaceC83974a<OneKeyLoyaltyBannerRemoteDataSource> remoteDataSourceProvider;

    public RepoModule_ProvidesOneKeyLoyaltyBannerRepoFactory(InterfaceC83974a<OneKeyLoyaltyBannerRemoteDataSource> interfaceC83974a) {
        this.remoteDataSourceProvider = interfaceC83974a;
    }

    public static RepoModule_ProvidesOneKeyLoyaltyBannerRepoFactory create(InterfaceC83974a<OneKeyLoyaltyBannerRemoteDataSource> interfaceC83974a) {
        return new RepoModule_ProvidesOneKeyLoyaltyBannerRepoFactory(interfaceC83974a);
    }

    public static RefreshableEGResultRepo<OneKeyLoyaltyBannerQueryParams, AndroidOneKeyLoyaltyBannerQuery.Data> providesOneKeyLoyaltyBannerRepo(OneKeyLoyaltyBannerRemoteDataSource oneKeyLoyaltyBannerRemoteDataSource) {
        return (RefreshableEGResultRepo) C86010f.m270122e(RepoModule.INSTANCE.providesOneKeyLoyaltyBannerRepo(oneKeyLoyaltyBannerRemoteDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public RefreshableEGResultRepo<OneKeyLoyaltyBannerQueryParams, AndroidOneKeyLoyaltyBannerQuery.Data> get() {
        return providesOneKeyLoyaltyBannerRepo(this.remoteDataSourceProvider.get());
    }
}
