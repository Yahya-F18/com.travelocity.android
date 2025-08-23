package com.expedia.bookings.dagger;

import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import com.expedia.dealdiscovery.domain.DealDiscoveryEntryRemoteDataSourceImpl;
import kotlin.Unit;
import me.DealsEntryPointQuery;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvidesDealsEntryPointRepoFactory implements InterfaceC86007c<RefreshableEGResultRepo<Unit, DealsEntryPointQuery.Data>> {
    private final InterfaceC83974a<DealDiscoveryEntryRemoteDataSourceImpl> remoteDataSourceProvider;

    public RepoModule_ProvidesDealsEntryPointRepoFactory(InterfaceC83974a<DealDiscoveryEntryRemoteDataSourceImpl> interfaceC83974a) {
        this.remoteDataSourceProvider = interfaceC83974a;
    }

    public static RepoModule_ProvidesDealsEntryPointRepoFactory create(InterfaceC83974a<DealDiscoveryEntryRemoteDataSourceImpl> interfaceC83974a) {
        return new RepoModule_ProvidesDealsEntryPointRepoFactory(interfaceC83974a);
    }

    public static RefreshableEGResultRepo<Unit, DealsEntryPointQuery.Data> providesDealsEntryPointRepo(DealDiscoveryEntryRemoteDataSourceImpl dealDiscoveryEntryRemoteDataSourceImpl) {
        return (RefreshableEGResultRepo) C86010f.m270122e(RepoModule.INSTANCE.providesDealsEntryPointRepo(dealDiscoveryEntryRemoteDataSourceImpl));
    }

    @Override // xt3.InterfaceC83974a
    public RefreshableEGResultRepo<Unit, DealsEntryPointQuery.Data> get() {
        return providesDealsEntryPointRepo(this.remoteDataSourceProvider.get());
    }
}
