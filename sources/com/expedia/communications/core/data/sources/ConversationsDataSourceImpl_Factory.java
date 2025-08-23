package com.expedia.communications.core.data.sources;

import com.expedia.communications.core.network.apollo.CommunicationCenterApolloClient;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ConversationsDataSourceImpl_Factory implements InterfaceC86007c<ConversationsDataSourceImpl> {
    private final InterfaceC83974a<CommunicationCenterApolloClient> apolloClientProvider;

    public ConversationsDataSourceImpl_Factory(InterfaceC83974a<CommunicationCenterApolloClient> interfaceC83974a) {
        this.apolloClientProvider = interfaceC83974a;
    }

    public static ConversationsDataSourceImpl_Factory create(InterfaceC83974a<CommunicationCenterApolloClient> interfaceC83974a) {
        return new ConversationsDataSourceImpl_Factory(interfaceC83974a);
    }

    public static ConversationsDataSourceImpl newInstance(CommunicationCenterApolloClient communicationCenterApolloClient) {
        return new ConversationsDataSourceImpl(communicationCenterApolloClient);
    }

    @Override // xt3.InterfaceC83974a
    public ConversationsDataSourceImpl get() {
        return newInstance(this.apolloClientProvider.get());
    }
}
