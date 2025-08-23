package com.expedia.bookings.launch.profilecompleteness;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphQLCoroutinesClient;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ProfileCompletenessRepositoryImpl_Factory implements InterfaceC86007c<ProfileCompletenessRepositoryImpl> {
    private final InterfaceC83974a<GraphQLCoroutinesClient> clientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<AbstractC84087k0> iODispatcherProvider;
    private final InterfaceC83974a<ProfileCompletenessDataTransformer> profileCompletenessDataTransformerProvider;

    public ProfileCompletenessRepositoryImpl_Factory(InterfaceC83974a<GraphQLCoroutinesClient> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2, InterfaceC83974a<AbstractC84087k0> interfaceC83974a3, InterfaceC83974a<ProfileCompletenessDataTransformer> interfaceC83974a4) {
        this.clientProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
        this.iODispatcherProvider = interfaceC83974a3;
        this.profileCompletenessDataTransformerProvider = interfaceC83974a4;
    }

    public static ProfileCompletenessRepositoryImpl_Factory create(InterfaceC83974a<GraphQLCoroutinesClient> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2, InterfaceC83974a<AbstractC84087k0> interfaceC83974a3, InterfaceC83974a<ProfileCompletenessDataTransformer> interfaceC83974a4) {
        return new ProfileCompletenessRepositoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static ProfileCompletenessRepositoryImpl newInstance(GraphQLCoroutinesClient graphQLCoroutinesClient, BexApiContextInputProvider bexApiContextInputProvider, AbstractC84087k0 abstractC84087k0, ProfileCompletenessDataTransformer profileCompletenessDataTransformer) {
        return new ProfileCompletenessRepositoryImpl(graphQLCoroutinesClient, bexApiContextInputProvider, abstractC84087k0, profileCompletenessDataTransformer);
    }

    @Override // xt3.InterfaceC83974a
    public ProfileCompletenessRepositoryImpl get() {
        return newInstance(this.clientProvider.get(), this.contextInputProvider.get(), this.iODispatcherProvider.get(), this.profileCompletenessDataTransformerProvider.get());
    }
}
