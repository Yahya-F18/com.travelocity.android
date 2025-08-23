package com.expedia.bookings.dagger;

import com.expedia.bookings.services.insurtechProductCollection.InsurtechProductCollectionDataSource;
import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import gu.InsurtechProductCollectionQuery;
import kotlin.Unit;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvidesInsurtechProductCollectionRepoFactory implements InterfaceC86007c<RefreshableEGResultRepo<Unit, InsurtechProductCollectionQuery.Data>> {
    private final InterfaceC83974a<InsurtechProductCollectionDataSource> remoteDataSourceProvider;

    public RepoModule_ProvidesInsurtechProductCollectionRepoFactory(InterfaceC83974a<InsurtechProductCollectionDataSource> interfaceC83974a) {
        this.remoteDataSourceProvider = interfaceC83974a;
    }

    public static RepoModule_ProvidesInsurtechProductCollectionRepoFactory create(InterfaceC83974a<InsurtechProductCollectionDataSource> interfaceC83974a) {
        return new RepoModule_ProvidesInsurtechProductCollectionRepoFactory(interfaceC83974a);
    }

    public static RefreshableEGResultRepo<Unit, InsurtechProductCollectionQuery.Data> providesInsurtechProductCollectionRepo(InsurtechProductCollectionDataSource insurtechProductCollectionDataSource) {
        return (RefreshableEGResultRepo) C86010f.m270122e(RepoModule.INSTANCE.providesInsurtechProductCollectionRepo(insurtechProductCollectionDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public RefreshableEGResultRepo<Unit, InsurtechProductCollectionQuery.Data> get() {
        return providesInsurtechProductCollectionRepo(this.remoteDataSourceProvider.get());
    }
}
