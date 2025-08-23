package com.expedia.communications.domain;

import com.expedia.communications.data.repository.ConversationsRepository;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class GetConversationByIdUseCase_Factory implements InterfaceC86007c<GetConversationByIdUseCase> {
    private final InterfaceC83974a<ConversationsRepository> conversationsRepositoryProvider;

    public GetConversationByIdUseCase_Factory(InterfaceC83974a<ConversationsRepository> interfaceC83974a) {
        this.conversationsRepositoryProvider = interfaceC83974a;
    }

    public static GetConversationByIdUseCase_Factory create(InterfaceC83974a<ConversationsRepository> interfaceC83974a) {
        return new GetConversationByIdUseCase_Factory(interfaceC83974a);
    }

    public static GetConversationByIdUseCase newInstance(ConversationsRepository conversationsRepository) {
        return new GetConversationByIdUseCase(conversationsRepository);
    }

    @Override // xt3.InterfaceC83974a
    public GetConversationByIdUseCase get() {
        return newInstance(this.conversationsRepositoryProvider.get());
    }
}
