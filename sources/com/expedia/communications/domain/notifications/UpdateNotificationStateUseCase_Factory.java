package com.expedia.communications.domain.notifications;

import com.expedia.communications.data.repository.NotificationsRepository;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class UpdateNotificationStateUseCase_Factory implements InterfaceC86007c<UpdateNotificationStateUseCase> {
    private final InterfaceC83974a<NotificationsRepository> notificationsRepositoryProvider;

    public UpdateNotificationStateUseCase_Factory(InterfaceC83974a<NotificationsRepository> interfaceC83974a) {
        this.notificationsRepositoryProvider = interfaceC83974a;
    }

    public static UpdateNotificationStateUseCase_Factory create(InterfaceC83974a<NotificationsRepository> interfaceC83974a) {
        return new UpdateNotificationStateUseCase_Factory(interfaceC83974a);
    }

    public static UpdateNotificationStateUseCase newInstance(NotificationsRepository notificationsRepository) {
        return new UpdateNotificationStateUseCase(notificationsRepository);
    }

    @Override // xt3.InterfaceC83974a
    public UpdateNotificationStateUseCase get() {
        return newInstance(this.notificationsRepositoryProvider.get());
    }
}
