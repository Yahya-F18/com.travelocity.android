package com.expedia.communications.data.repository;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CommunicationNewActivityRepositoryImpl_Factory implements InterfaceC86007c<CommunicationNewActivityRepositoryImpl> {
    private final InterfaceC83974a<CommunicationCenterQueryRepository> queriesRepositoryProvider;

    public CommunicationNewActivityRepositoryImpl_Factory(InterfaceC83974a<CommunicationCenterQueryRepository> interfaceC83974a) {
        this.queriesRepositoryProvider = interfaceC83974a;
    }

    public static CommunicationNewActivityRepositoryImpl_Factory create(InterfaceC83974a<CommunicationCenterQueryRepository> interfaceC83974a) {
        return new CommunicationNewActivityRepositoryImpl_Factory(interfaceC83974a);
    }

    public static CommunicationNewActivityRepositoryImpl newInstance(CommunicationCenterQueryRepository communicationCenterQueryRepository) {
        return new CommunicationNewActivityRepositoryImpl(communicationCenterQueryRepository);
    }

    @Override // xt3.InterfaceC83974a
    public CommunicationNewActivityRepositoryImpl get() {
        return newInstance(this.queriesRepositoryProvider.get());
    }
}
