package com.expedia.bookings.dagger;

import com.expedia.bookings.services.mojo.MojoParams;
import com.expedia.bookings.services.mojo.MojoRemoteDataSource;
import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import com.expedia.bookings.storefront.mojo.MojoQueryDataParser;
import com.expedia.bookings.storefront.mojo.SDUIMojoData;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvidesMojoDataRepoFactory implements InterfaceC86007c<RefreshableEGResultRepo<MojoParams, SDUIMojoData>> {
    private final InterfaceC83974a<MojoQueryDataParser> mojoQueryDataParserProvider;
    private final InterfaceC83974a<MojoRemoteDataSource> remoteDataSourceProvider;

    public RepoModule_ProvidesMojoDataRepoFactory(InterfaceC83974a<MojoRemoteDataSource> interfaceC83974a, InterfaceC83974a<MojoQueryDataParser> interfaceC83974a2) {
        this.remoteDataSourceProvider = interfaceC83974a;
        this.mojoQueryDataParserProvider = interfaceC83974a2;
    }

    public static RepoModule_ProvidesMojoDataRepoFactory create(InterfaceC83974a<MojoRemoteDataSource> interfaceC83974a, InterfaceC83974a<MojoQueryDataParser> interfaceC83974a2) {
        return new RepoModule_ProvidesMojoDataRepoFactory(interfaceC83974a, interfaceC83974a2);
    }

    public static RefreshableEGResultRepo<MojoParams, SDUIMojoData> providesMojoDataRepo(MojoRemoteDataSource mojoRemoteDataSource, MojoQueryDataParser mojoQueryDataParser) {
        return (RefreshableEGResultRepo) C86010f.m270122e(RepoModule.INSTANCE.providesMojoDataRepo(mojoRemoteDataSource, mojoQueryDataParser));
    }

    @Override // xt3.InterfaceC83974a
    public RefreshableEGResultRepo<MojoParams, SDUIMojoData> get() {
        return providesMojoDataRepo(this.remoteDataSourceProvider.get(), this.mojoQueryDataParserProvider.get());
    }
}
