package com.expedia.communications.domain;

import com.expedia.communications.data.repository.NotificationsEmptyStateRepository;
import com.expedia.communications.data.repository.NotificationsRepository;
import com.expedia.communications.data.repository.PushOptInReminderRepository;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class GetCommunicationCenterDataUseCase_Factory implements InterfaceC86007c<GetCommunicationCenterDataUseCase> {
    private final InterfaceC83974a<NotificationsEmptyStateRepository> notificationsEmptyStateRepositoryProvider;
    private final InterfaceC83974a<NotificationsRepository> notificationsRepositoryProvider;
    private final InterfaceC83974a<PushOptInReminderRepository> pushOptInReminderRepositoryProvider;

    public GetCommunicationCenterDataUseCase_Factory(InterfaceC83974a<NotificationsRepository> interfaceC83974a, InterfaceC83974a<NotificationsEmptyStateRepository> interfaceC83974a2, InterfaceC83974a<PushOptInReminderRepository> interfaceC83974a3) {
        this.notificationsRepositoryProvider = interfaceC83974a;
        this.notificationsEmptyStateRepositoryProvider = interfaceC83974a2;
        this.pushOptInReminderRepositoryProvider = interfaceC83974a3;
    }

    public static GetCommunicationCenterDataUseCase_Factory create(InterfaceC83974a<NotificationsRepository> interfaceC83974a, InterfaceC83974a<NotificationsEmptyStateRepository> interfaceC83974a2, InterfaceC83974a<PushOptInReminderRepository> interfaceC83974a3) {
        return new GetCommunicationCenterDataUseCase_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static GetCommunicationCenterDataUseCase newInstance(NotificationsRepository notificationsRepository, NotificationsEmptyStateRepository notificationsEmptyStateRepository, PushOptInReminderRepository pushOptInReminderRepository) {
        return new GetCommunicationCenterDataUseCase(notificationsRepository, notificationsEmptyStateRepository, pushOptInReminderRepository);
    }

    @Override // xt3.InterfaceC83974a
    public GetCommunicationCenterDataUseCase get() {
        return newInstance(this.notificationsRepositoryProvider.get(), this.notificationsEmptyStateRepositoryProvider.get(), this.pushOptInReminderRepositoryProvider.get());
    }
}
