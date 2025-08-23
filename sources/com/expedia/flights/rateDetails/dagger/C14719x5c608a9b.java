package com.expedia.flights.rateDetails.dagger;

import java.util.List;
import p415lq.FlightsPlacard;
import vt3.C78332b;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.rateDetails.dagger.FlightsRateDetailsCommonModule_ProvideMessagingCardResponseSubjectFactory */
/* loaded from: classes5.dex */
public final class C14719x5c608a9b implements InterfaceC86007c<C78332b<List<FlightsPlacard>>> {
    private final FlightsRateDetailsCommonModule module;

    public C14719x5c608a9b(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule) {
        this.module = flightsRateDetailsCommonModule;
    }

    public static C14719x5c608a9b create(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule) {
        return new C14719x5c608a9b(flightsRateDetailsCommonModule);
    }

    public static C78332b<List<FlightsPlacard>> provideMessagingCardResponseSubject(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule) {
        return (C78332b) C86010f.m270122e(flightsRateDetailsCommonModule.provideMessagingCardResponseSubject());
    }

    @Override // xt3.InterfaceC83974a
    public C78332b<List<FlightsPlacard>> get() {
        return provideMessagingCardResponseSubject(this.module);
    }
}
