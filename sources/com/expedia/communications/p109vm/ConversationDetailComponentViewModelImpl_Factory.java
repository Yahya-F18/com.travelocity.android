package com.expedia.communications.p109vm;

import com.expedia.communications.domain.conversations.UpdateConversationStateUseCase;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ConversationDetailComponentViewModelImpl_Factory implements InterfaceC86007c<ConversationDetailComponentViewModelImpl> {
    private final InterfaceC83974a<UpdateConversationStateUseCase> updateConversationStateUseCaseProvider;

    public ConversationDetailComponentViewModelImpl_Factory(InterfaceC83974a<UpdateConversationStateUseCase> interfaceC83974a) {
        this.updateConversationStateUseCaseProvider = interfaceC83974a;
    }

    public static ConversationDetailComponentViewModelImpl_Factory create(InterfaceC83974a<UpdateConversationStateUseCase> interfaceC83974a) {
        return new ConversationDetailComponentViewModelImpl_Factory(interfaceC83974a);
    }

    public static ConversationDetailComponentViewModelImpl newInstance(UpdateConversationStateUseCase updateConversationStateUseCase) {
        return new ConversationDetailComponentViewModelImpl(updateConversationStateUseCase);
    }

    @Override // xt3.InterfaceC83974a
    public ConversationDetailComponentViewModelImpl get() {
        return newInstance(this.updateConversationStateUseCaseProvider.get());
    }
}
