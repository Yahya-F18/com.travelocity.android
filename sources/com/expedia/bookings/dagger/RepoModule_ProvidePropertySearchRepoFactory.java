package com.expedia.bookings.dagger;

import com.expedia.bookings.datasource.PropertySearchRemoteDataSource;
import com.expedia.bookings.repo.PropertySearchRepo;
import com.expedia.bookings.services.graphql.IContextInputProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvidePropertySearchRepoFactory implements InterfaceC86007c<PropertySearchRepo> {
    private final InterfaceC83974a<IContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<PropertySearchRemoteDataSource> remoteDataSourceProvider;

    public RepoModule_ProvidePropertySearchRepoFactory(InterfaceC83974a<PropertySearchRemoteDataSource> interfaceC83974a, InterfaceC83974a<IContextInputProvider> interfaceC83974a2) {
        this.remoteDataSourceProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
    }

    public static RepoModule_ProvidePropertySearchRepoFactory create(InterfaceC83974a<PropertySearchRemoteDataSource> interfaceC83974a, InterfaceC83974a<IContextInputProvider> interfaceC83974a2) {
        return new RepoModule_ProvidePropertySearchRepoFactory(interfaceC83974a, interfaceC83974a2);
    }

    public static PropertySearchRepo providePropertySearchRepo(PropertySearchRemoteDataSource propertySearchRemoteDataSource, IContextInputProvider iContextInputProvider) {
        return (PropertySearchRepo) C86010f.m270122e(RepoModule.INSTANCE.providePropertySearchRepo(propertySearchRemoteDataSource, iContextInputProvider));
    }

    @Override // xt3.InterfaceC83974a
    public PropertySearchRepo get() {
        return providePropertySearchRepo(this.remoteDataSourceProvider.get(), this.contextInputProvider.get());
    }
}
