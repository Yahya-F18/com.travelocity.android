package com.expedia.profile.dagger;

import com.expedia.profile.WarmStartNameRemoteDataSource;
import com.expedia.profile.WarmStartNameRemoteDataSourceImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileModule_ProvideWarmStartNameRemoteDataSourceFactory implements InterfaceC86007c<WarmStartNameRemoteDataSource> {
    private final InterfaceC83974a<WarmStartNameRemoteDataSourceImpl> implProvider;
    private final ProfileModule module;

    public ProfileModule_ProvideWarmStartNameRemoteDataSourceFactory(ProfileModule profileModule, InterfaceC83974a<WarmStartNameRemoteDataSourceImpl> interfaceC83974a) {
        this.module = profileModule;
        this.implProvider = interfaceC83974a;
    }

    public static ProfileModule_ProvideWarmStartNameRemoteDataSourceFactory create(ProfileModule profileModule, InterfaceC83974a<WarmStartNameRemoteDataSourceImpl> interfaceC83974a) {
        return new ProfileModule_ProvideWarmStartNameRemoteDataSourceFactory(profileModule, interfaceC83974a);
    }

    public static WarmStartNameRemoteDataSource provideWarmStartNameRemoteDataSource(ProfileModule profileModule, WarmStartNameRemoteDataSourceImpl warmStartNameRemoteDataSourceImpl) {
        return (WarmStartNameRemoteDataSource) C86010f.m270122e(profileModule.provideWarmStartNameRemoteDataSource(warmStartNameRemoteDataSourceImpl));
    }

    @Override // xt3.InterfaceC83974a
    public WarmStartNameRemoteDataSource get() {
        return provideWarmStartNameRemoteDataSource(this.module, this.implProvider.get());
    }
}
