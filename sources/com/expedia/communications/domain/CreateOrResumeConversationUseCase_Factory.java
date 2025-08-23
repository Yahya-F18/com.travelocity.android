package com.expedia.communications.domain;

import com.expedia.communications.data.repository.ConversationsRepository;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CreateOrResumeConversationUseCase_Factory implements InterfaceC86007c<CreateOrResumeConversationUseCase> {
    private final InterfaceC83974a<ConversationsRepository> conversationsRepositoryProvider;

    public CreateOrResumeConversationUseCase_Factory(InterfaceC83974a<ConversationsRepository> interfaceC83974a) {
        this.conversationsRepositoryProvider = interfaceC83974a;
    }

    public static CreateOrResumeConversationUseCase_Factory create(InterfaceC83974a<ConversationsRepository> interfaceC83974a) {
        return new CreateOrResumeConversationUseCase_Factory(interfaceC83974a);
    }

    public static CreateOrResumeConversationUseCase newInstance(ConversationsRepository conversationsRepository) {
        return new CreateOrResumeConversationUseCase(conversationsRepository);
    }

    @Override // xt3.InterfaceC83974a
    public CreateOrResumeConversationUseCase get() {
        return newInstance(this.conversationsRepositoryProvider.get());
    }
}
