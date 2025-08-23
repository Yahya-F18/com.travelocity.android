package com.expedia.flights.fdo.p115di;

import com.expedia.flights.fdo.data.JourneySummaryDetailsRepositoryImpl;
import com.expedia.flights.fdo.domain.JourneySummaryDetailsRepository;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.fdo.di.JourneySummaryDetailsModule_FlightJourneySummaryRepositoryFactory */
/* loaded from: classes5.dex */
public final class C14458x82931e93 implements InterfaceC86007c<JourneySummaryDetailsRepository> {
    private final InterfaceC83974a<JourneySummaryDetailsRepositoryImpl> journeySummaryRepositoryImplProvider;
    private final JourneySummaryDetailsModule module;

    public C14458x82931e93(JourneySummaryDetailsModule journeySummaryDetailsModule, InterfaceC83974a<JourneySummaryDetailsRepositoryImpl> interfaceC83974a) {
        this.module = journeySummaryDetailsModule;
        this.journeySummaryRepositoryImplProvider = interfaceC83974a;
    }

    public static C14458x82931e93 create(JourneySummaryDetailsModule journeySummaryDetailsModule, InterfaceC83974a<JourneySummaryDetailsRepositoryImpl> interfaceC83974a) {
        return new C14458x82931e93(journeySummaryDetailsModule, interfaceC83974a);
    }

    public static JourneySummaryDetailsRepository flightJourneySummaryRepository(JourneySummaryDetailsModule journeySummaryDetailsModule, JourneySummaryDetailsRepositoryImpl journeySummaryDetailsRepositoryImpl) {
        return (JourneySummaryDetailsRepository) C86010f.m270122e(journeySummaryDetailsModule.flightJourneySummaryRepository(journeySummaryDetailsRepositoryImpl));
    }

    @Override // xt3.InterfaceC83974a
    public JourneySummaryDetailsRepository get() {
        return flightJourneySummaryRepository(this.module, this.journeySummaryRepositoryImplProvider.get());
    }
}
