package com.expedia.bookings.dagger;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphqlClient;
import com.expedia.bookings.utils.IRAFGraphqlServiceRepo;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvideRAFGraphqlServiceRepoFactory implements InterfaceC86007c<IRAFGraphqlServiceRepo> {
    private final InterfaceC83974a<GraphqlClient> apolloClientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;

    public RepoModule_ProvideRAFGraphqlServiceRepoFactory(InterfaceC83974a<GraphqlClient> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        this.apolloClientProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
    }

    public static RepoModule_ProvideRAFGraphqlServiceRepoFactory create(InterfaceC83974a<GraphqlClient> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        return new RepoModule_ProvideRAFGraphqlServiceRepoFactory(interfaceC83974a, interfaceC83974a2);
    }

    public static IRAFGraphqlServiceRepo provideRAFGraphqlServiceRepo(GraphqlClient graphqlClient, BexApiContextInputProvider bexApiContextInputProvider) {
        return (IRAFGraphqlServiceRepo) C86010f.m270122e(RepoModule.INSTANCE.provideRAFGraphqlServiceRepo(graphqlClient, bexApiContextInputProvider));
    }

    @Override // xt3.InterfaceC83974a
    public IRAFGraphqlServiceRepo get() {
        return provideRAFGraphqlServiceRepo(this.apolloClientProvider.get(), this.contextInputProvider.get());
    }
}
