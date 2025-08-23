package com.expedia.communications.domain.conversations;

import com.expedia.communications.data.repository.ConversationsRepository;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class UpdateConversationStateUseCase_Factory implements InterfaceC86007c<UpdateConversationStateUseCase> {
    private final InterfaceC83974a<ConversationsRepository> conversationsRepositoryProvider;

    public UpdateConversationStateUseCase_Factory(InterfaceC83974a<ConversationsRepository> interfaceC83974a) {
        this.conversationsRepositoryProvider = interfaceC83974a;
    }

    public static UpdateConversationStateUseCase_Factory create(InterfaceC83974a<ConversationsRepository> interfaceC83974a) {
        return new UpdateConversationStateUseCase_Factory(interfaceC83974a);
    }

    public static UpdateConversationStateUseCase newInstance(ConversationsRepository conversationsRepository) {
        return new UpdateConversationStateUseCase(conversationsRepository);
    }

    @Override // xt3.InterfaceC83974a
    public UpdateConversationStateUseCase get() {
        return newInstance(this.conversationsRepositoryProvider.get());
    }
}
