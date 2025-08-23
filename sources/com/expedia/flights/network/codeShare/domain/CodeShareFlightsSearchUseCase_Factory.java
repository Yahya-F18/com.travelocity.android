package com.expedia.flights.network.codeShare.domain;

import com.expedia.flights.network.codeShare.CodeShareRepository;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CodeShareFlightsSearchUseCase_Factory implements InterfaceC86007c<CodeShareFlightsSearchUseCase> {
    private final InterfaceC83974a<CodeShareRepository> codeShareRepositoryProvider;
    private final InterfaceC83974a<AbstractC84087k0> ioCoroutineDispatcherProvider;

    public CodeShareFlightsSearchUseCase_Factory(InterfaceC83974a<AbstractC84087k0> interfaceC83974a, InterfaceC83974a<CodeShareRepository> interfaceC83974a2) {
        this.ioCoroutineDispatcherProvider = interfaceC83974a;
        this.codeShareRepositoryProvider = interfaceC83974a2;
    }

    public static CodeShareFlightsSearchUseCase_Factory create(InterfaceC83974a<AbstractC84087k0> interfaceC83974a, InterfaceC83974a<CodeShareRepository> interfaceC83974a2) {
        return new CodeShareFlightsSearchUseCase_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static CodeShareFlightsSearchUseCase newInstance(AbstractC84087k0 abstractC84087k0, CodeShareRepository codeShareRepository) {
        return new CodeShareFlightsSearchUseCase(abstractC84087k0, codeShareRepository);
    }

    @Override // xt3.InterfaceC83974a
    public CodeShareFlightsSearchUseCase get() {
        return newInstance(this.ioCoroutineDispatcherProvider.get(), this.codeShareRepositoryProvider.get());
    }
}
