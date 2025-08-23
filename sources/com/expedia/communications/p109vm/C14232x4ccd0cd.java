package com.expedia.communications.p109vm;

import com.expedia.bookings.notification.util.CommunicationCenterConversationActionHandler;
import com.expedia.communications.domain.GetConversationByIdUseCase;
import com.expedia.communications.domain.conversations.UpdateConversationStateUseCase;
import com.expedia.communications.p109vm.DeeplinkConversationDetailViewModelImpl;
import com.expedia.communications.util.CommunicationCenterAppContextSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.communications.vm.DeeplinkConversationDetailViewModelImpl_Companion_Factory_Factory */
/* loaded from: classes5.dex */
public final class C14232x4ccd0cd implements InterfaceC86007c<DeeplinkConversationDetailViewModelImpl.Companion.Factory> {
    private final InterfaceC83974a<CommunicationCenterAppContextSource> communicationCenterAppContextSourceProvider;
    private final InterfaceC83974a<CommunicationCenterConversationActionHandler> conversationActionHandlerProvider;
    private final InterfaceC83974a<GetConversationByIdUseCase> getConversationByIdUseCaseProvider;
    private final InterfaceC83974a<UpdateConversationStateUseCase> updateConversationStateUseCaseProvider;

    public C14232x4ccd0cd(InterfaceC83974a<UpdateConversationStateUseCase> interfaceC83974a, InterfaceC83974a<CommunicationCenterConversationActionHandler> interfaceC83974a2, InterfaceC83974a<CommunicationCenterAppContextSource> interfaceC83974a3, InterfaceC83974a<GetConversationByIdUseCase> interfaceC83974a4) {
        this.updateConversationStateUseCaseProvider = interfaceC83974a;
        this.conversationActionHandlerProvider = interfaceC83974a2;
        this.communicationCenterAppContextSourceProvider = interfaceC83974a3;
        this.getConversationByIdUseCaseProvider = interfaceC83974a4;
    }

    public static C14232x4ccd0cd create(InterfaceC83974a<UpdateConversationStateUseCase> interfaceC83974a, InterfaceC83974a<CommunicationCenterConversationActionHandler> interfaceC83974a2, InterfaceC83974a<CommunicationCenterAppContextSource> interfaceC83974a3, InterfaceC83974a<GetConversationByIdUseCase> interfaceC83974a4) {
        return new C14232x4ccd0cd(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static DeeplinkConversationDetailViewModelImpl.Companion.Factory newInstance(UpdateConversationStateUseCase updateConversationStateUseCase, CommunicationCenterConversationActionHandler communicationCenterConversationActionHandler, CommunicationCenterAppContextSource communicationCenterAppContextSource, GetConversationByIdUseCase getConversationByIdUseCase) {
        return new DeeplinkConversationDetailViewModelImpl.Companion.Factory(updateConversationStateUseCase, communicationCenterConversationActionHandler, communicationCenterAppContextSource, getConversationByIdUseCase);
    }

    @Override // xt3.InterfaceC83974a
    public DeeplinkConversationDetailViewModelImpl.Companion.Factory get() {
        return newInstance(this.updateConversationStateUseCaseProvider.get(), this.conversationActionHandlerProvider.get(), this.communicationCenterAppContextSourceProvider.get(), this.getConversationByIdUseCaseProvider.get());
    }
}
