package com.expedia.communications.p109vm;

import com.expedia.bookings.notification.util.CommunicationCenterConversationActionHandler;
import com.expedia.communications.domain.conversations.UpdateConversationStateUseCase;
import com.expedia.communications.inbox.CommunicationCenterBucketingUtil;
import com.expedia.communications.p109vm.NormalConversationDetailViewModelImpl;
import com.expedia.communications.util.CommunicationCenterAppContextSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class NormalConversationDetailViewModelImpl_Companion_Factory_Factory implements InterfaceC86007c<NormalConversationDetailViewModelImpl.Companion.Factory> {
    private final InterfaceC83974a<CommunicationCenterAppContextSource> appContextSourceProvider;
    private final InterfaceC83974a<CommunicationCenterBucketingUtil> bucketingUtilProvider;
    private final InterfaceC83974a<CommunicationCenterConversationActionHandler> conversationDetailActionHandlerProvider;
    private final InterfaceC83974a<UpdateConversationStateUseCase> updateConversationStateUseCaseProvider;

    public NormalConversationDetailViewModelImpl_Companion_Factory_Factory(InterfaceC83974a<UpdateConversationStateUseCase> interfaceC83974a, InterfaceC83974a<CommunicationCenterConversationActionHandler> interfaceC83974a2, InterfaceC83974a<CommunicationCenterAppContextSource> interfaceC83974a3, InterfaceC83974a<CommunicationCenterBucketingUtil> interfaceC83974a4) {
        this.updateConversationStateUseCaseProvider = interfaceC83974a;
        this.conversationDetailActionHandlerProvider = interfaceC83974a2;
        this.appContextSourceProvider = interfaceC83974a3;
        this.bucketingUtilProvider = interfaceC83974a4;
    }

    public static NormalConversationDetailViewModelImpl_Companion_Factory_Factory create(InterfaceC83974a<UpdateConversationStateUseCase> interfaceC83974a, InterfaceC83974a<CommunicationCenterConversationActionHandler> interfaceC83974a2, InterfaceC83974a<CommunicationCenterAppContextSource> interfaceC83974a3, InterfaceC83974a<CommunicationCenterBucketingUtil> interfaceC83974a4) {
        return new NormalConversationDetailViewModelImpl_Companion_Factory_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static NormalConversationDetailViewModelImpl.Companion.Factory newInstance(UpdateConversationStateUseCase updateConversationStateUseCase, CommunicationCenterConversationActionHandler communicationCenterConversationActionHandler, CommunicationCenterAppContextSource communicationCenterAppContextSource, CommunicationCenterBucketingUtil communicationCenterBucketingUtil) {
        return new NormalConversationDetailViewModelImpl.Companion.Factory(updateConversationStateUseCase, communicationCenterConversationActionHandler, communicationCenterAppContextSource, communicationCenterBucketingUtil);
    }

    @Override // xt3.InterfaceC83974a
    public NormalConversationDetailViewModelImpl.Companion.Factory get() {
        return newInstance(this.updateConversationStateUseCaseProvider.get(), this.conversationDetailActionHandlerProvider.get(), this.appContextSourceProvider.get(), this.bucketingUtilProvider.get());
    }
}
