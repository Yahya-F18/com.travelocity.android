package com.expedia.bookings.services.profile;

import com.expedia.bookings.services.graphql.GraphqlClient;
import com.expedia.bookings.services.graphql.IContextInputProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ProfileDataSourceImpl_Factory implements InterfaceC86007c<ProfileDataSourceImpl> {
    private final InterfaceC83974a<GraphqlClient> apolloClientProvider;
    private final InterfaceC83974a<IContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<String> pageHeaderValueProvider;

    public ProfileDataSourceImpl_Factory(InterfaceC83974a<GraphqlClient> interfaceC83974a, InterfaceC83974a<IContextInputProvider> interfaceC83974a2, InterfaceC83974a<String> interfaceC83974a3) {
        this.apolloClientProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
        this.pageHeaderValueProvider = interfaceC83974a3;
    }

    public static ProfileDataSourceImpl_Factory create(InterfaceC83974a<GraphqlClient> interfaceC83974a, InterfaceC83974a<IContextInputProvider> interfaceC83974a2, InterfaceC83974a<String> interfaceC83974a3) {
        return new ProfileDataSourceImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static ProfileDataSourceImpl newInstance(GraphqlClient graphqlClient, IContextInputProvider iContextInputProvider, String str) {
        return new ProfileDataSourceImpl(graphqlClient, iContextInputProvider, str);
    }

    @Override // xt3.InterfaceC83974a
    public ProfileDataSourceImpl get() {
        return newInstance(this.apolloClientProvider.get(), this.contextInputProvider.get(), this.pageHeaderValueProvider.get());
    }
}
