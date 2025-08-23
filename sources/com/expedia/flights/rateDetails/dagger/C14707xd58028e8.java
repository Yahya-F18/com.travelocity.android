package com.expedia.flights.rateDetails.dagger;

import p714wr.FlightsStandardFareSelectedJourneyDetails;
import vt3.C78331a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.rateDetails.dagger.FlightsRateDetailsCommonModule_ProvideChangeFlightDialogDataSubjectFactory */
/* loaded from: classes5.dex */
public final class C14707xd58028e8 implements InterfaceC86007c<C78331a<FlightsStandardFareSelectedJourneyDetails.ChangeFlightDialog>> {
    private final FlightsRateDetailsCommonModule module;

    public C14707xd58028e8(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule) {
        this.module = flightsRateDetailsCommonModule;
    }

    public static C14707xd58028e8 create(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule) {
        return new C14707xd58028e8(flightsRateDetailsCommonModule);
    }

    public static C78331a<FlightsStandardFareSelectedJourneyDetails.ChangeFlightDialog> provideChangeFlightDialogDataSubject(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule) {
        return (C78331a) C86010f.m270122e(flightsRateDetailsCommonModule.provideChangeFlightDialogDataSubject());
    }

    @Override // xt3.InterfaceC83974a
    public C78331a<FlightsStandardFareSelectedJourneyDetails.ChangeFlightDialog> get() {
        return provideChangeFlightDialogDataSubject(this.module);
    }
}
