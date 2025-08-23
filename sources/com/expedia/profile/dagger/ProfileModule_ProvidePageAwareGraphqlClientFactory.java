package com.expedia.profile.dagger;

import com.expedia.bookings.services.graphql.GraphqlClient;
import com.expedia.bookings.services.graphql.PageAwareGraphqlClient;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileModule_ProvidePageAwareGraphqlClientFactory implements InterfaceC86007c<GraphqlClient> {
    private final InterfaceC83974a<PageAwareGraphqlClient> clientProvider;
    private final ProfileModule module;

    public ProfileModule_ProvidePageAwareGraphqlClientFactory(ProfileModule profileModule, InterfaceC83974a<PageAwareGraphqlClient> interfaceC83974a) {
        this.module = profileModule;
        this.clientProvider = interfaceC83974a;
    }

    public static ProfileModule_ProvidePageAwareGraphqlClientFactory create(ProfileModule profileModule, InterfaceC83974a<PageAwareGraphqlClient> interfaceC83974a) {
        return new ProfileModule_ProvidePageAwareGraphqlClientFactory(profileModule, interfaceC83974a);
    }

    public static GraphqlClient providePageAwareGraphqlClient(ProfileModule profileModule, PageAwareGraphqlClient pageAwareGraphqlClient) {
        return (GraphqlClient) C86010f.m270122e(profileModule.providePageAwareGraphqlClient(pageAwareGraphqlClient));
    }

    @Override // xt3.InterfaceC83974a
    public GraphqlClient get() {
        return providePageAwareGraphqlClient(this.module, this.clientProvider.get());
    }
}
