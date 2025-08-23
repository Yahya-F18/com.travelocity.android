package com.expedia.communications.domain;

import com.expedia.communications.data.repository.ConversationsRepository;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CreateConversationTripInvitationUseCase_Factory implements InterfaceC86007c<CreateConversationTripInvitationUseCase> {
    private final InterfaceC83974a<ConversationsRepository> conversationsRepositoryProvider;

    public CreateConversationTripInvitationUseCase_Factory(InterfaceC83974a<ConversationsRepository> interfaceC83974a) {
        this.conversationsRepositoryProvider = interfaceC83974a;
    }

    public static CreateConversationTripInvitationUseCase_Factory create(InterfaceC83974a<ConversationsRepository> interfaceC83974a) {
        return new CreateConversationTripInvitationUseCase_Factory(interfaceC83974a);
    }

    public static CreateConversationTripInvitationUseCase newInstance(ConversationsRepository conversationsRepository) {
        return new CreateConversationTripInvitationUseCase(conversationsRepository);
    }

    @Override // xt3.InterfaceC83974a
    public CreateConversationTripInvitationUseCase get() {
        return newInstance(this.conversationsRepositoryProvider.get());
    }
}
