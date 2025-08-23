package com.expedia.communications.data.repository;

import com.expedia.communications.core.data.sources.CommunicationsEntryPointDataSource;
import com.expedia.communications.core.data.sources.ConversationsDataSource;
import com.expedia.communications.core.data.sources.NotificationsDataSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CommunicationCenterQueryRepositoryImpl_Factory implements InterfaceC86007c<CommunicationCenterQueryRepositoryImpl> {
    private final InterfaceC83974a<ConversationsDataSource> conversationsDataSourceProvider;
    private final InterfaceC83974a<CommunicationsEntryPointDataSource> entryPointDataSourceProvider;
    private final InterfaceC83974a<NotificationsDataSource> notificationsDataSourceProvider;

    public CommunicationCenterQueryRepositoryImpl_Factory(InterfaceC83974a<NotificationsDataSource> interfaceC83974a, InterfaceC83974a<ConversationsDataSource> interfaceC83974a2, InterfaceC83974a<CommunicationsEntryPointDataSource> interfaceC83974a3) {
        this.notificationsDataSourceProvider = interfaceC83974a;
        this.conversationsDataSourceProvider = interfaceC83974a2;
        this.entryPointDataSourceProvider = interfaceC83974a3;
    }

    public static CommunicationCenterQueryRepositoryImpl_Factory create(InterfaceC83974a<NotificationsDataSource> interfaceC83974a, InterfaceC83974a<ConversationsDataSource> interfaceC83974a2, InterfaceC83974a<CommunicationsEntryPointDataSource> interfaceC83974a3) {
        return new CommunicationCenterQueryRepositoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static CommunicationCenterQueryRepositoryImpl newInstance(NotificationsDataSource notificationsDataSource, ConversationsDataSource conversationsDataSource, CommunicationsEntryPointDataSource communicationsEntryPointDataSource) {
        return new CommunicationCenterQueryRepositoryImpl(notificationsDataSource, conversationsDataSource, communicationsEntryPointDataSource);
    }

    @Override // xt3.InterfaceC83974a
    public CommunicationCenterQueryRepositoryImpl get() {
        return newInstance(this.notificationsDataSourceProvider.get(), this.conversationsDataSourceProvider.get(), this.entryPointDataSourceProvider.get());
    }
}
