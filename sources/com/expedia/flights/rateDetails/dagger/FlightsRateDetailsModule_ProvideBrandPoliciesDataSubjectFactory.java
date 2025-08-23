package com.expedia.flights.rateDetails.dagger;

import com.expedia.flights.rateDetails.brandPolicies.BrandPoliciesData;
import vt3.C78332b;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsRateDetailsModule_ProvideBrandPoliciesDataSubjectFactory implements InterfaceC86007c<C78332b<BrandPoliciesData>> {
    private final FlightsRateDetailsModule module;

    public FlightsRateDetailsModule_ProvideBrandPoliciesDataSubjectFactory(FlightsRateDetailsModule flightsRateDetailsModule) {
        this.module = flightsRateDetailsModule;
    }

    public static FlightsRateDetailsModule_ProvideBrandPoliciesDataSubjectFactory create(FlightsRateDetailsModule flightsRateDetailsModule) {
        return new FlightsRateDetailsModule_ProvideBrandPoliciesDataSubjectFactory(flightsRateDetailsModule);
    }

    public static C78332b<BrandPoliciesData> provideBrandPoliciesDataSubject(FlightsRateDetailsModule flightsRateDetailsModule) {
        return (C78332b) C86010f.m270122e(flightsRateDetailsModule.provideBrandPoliciesDataSubject());
    }

    @Override // xt3.InterfaceC83974a
    public C78332b<BrandPoliciesData> get() {
        return provideBrandPoliciesDataSubject(this.module);
    }
}
