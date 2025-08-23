package com.expedia.communications.data.repository;

import com.expedia.communications.core.data.sources.NotificationsDataSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class NotificationsRepositoryImpl_Factory implements InterfaceC86007c<NotificationsRepositoryImpl> {
    private final InterfaceC83974a<NotificationsDataSource> notificationsDataSourceProvider;
    private final InterfaceC83974a<CommunicationCenterQueryRepository> queriesRepositoryProvider;

    public NotificationsRepositoryImpl_Factory(InterfaceC83974a<NotificationsDataSource> interfaceC83974a, InterfaceC83974a<CommunicationCenterQueryRepository> interfaceC83974a2) {
        this.notificationsDataSourceProvider = interfaceC83974a;
        this.queriesRepositoryProvider = interfaceC83974a2;
    }

    public static NotificationsRepositoryImpl_Factory create(InterfaceC83974a<NotificationsDataSource> interfaceC83974a, InterfaceC83974a<CommunicationCenterQueryRepository> interfaceC83974a2) {
        return new NotificationsRepositoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static NotificationsRepositoryImpl newInstance(NotificationsDataSource notificationsDataSource, CommunicationCenterQueryRepository communicationCenterQueryRepository) {
        return new NotificationsRepositoryImpl(notificationsDataSource, communicationCenterQueryRepository);
    }

    @Override // xt3.InterfaceC83974a
    public NotificationsRepositoryImpl get() {
        return newInstance(this.notificationsDataSourceProvider.get(), this.queriesRepositoryProvider.get());
    }
}
