package com.expedia.bookings.dagger;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphQLCoroutinesClient;
import com.expedia.bookings.universallogin.UniversalLoginSMSOTPRemoteDataSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.UniversalLoginModule_ProvideUniversalLoginSMSOTPRemoteDataSourceFactory */
/* loaded from: classes4.dex */
public final class C11050xc44beba3 implements InterfaceC86007c<UniversalLoginSMSOTPRemoteDataSource> {
    private final InterfaceC83974a<GraphQLCoroutinesClient> clientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final UniversalLoginModule module;

    public C11050xc44beba3(UniversalLoginModule universalLoginModule, InterfaceC83974a<GraphQLCoroutinesClient> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        this.module = universalLoginModule;
        this.clientProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
    }

    public static C11050xc44beba3 create(UniversalLoginModule universalLoginModule, InterfaceC83974a<GraphQLCoroutinesClient> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        return new C11050xc44beba3(universalLoginModule, interfaceC83974a, interfaceC83974a2);
    }

    public static UniversalLoginSMSOTPRemoteDataSource provideUniversalLoginSMSOTPRemoteDataSource(UniversalLoginModule universalLoginModule, GraphQLCoroutinesClient graphQLCoroutinesClient, BexApiContextInputProvider bexApiContextInputProvider) {
        return (UniversalLoginSMSOTPRemoteDataSource) C86010f.m270122e(universalLoginModule.provideUniversalLoginSMSOTPRemoteDataSource(graphQLCoroutinesClient, bexApiContextInputProvider));
    }

    @Override // xt3.InterfaceC83974a
    public UniversalLoginSMSOTPRemoteDataSource get() {
        return provideUniversalLoginSMSOTPRemoteDataSource(this.module, this.clientProvider.get(), this.contextInputProvider.get());
    }
}
