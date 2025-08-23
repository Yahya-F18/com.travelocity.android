package com.expedia.communications.data.repository;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class NotificationsEmptyStateRepositoryImpl_Factory implements InterfaceC86007c<NotificationsEmptyStateRepositoryImpl> {
    private final InterfaceC83974a<CommunicationCenterQueryRepository> queriesRepositoryProvider;

    public NotificationsEmptyStateRepositoryImpl_Factory(InterfaceC83974a<CommunicationCenterQueryRepository> interfaceC83974a) {
        this.queriesRepositoryProvider = interfaceC83974a;
    }

    public static NotificationsEmptyStateRepositoryImpl_Factory create(InterfaceC83974a<CommunicationCenterQueryRepository> interfaceC83974a) {
        return new NotificationsEmptyStateRepositoryImpl_Factory(interfaceC83974a);
    }

    public static NotificationsEmptyStateRepositoryImpl newInstance(CommunicationCenterQueryRepository communicationCenterQueryRepository) {
        return new NotificationsEmptyStateRepositoryImpl(communicationCenterQueryRepository);
    }

    @Override // xt3.InterfaceC83974a
    public NotificationsEmptyStateRepositoryImpl get() {
        return newInstance(this.queriesRepositoryProvider.get());
    }
}
