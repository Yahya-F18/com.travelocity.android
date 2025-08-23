package com.expedia.communications.data.repository;

import com.expedia.communications.core.data.sources.ConversationsDataSource;
import com.expedia.communications.inbox.CommunicationCenterBucketingUtil;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ConversationsRepositoryImpl_Factory implements InterfaceC86007c<ConversationsRepositoryImpl> {
    private final InterfaceC83974a<CommunicationCenterBucketingUtil> bucketingUtilProvider;
    private final InterfaceC83974a<ConversationsDataSource> conversationsDataSourceProvider;
    private final InterfaceC83974a<CommunicationCenterQueryRepository> queriesRepositoryProvider;

    public ConversationsRepositoryImpl_Factory(InterfaceC83974a<ConversationsDataSource> interfaceC83974a, InterfaceC83974a<CommunicationCenterQueryRepository> interfaceC83974a2, InterfaceC83974a<CommunicationCenterBucketingUtil> interfaceC83974a3) {
        this.conversationsDataSourceProvider = interfaceC83974a;
        this.queriesRepositoryProvider = interfaceC83974a2;
        this.bucketingUtilProvider = interfaceC83974a3;
    }

    public static ConversationsRepositoryImpl_Factory create(InterfaceC83974a<ConversationsDataSource> interfaceC83974a, InterfaceC83974a<CommunicationCenterQueryRepository> interfaceC83974a2, InterfaceC83974a<CommunicationCenterBucketingUtil> interfaceC83974a3) {
        return new ConversationsRepositoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static ConversationsRepositoryImpl newInstance(ConversationsDataSource conversationsDataSource, CommunicationCenterQueryRepository communicationCenterQueryRepository, CommunicationCenterBucketingUtil communicationCenterBucketingUtil) {
        return new ConversationsRepositoryImpl(conversationsDataSource, communicationCenterQueryRepository, communicationCenterBucketingUtil);
    }

    @Override // xt3.InterfaceC83974a
    public ConversationsRepositoryImpl get() {
        return newInstance(this.conversationsDataSourceProvider.get(), this.queriesRepositoryProvider.get(), this.bucketingUtilProvider.get());
    }
}
