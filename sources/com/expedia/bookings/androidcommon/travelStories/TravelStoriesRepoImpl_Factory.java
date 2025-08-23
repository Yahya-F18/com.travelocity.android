package com.expedia.bookings.androidcommon.travelStories;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphqlClient;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TravelStoriesRepoImpl_Factory implements InterfaceC86007c<TravelStoriesRepoImpl> {
    private final InterfaceC83974a<GraphqlClient> apolloClientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;

    public TravelStoriesRepoImpl_Factory(InterfaceC83974a<GraphqlClient> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        this.apolloClientProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
    }

    public static TravelStoriesRepoImpl_Factory create(InterfaceC83974a<GraphqlClient> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        return new TravelStoriesRepoImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static TravelStoriesRepoImpl newInstance(GraphqlClient graphqlClient, BexApiContextInputProvider bexApiContextInputProvider) {
        return new TravelStoriesRepoImpl(graphqlClient, bexApiContextInputProvider);
    }

    @Override // xt3.InterfaceC83974a
    public TravelStoriesRepoImpl get() {
        return newInstance(this.apolloClientProvider.get(), this.contextInputProvider.get());
    }
}
