package com.expedia.bookings.dagger;

import com.expedia.bookings.repo.LXRepo;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.p125lx.common.LXRemoteDataSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvideLxRepoFactory implements InterfaceC86007c<LXRepo> {
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<LXRemoteDataSource> lxRemoteDataSourceProvider;

    public RepoModule_ProvideLxRepoFactory(InterfaceC83974a<LXRemoteDataSource> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        this.lxRemoteDataSourceProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
    }

    public static RepoModule_ProvideLxRepoFactory create(InterfaceC83974a<LXRemoteDataSource> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        return new RepoModule_ProvideLxRepoFactory(interfaceC83974a, interfaceC83974a2);
    }

    public static LXRepo provideLxRepo(LXRemoteDataSource lXRemoteDataSource, BexApiContextInputProvider bexApiContextInputProvider) {
        return (LXRepo) C86010f.m270122e(RepoModule.INSTANCE.provideLxRepo(lXRemoteDataSource, bexApiContextInputProvider));
    }

    @Override // xt3.InterfaceC83974a
    public LXRepo get() {
        return provideLxRepo(this.lxRemoteDataSourceProvider.get(), this.contextInputProvider.get());
    }
}
