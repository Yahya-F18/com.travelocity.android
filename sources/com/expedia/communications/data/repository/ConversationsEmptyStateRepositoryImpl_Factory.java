package com.expedia.communications.data.repository;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ConversationsEmptyStateRepositoryImpl_Factory implements InterfaceC86007c<ConversationsEmptyStateRepositoryImpl> {
    private final InterfaceC83974a<CommunicationCenterQueryRepository> queriesRepositoryProvider;

    public ConversationsEmptyStateRepositoryImpl_Factory(InterfaceC83974a<CommunicationCenterQueryRepository> interfaceC83974a) {
        this.queriesRepositoryProvider = interfaceC83974a;
    }

    public static ConversationsEmptyStateRepositoryImpl_Factory create(InterfaceC83974a<CommunicationCenterQueryRepository> interfaceC83974a) {
        return new ConversationsEmptyStateRepositoryImpl_Factory(interfaceC83974a);
    }

    public static ConversationsEmptyStateRepositoryImpl newInstance(CommunicationCenterQueryRepository communicationCenterQueryRepository) {
        return new ConversationsEmptyStateRepositoryImpl(communicationCenterQueryRepository);
    }

    @Override // xt3.InterfaceC83974a
    public ConversationsEmptyStateRepositoryImpl get() {
        return newInstance(this.queriesRepositoryProvider.get());
    }
}
