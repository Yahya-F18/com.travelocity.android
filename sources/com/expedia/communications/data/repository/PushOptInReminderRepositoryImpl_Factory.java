package com.expedia.communications.data.repository;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class PushOptInReminderRepositoryImpl_Factory implements InterfaceC86007c<PushOptInReminderRepositoryImpl> {
    private final InterfaceC83974a<CommunicationCenterQueryRepository> queriesRepositoryProvider;

    public PushOptInReminderRepositoryImpl_Factory(InterfaceC83974a<CommunicationCenterQueryRepository> interfaceC83974a) {
        this.queriesRepositoryProvider = interfaceC83974a;
    }

    public static PushOptInReminderRepositoryImpl_Factory create(InterfaceC83974a<CommunicationCenterQueryRepository> interfaceC83974a) {
        return new PushOptInReminderRepositoryImpl_Factory(interfaceC83974a);
    }

    public static PushOptInReminderRepositoryImpl newInstance(CommunicationCenterQueryRepository communicationCenterQueryRepository) {
        return new PushOptInReminderRepositoryImpl(communicationCenterQueryRepository);
    }

    @Override // xt3.InterfaceC83974a
    public PushOptInReminderRepositoryImpl get() {
        return newInstance(this.queriesRepositoryProvider.get());
    }
}
