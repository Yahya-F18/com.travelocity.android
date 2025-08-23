package com.expedia.bookings.loyalty.onboarding.universalonboarding;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphQLCoroutinesClient;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UniversalOnboardingRepositoryImpl_Factory implements InterfaceC86007c<UniversalOnboardingRepositoryImpl> {
    private final InterfaceC83974a<GraphQLCoroutinesClient> clientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<AbstractC84087k0> iODispatcherProvider;

    public UniversalOnboardingRepositoryImpl_Factory(InterfaceC83974a<GraphQLCoroutinesClient> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2, InterfaceC83974a<AbstractC84087k0> interfaceC83974a3) {
        this.clientProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
        this.iODispatcherProvider = interfaceC83974a3;
    }

    public static UniversalOnboardingRepositoryImpl_Factory create(InterfaceC83974a<GraphQLCoroutinesClient> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2, InterfaceC83974a<AbstractC84087k0> interfaceC83974a3) {
        return new UniversalOnboardingRepositoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static UniversalOnboardingRepositoryImpl newInstance(GraphQLCoroutinesClient graphQLCoroutinesClient, BexApiContextInputProvider bexApiContextInputProvider, AbstractC84087k0 abstractC84087k0) {
        return new UniversalOnboardingRepositoryImpl(graphQLCoroutinesClient, bexApiContextInputProvider, abstractC84087k0);
    }

    @Override // xt3.InterfaceC83974a
    public UniversalOnboardingRepositoryImpl get() {
        return newInstance(this.clientProvider.get(), this.contextInputProvider.get(), this.iODispatcherProvider.get());
    }
}
