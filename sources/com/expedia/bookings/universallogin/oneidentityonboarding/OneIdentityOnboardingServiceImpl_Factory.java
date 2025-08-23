package com.expedia.bookings.universallogin.oneidentityonboarding;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphQLCoroutinesClient;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class OneIdentityOnboardingServiceImpl_Factory implements InterfaceC86007c<OneIdentityOnboardingServiceImpl> {
    private final InterfaceC83974a<GraphQLCoroutinesClient> clientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<AbstractC84087k0> iODispatcherProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;

    public OneIdentityOnboardingServiceImpl_Factory(InterfaceC83974a<AbstractC84087k0> interfaceC83974a, InterfaceC83974a<GraphQLCoroutinesClient> interfaceC83974a2, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a3, InterfaceC83974a<SystemEventLogger> interfaceC83974a4) {
        this.iODispatcherProvider = interfaceC83974a;
        this.clientProvider = interfaceC83974a2;
        this.contextInputProvider = interfaceC83974a3;
        this.systemEventLoggerProvider = interfaceC83974a4;
    }

    public static OneIdentityOnboardingServiceImpl_Factory create(InterfaceC83974a<AbstractC84087k0> interfaceC83974a, InterfaceC83974a<GraphQLCoroutinesClient> interfaceC83974a2, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a3, InterfaceC83974a<SystemEventLogger> interfaceC83974a4) {
        return new OneIdentityOnboardingServiceImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static OneIdentityOnboardingServiceImpl newInstance(AbstractC84087k0 abstractC84087k0, GraphQLCoroutinesClient graphQLCoroutinesClient, BexApiContextInputProvider bexApiContextInputProvider, SystemEventLogger systemEventLogger) {
        return new OneIdentityOnboardingServiceImpl(abstractC84087k0, graphQLCoroutinesClient, bexApiContextInputProvider, systemEventLogger);
    }

    @Override // xt3.InterfaceC83974a
    public OneIdentityOnboardingServiceImpl get() {
        return newInstance(this.iODispatcherProvider.get(), this.clientProvider.get(), this.contextInputProvider.get(), this.systemEventLoggerProvider.get());
    }
}
