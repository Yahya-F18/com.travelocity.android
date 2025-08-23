package com.expedia.communications.core.data.sources;

import com.expedia.communications.core.network.apollo.CommunicationCenterApolloClient;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CommunicationsEntryPointDataSourceImpl_Factory implements InterfaceC86007c<CommunicationsEntryPointDataSourceImpl> {
    private final InterfaceC83974a<CommunicationCenterApolloClient> apolloClientProvider;

    public CommunicationsEntryPointDataSourceImpl_Factory(InterfaceC83974a<CommunicationCenterApolloClient> interfaceC83974a) {
        this.apolloClientProvider = interfaceC83974a;
    }

    public static CommunicationsEntryPointDataSourceImpl_Factory create(InterfaceC83974a<CommunicationCenterApolloClient> interfaceC83974a) {
        return new CommunicationsEntryPointDataSourceImpl_Factory(interfaceC83974a);
    }

    public static CommunicationsEntryPointDataSourceImpl newInstance(CommunicationCenterApolloClient communicationCenterApolloClient) {
        return new CommunicationsEntryPointDataSourceImpl(communicationCenterApolloClient);
    }

    @Override // xt3.InterfaceC83974a
    public CommunicationsEntryPointDataSourceImpl get() {
        return newInstance(this.apolloClientProvider.get());
    }
}
