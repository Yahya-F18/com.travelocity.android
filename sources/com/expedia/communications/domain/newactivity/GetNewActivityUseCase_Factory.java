package com.expedia.communications.domain.newactivity;

import com.expedia.communications.data.repository.CommunicationNewActivityRepository;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class GetNewActivityUseCase_Factory implements InterfaceC86007c<GetNewActivityUseCase> {
    private final InterfaceC83974a<CommunicationNewActivityRepository> newActivityRepositoryProvider;

    public GetNewActivityUseCase_Factory(InterfaceC83974a<CommunicationNewActivityRepository> interfaceC83974a) {
        this.newActivityRepositoryProvider = interfaceC83974a;
    }

    public static GetNewActivityUseCase_Factory create(InterfaceC83974a<CommunicationNewActivityRepository> interfaceC83974a) {
        return new GetNewActivityUseCase_Factory(interfaceC83974a);
    }

    public static GetNewActivityUseCase newInstance(CommunicationNewActivityRepository communicationNewActivityRepository) {
        return new GetNewActivityUseCase(communicationNewActivityRepository);
    }

    @Override // xt3.InterfaceC83974a
    public GetNewActivityUseCase get() {
        return newInstance(this.newActivityRepositoryProvider.get());
    }
}
