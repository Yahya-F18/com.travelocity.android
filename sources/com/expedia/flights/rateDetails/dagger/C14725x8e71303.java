package com.expedia.flights.rateDetails.dagger;

import kotlin.Pair;
import vt3.C78332b;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.rateDetails.dagger.FlightsRateDetailsModule_ProvideExpandCollapseAmenitySubjectFactory */
/* loaded from: classes5.dex */
public final class C14725x8e71303 implements InterfaceC86007c<C78332b<Pair<Boolean, Integer>>> {
    private final FlightsRateDetailsModule module;

    public C14725x8e71303(FlightsRateDetailsModule flightsRateDetailsModule) {
        this.module = flightsRateDetailsModule;
    }

    public static C14725x8e71303 create(FlightsRateDetailsModule flightsRateDetailsModule) {
        return new C14725x8e71303(flightsRateDetailsModule);
    }

    public static C78332b<Pair<Boolean, Integer>> provideExpandCollapseAmenitySubject(FlightsRateDetailsModule flightsRateDetailsModule) {
        return (C78332b) C86010f.m270122e(flightsRateDetailsModule.provideExpandCollapseAmenitySubject());
    }

    @Override // xt3.InterfaceC83974a
    public C78332b<Pair<Boolean, Integer>> get() {
        return provideExpandCollapseAmenitySubject(this.module);
    }
}
