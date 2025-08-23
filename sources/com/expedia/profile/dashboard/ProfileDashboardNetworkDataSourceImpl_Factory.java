package com.expedia.profile.dashboard;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphQLCoroutinesClient;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileDashboardNetworkDataSourceImpl_Factory implements InterfaceC86007c<ProfileDashboardNetworkDataSourceImpl> {
    private final InterfaceC83974a<GraphQLCoroutinesClient> clientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<UniversalProfileContextProvider> profileContextProvider;

    public ProfileDashboardNetworkDataSourceImpl_Factory(InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a, InterfaceC83974a<UniversalProfileContextProvider> interfaceC83974a2, InterfaceC83974a<GraphQLCoroutinesClient> interfaceC83974a3) {
        this.contextInputProvider = interfaceC83974a;
        this.profileContextProvider = interfaceC83974a2;
        this.clientProvider = interfaceC83974a3;
    }

    public static ProfileDashboardNetworkDataSourceImpl_Factory create(InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a, InterfaceC83974a<UniversalProfileContextProvider> interfaceC83974a2, InterfaceC83974a<GraphQLCoroutinesClient> interfaceC83974a3) {
        return new ProfileDashboardNetworkDataSourceImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static ProfileDashboardNetworkDataSourceImpl newInstance(BexApiContextInputProvider bexApiContextInputProvider, UniversalProfileContextProvider universalProfileContextProvider, GraphQLCoroutinesClient graphQLCoroutinesClient) {
        return new ProfileDashboardNetworkDataSourceImpl(bexApiContextInputProvider, universalProfileContextProvider, graphQLCoroutinesClient);
    }

    @Override // xt3.InterfaceC83974a
    public ProfileDashboardNetworkDataSourceImpl get() {
        return newInstance(this.contextInputProvider.get(), this.profileContextProvider.get(), this.clientProvider.get());
    }
}
