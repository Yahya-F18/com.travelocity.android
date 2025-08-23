package com.expedia.bookings.dagger;

import com.expedia.bookings.services.recentlyViewed.RecentlyViewedV2Params;
import com.expedia.bookings.services.recentlyViewed.RecentlyViewedV2RemoteDataSource;
import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import fo.DiscoveryRecentActivityModuleQuery;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvidesRecentlyViewedV2RepoFactory implements InterfaceC86007c<RefreshableEGResultRepo<RecentlyViewedV2Params, DiscoveryRecentActivityModuleQuery.Data>> {
    private final InterfaceC83974a<RecentlyViewedV2RemoteDataSource> remoteDataSourceProvider;

    public RepoModule_ProvidesRecentlyViewedV2RepoFactory(InterfaceC83974a<RecentlyViewedV2RemoteDataSource> interfaceC83974a) {
        this.remoteDataSourceProvider = interfaceC83974a;
    }

    public static RepoModule_ProvidesRecentlyViewedV2RepoFactory create(InterfaceC83974a<RecentlyViewedV2RemoteDataSource> interfaceC83974a) {
        return new RepoModule_ProvidesRecentlyViewedV2RepoFactory(interfaceC83974a);
    }

    public static RefreshableEGResultRepo<RecentlyViewedV2Params, DiscoveryRecentActivityModuleQuery.Data> providesRecentlyViewedV2Repo(RecentlyViewedV2RemoteDataSource recentlyViewedV2RemoteDataSource) {
        return (RefreshableEGResultRepo) C86010f.m270122e(RepoModule.INSTANCE.providesRecentlyViewedV2Repo(recentlyViewedV2RemoteDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public RefreshableEGResultRepo<RecentlyViewedV2Params, DiscoveryRecentActivityModuleQuery.Data> get() {
        return providesRecentlyViewedV2Repo(this.remoteDataSourceProvider.get());
    }
}
