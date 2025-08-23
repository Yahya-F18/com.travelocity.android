package com.expedia.bookings.dagger;

import com.expedia.bookings.services.Rx3ApolloSource;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.packages.network.initiate.PackagesSessionInitiateNetworkDataSource;
import la.C43325c;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.PackageModuleV2_Companion_ProvideSessionInitiateNetworkDataSource$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C11018x2a1fe95a implements InterfaceC86007c<PackagesSessionInitiateNetworkDataSource> {
    private final InterfaceC83974a<C43325c> clientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<Rx3ApolloSource> rx3ApolloSourceProvider;

    public C11018x2a1fe95a(InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<Rx3ApolloSource> interfaceC83974a2, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a3) {
        this.clientProvider = interfaceC83974a;
        this.rx3ApolloSourceProvider = interfaceC83974a2;
        this.contextInputProvider = interfaceC83974a3;
    }

    public static C11018x2a1fe95a create(InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<Rx3ApolloSource> interfaceC83974a2, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a3) {
        return new C11018x2a1fe95a(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    /* renamed from: provideSessionInitiateNetworkDataSource$project_travelocityRelease */
    public static PackagesSessionInitiateNetworkDataSource m40821xa92bceec(C43325c c43325c, Rx3ApolloSource rx3ApolloSource, BexApiContextInputProvider bexApiContextInputProvider) {
        return (PackagesSessionInitiateNetworkDataSource) C86010f.m270122e(PackageModuleV2.INSTANCE.m40807xa92bceec(c43325c, rx3ApolloSource, bexApiContextInputProvider));
    }

    @Override // xt3.InterfaceC83974a
    public PackagesSessionInitiateNetworkDataSource get() {
        return m40821xa92bceec(this.clientProvider.get(), this.rx3ApolloSourceProvider.get(), this.contextInputProvider.get());
    }
}
