package com.expedia.communications.activity;

import com.expedia.bookings.notification.util.CommunicationCenterConversationActionHandler;
import com.expedia.communications.domain.CreateOrResumeConversationUseCase;
import com.expedia.communications.inbox.CommunicationCenterBucketingUtil;
import com.expedia.communications.tracking.CommunicationCenterTracking;
import com.expedia.communications.util.CommunicationCenterAppContextSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ConversationViewModelImpl_Factory implements InterfaceC86007c<ConversationViewModelImpl> {
    private final InterfaceC83974a<CommunicationCenterAppContextSource> appContextSourceProvider;
    private final InterfaceC83974a<CommunicationCenterBucketingUtil> bucketingUtilProvider;
    private final InterfaceC83974a<CommunicationCenterConversationActionHandler> conversationActionHandlerImplProvider;
    private final InterfaceC83974a<CreateOrResumeConversationUseCase> createOrResumeConversationUseCaseProvider;
    private final InterfaceC83974a<CommunicationCenterTracking> trackingProvider;

    public ConversationViewModelImpl_Factory(InterfaceC83974a<CommunicationCenterTracking> interfaceC83974a, InterfaceC83974a<CreateOrResumeConversationUseCase> interfaceC83974a2, InterfaceC83974a<CommunicationCenterBucketingUtil> interfaceC83974a3, InterfaceC83974a<CommunicationCenterConversationActionHandler> interfaceC83974a4, InterfaceC83974a<CommunicationCenterAppContextSource> interfaceC83974a5) {
        this.trackingProvider = interfaceC83974a;
        this.createOrResumeConversationUseCaseProvider = interfaceC83974a2;
        this.bucketingUtilProvider = interfaceC83974a3;
        this.conversationActionHandlerImplProvider = interfaceC83974a4;
        this.appContextSourceProvider = interfaceC83974a5;
    }

    public static ConversationViewModelImpl_Factory create(InterfaceC83974a<CommunicationCenterTracking> interfaceC83974a, InterfaceC83974a<CreateOrResumeConversationUseCase> interfaceC83974a2, InterfaceC83974a<CommunicationCenterBucketingUtil> interfaceC83974a3, InterfaceC83974a<CommunicationCenterConversationActionHandler> interfaceC83974a4, InterfaceC83974a<CommunicationCenterAppContextSource> interfaceC83974a5) {
        return new ConversationViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static ConversationViewModelImpl newInstance(CommunicationCenterTracking communicationCenterTracking, CreateOrResumeConversationUseCase createOrResumeConversationUseCase, CommunicationCenterBucketingUtil communicationCenterBucketingUtil, CommunicationCenterConversationActionHandler communicationCenterConversationActionHandler, CommunicationCenterAppContextSource communicationCenterAppContextSource) {
        return new ConversationViewModelImpl(communicationCenterTracking, createOrResumeConversationUseCase, communicationCenterBucketingUtil, communicationCenterConversationActionHandler, communicationCenterAppContextSource);
    }

    @Override // xt3.InterfaceC83974a
    public ConversationViewModelImpl get() {
        return newInstance(this.trackingProvider.get(), this.createOrResumeConversationUseCaseProvider.get(), this.bucketingUtilProvider.get(), this.conversationActionHandlerImplProvider.get(), this.appContextSourceProvider.get());
    }
}
