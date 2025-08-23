package com.expedia.communications.p109vm;

import com.expedia.bookings.notification.util.CommunicationCenterConversationActionHandler;
import com.expedia.communications.domain.CreateOrResumeConversationUseCase;
import com.expedia.communications.domain.GetConversationByIdUseCase;
import com.expedia.communications.domain.conversations.UpdateConversationStateUseCase;
import com.expedia.communications.inbox.CommunicationCenterBucketingUtil;
import com.expedia.communications.tracking.CommunicationCenterTracking;
import com.expedia.communications.util.CommunicationCenterAppContextSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FullTakeoverConversationDetailViewModelImpl_Factory implements InterfaceC86007c<FullTakeoverConversationDetailViewModelImpl> {
    private final InterfaceC83974a<CommunicationCenterAppContextSource> appContextSourceProvider;
    private final InterfaceC83974a<CommunicationCenterBucketingUtil> bucketingUtilProvider;
    private final InterfaceC83974a<CommunicationCenterConversationActionHandler> conversationDetailActionHandlerProvider;
    private final InterfaceC83974a<CreateOrResumeConversationUseCase> createOrResumeConversationUseCaseProvider;
    private final InterfaceC83974a<GetConversationByIdUseCase> getConversationByIdUseCaseProvider;
    private final InterfaceC83974a<CommunicationCenterTracking> trackingProvider;
    private final InterfaceC83974a<UpdateConversationStateUseCase> updateConversationStateUseCaseProvider;

    public FullTakeoverConversationDetailViewModelImpl_Factory(InterfaceC83974a<UpdateConversationStateUseCase> interfaceC83974a, InterfaceC83974a<CommunicationCenterConversationActionHandler> interfaceC83974a2, InterfaceC83974a<CommunicationCenterAppContextSource> interfaceC83974a3, InterfaceC83974a<CommunicationCenterTracking> interfaceC83974a4, InterfaceC83974a<CreateOrResumeConversationUseCase> interfaceC83974a5, InterfaceC83974a<GetConversationByIdUseCase> interfaceC83974a6, InterfaceC83974a<CommunicationCenterBucketingUtil> interfaceC83974a7) {
        this.updateConversationStateUseCaseProvider = interfaceC83974a;
        this.conversationDetailActionHandlerProvider = interfaceC83974a2;
        this.appContextSourceProvider = interfaceC83974a3;
        this.trackingProvider = interfaceC83974a4;
        this.createOrResumeConversationUseCaseProvider = interfaceC83974a5;
        this.getConversationByIdUseCaseProvider = interfaceC83974a6;
        this.bucketingUtilProvider = interfaceC83974a7;
    }

    public static FullTakeoverConversationDetailViewModelImpl_Factory create(InterfaceC83974a<UpdateConversationStateUseCase> interfaceC83974a, InterfaceC83974a<CommunicationCenterConversationActionHandler> interfaceC83974a2, InterfaceC83974a<CommunicationCenterAppContextSource> interfaceC83974a3, InterfaceC83974a<CommunicationCenterTracking> interfaceC83974a4, InterfaceC83974a<CreateOrResumeConversationUseCase> interfaceC83974a5, InterfaceC83974a<GetConversationByIdUseCase> interfaceC83974a6, InterfaceC83974a<CommunicationCenterBucketingUtil> interfaceC83974a7) {
        return new FullTakeoverConversationDetailViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7);
    }

    public static FullTakeoverConversationDetailViewModelImpl newInstance(UpdateConversationStateUseCase updateConversationStateUseCase, CommunicationCenterConversationActionHandler communicationCenterConversationActionHandler, CommunicationCenterAppContextSource communicationCenterAppContextSource, CommunicationCenterTracking communicationCenterTracking, CreateOrResumeConversationUseCase createOrResumeConversationUseCase, GetConversationByIdUseCase getConversationByIdUseCase, CommunicationCenterBucketingUtil communicationCenterBucketingUtil) {
        return new FullTakeoverConversationDetailViewModelImpl(updateConversationStateUseCase, communicationCenterConversationActionHandler, communicationCenterAppContextSource, communicationCenterTracking, createOrResumeConversationUseCase, getConversationByIdUseCase, communicationCenterBucketingUtil);
    }

    @Override // xt3.InterfaceC83974a
    public FullTakeoverConversationDetailViewModelImpl get() {
        return newInstance(this.updateConversationStateUseCaseProvider.get(), this.conversationDetailActionHandlerProvider.get(), this.appContextSourceProvider.get(), this.trackingProvider.get(), this.createOrResumeConversationUseCaseProvider.get(), this.getConversationByIdUseCaseProvider.get(), this.bucketingUtilProvider.get());
    }
}
