package com.expedia.flights.fdo.p115di;

import q32.C61915b;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class JourneySummaryDetailsModule_FlightDetailFISMapperFactory implements InterfaceC86007c<C61915b> {
    private final JourneySummaryDetailsModule module;

    public JourneySummaryDetailsModule_FlightDetailFISMapperFactory(JourneySummaryDetailsModule journeySummaryDetailsModule) {
        this.module = journeySummaryDetailsModule;
    }

    public static JourneySummaryDetailsModule_FlightDetailFISMapperFactory create(JourneySummaryDetailsModule journeySummaryDetailsModule) {
        return new JourneySummaryDetailsModule_FlightDetailFISMapperFactory(journeySummaryDetailsModule);
    }

    public static C61915b flightDetailFISMapper(JourneySummaryDetailsModule journeySummaryDetailsModule) {
        return (C61915b) C86010f.m270122e(journeySummaryDetailsModule.flightDetailFISMapper());
    }

    @Override // xt3.InterfaceC83974a
    public C61915b get() {
        return flightDetailFISMapper(this.module);
    }
}
