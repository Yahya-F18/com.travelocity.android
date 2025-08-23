package com.expedia.flights.rateDetails.dagger;

import com.expedia.flights.network.data.FlightDetailsCard;
import java.util.List;
import vt3.C78332b;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.rateDetails.dagger.FlightsRateDetailsCommonModule_ProvideFlightsDetailsCardResponseSubjectFactory */
/* loaded from: classes5.dex */
public final class C14716x7d146ec6 implements InterfaceC86007c<C78332b<List<FlightDetailsCard>>> {
    private final FlightsRateDetailsCommonModule module;

    public C14716x7d146ec6(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule) {
        this.module = flightsRateDetailsCommonModule;
    }

    public static C14716x7d146ec6 create(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule) {
        return new C14716x7d146ec6(flightsRateDetailsCommonModule);
    }

    public static C78332b<List<FlightDetailsCard>> provideFlightsDetailsCardResponseSubject(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule) {
        return (C78332b) C86010f.m270122e(flightsRateDetailsCommonModule.provideFlightsDetailsCardResponseSubject());
    }

    @Override // xt3.InterfaceC83974a
    public C78332b<List<FlightDetailsCard>> get() {
        return provideFlightsDetailsCardResponseSubject(this.module);
    }
}
