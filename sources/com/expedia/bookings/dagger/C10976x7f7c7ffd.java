package com.expedia.bookings.dagger;

import com.expedia.bookings.datasource.PropertySearchRemoteDataSource;
import com.expedia.bookings.services.Rx3ApolloSource;
import la.C43325c;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.NetworkDataSourceModule_ProvidePropertySearchRemoteDateSourceFactory */
/* loaded from: classes4.dex */
public final class C10976x7f7c7ffd implements InterfaceC86007c<PropertySearchRemoteDataSource> {
    private final InterfaceC83974a<C43325c> apolloClientProvider;
    private final InterfaceC83974a<Rx3ApolloSource> rx3ApolloSourceProvider;

    public C10976x7f7c7ffd(InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<Rx3ApolloSource> interfaceC83974a2) {
        this.apolloClientProvider = interfaceC83974a;
        this.rx3ApolloSourceProvider = interfaceC83974a2;
    }

    public static C10976x7f7c7ffd create(InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<Rx3ApolloSource> interfaceC83974a2) {
        return new C10976x7f7c7ffd(interfaceC83974a, interfaceC83974a2);
    }

    public static PropertySearchRemoteDataSource providePropertySearchRemoteDateSource(C43325c c43325c, Rx3ApolloSource rx3ApolloSource) {
        return (PropertySearchRemoteDataSource) C86010f.m270122e(NetworkDataSourceModule.INSTANCE.providePropertySearchRemoteDateSource(c43325c, rx3ApolloSource));
    }

    @Override // xt3.InterfaceC83974a
    public PropertySearchRemoteDataSource get() {
        return providePropertySearchRemoteDateSource(this.apolloClientProvider.get(), this.rx3ApolloSourceProvider.get());
    }
}
