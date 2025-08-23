package com.expedia.flights.fdo.domain;

import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class JourneySummaryDetailUseCase_Factory implements InterfaceC86007c<JourneySummaryDetailUseCase> {
    private final InterfaceC83974a<AbstractC84087k0> dispatcherProvider;
    private final InterfaceC83974a<JourneySummaryDetailsRepository> journeySummaryDetailsRepositoryProvider;

    public JourneySummaryDetailUseCase_Factory(InterfaceC83974a<JourneySummaryDetailsRepository> interfaceC83974a, InterfaceC83974a<AbstractC84087k0> interfaceC83974a2) {
        this.journeySummaryDetailsRepositoryProvider = interfaceC83974a;
        this.dispatcherProvider = interfaceC83974a2;
    }

    public static JourneySummaryDetailUseCase_Factory create(InterfaceC83974a<JourneySummaryDetailsRepository> interfaceC83974a, InterfaceC83974a<AbstractC84087k0> interfaceC83974a2) {
        return new JourneySummaryDetailUseCase_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static JourneySummaryDetailUseCase newInstance(JourneySummaryDetailsRepository journeySummaryDetailsRepository, AbstractC84087k0 abstractC84087k0) {
        return new JourneySummaryDetailUseCase(journeySummaryDetailsRepository, abstractC84087k0);
    }

    @Override // xt3.InterfaceC83974a
    public JourneySummaryDetailUseCase get() {
        return newInstance(this.journeySummaryDetailsRepositoryProvider.get(), this.dispatcherProvider.get());
    }
}
