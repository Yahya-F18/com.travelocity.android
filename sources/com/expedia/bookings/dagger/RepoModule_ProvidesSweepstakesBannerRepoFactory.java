package com.expedia.bookings.dagger;

import com.expedia.bookings.engagement.service.SweepstakesBannerRemoteDataSourceImpl;
import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import kotlin.Unit;
import p353jl.SweepstakesBannerQuery;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvidesSweepstakesBannerRepoFactory implements InterfaceC86007c<RefreshableEGResultRepo<Unit, SweepstakesBannerQuery.Data>> {
    private final InterfaceC83974a<SweepstakesBannerRemoteDataSourceImpl> remoteDataSourceProvider;

    public RepoModule_ProvidesSweepstakesBannerRepoFactory(InterfaceC83974a<SweepstakesBannerRemoteDataSourceImpl> interfaceC83974a) {
        this.remoteDataSourceProvider = interfaceC83974a;
    }

    public static RepoModule_ProvidesSweepstakesBannerRepoFactory create(InterfaceC83974a<SweepstakesBannerRemoteDataSourceImpl> interfaceC83974a) {
        return new RepoModule_ProvidesSweepstakesBannerRepoFactory(interfaceC83974a);
    }

    public static RefreshableEGResultRepo<Unit, SweepstakesBannerQuery.Data> providesSweepstakesBannerRepo(SweepstakesBannerRemoteDataSourceImpl sweepstakesBannerRemoteDataSourceImpl) {
        return (RefreshableEGResultRepo) C86010f.m270122e(RepoModule.INSTANCE.providesSweepstakesBannerRepo(sweepstakesBannerRemoteDataSourceImpl));
    }

    @Override // xt3.InterfaceC83974a
    public RefreshableEGResultRepo<Unit, SweepstakesBannerQuery.Data> get() {
        return providesSweepstakesBannerRepo(this.remoteDataSourceProvider.get());
    }
}
