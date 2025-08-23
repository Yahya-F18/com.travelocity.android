package com.expedia.communications.core.data.sources;

import com.expedia.communications.core.network.apollo.CommunicationCenterApolloClient;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class NotificationsDataSourceImpl_Factory implements InterfaceC86007c<NotificationsDataSourceImpl> {
    private final InterfaceC83974a<CommunicationCenterApolloClient> apolloClientProvider;

    public NotificationsDataSourceImpl_Factory(InterfaceC83974a<CommunicationCenterApolloClient> interfaceC83974a) {
        this.apolloClientProvider = interfaceC83974a;
    }

    public static NotificationsDataSourceImpl_Factory create(InterfaceC83974a<CommunicationCenterApolloClient> interfaceC83974a) {
        return new NotificationsDataSourceImpl_Factory(interfaceC83974a);
    }

    public static NotificationsDataSourceImpl newInstance(CommunicationCenterApolloClient communicationCenterApolloClient) {
        return new NotificationsDataSourceImpl(communicationCenterApolloClient);
    }

    @Override // xt3.InterfaceC83974a
    public NotificationsDataSourceImpl get() {
        return newInstance(this.apolloClientProvider.get());
    }
}
