package com.expedia.communications.domain;

import com.expedia.communications.data.repository.ConversationsEmptyStateRepository;
import com.expedia.communications.data.repository.ConversationsRepository;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class GetCommunicationCenterConversationsDataUseCase_Factory implements InterfaceC86007c<GetCommunicationCenterConversationsDataUseCase> {
    private final InterfaceC83974a<ConversationsRepository> conversationsRepositoryProvider;
    private final InterfaceC83974a<ConversationsEmptyStateRepository> emptyStateRepositoryProvider;

    public GetCommunicationCenterConversationsDataUseCase_Factory(InterfaceC83974a<ConversationsRepository> interfaceC83974a, InterfaceC83974a<ConversationsEmptyStateRepository> interfaceC83974a2) {
        this.conversationsRepositoryProvider = interfaceC83974a;
        this.emptyStateRepositoryProvider = interfaceC83974a2;
    }

    public static GetCommunicationCenterConversationsDataUseCase_Factory create(InterfaceC83974a<ConversationsRepository> interfaceC83974a, InterfaceC83974a<ConversationsEmptyStateRepository> interfaceC83974a2) {
        return new GetCommunicationCenterConversationsDataUseCase_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static GetCommunicationCenterConversationsDataUseCase newInstance(ConversationsRepository conversationsRepository, ConversationsEmptyStateRepository conversationsEmptyStateRepository) {
        return new GetCommunicationCenterConversationsDataUseCase(conversationsRepository, conversationsEmptyStateRepository);
    }

    @Override // xt3.InterfaceC83974a
    public GetCommunicationCenterConversationsDataUseCase get() {
        return newInstance(this.conversationsRepositoryProvider.get(), this.emptyStateRepositoryProvider.get());
    }
}
