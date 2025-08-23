package com.expedia.flights.results.dagger;

import com.expedia.flights.results.sponsoredContent.SponsoredContentContextMapper;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.results.dagger.FlightsResultModule_ProvideSponsoredContentContextMapper$flights_releaseFactory */
/* loaded from: classes5.dex */
public final class C14888xf075bd01 implements InterfaceC86007c<SponsoredContentContextMapper> {
    private final FlightsResultModule module;

    public C14888xf075bd01(FlightsResultModule flightsResultModule) {
        this.module = flightsResultModule;
    }

    public static C14888xf075bd01 create(FlightsResultModule flightsResultModule) {
        return new C14888xf075bd01(flightsResultModule);
    }

    public static SponsoredContentContextMapper provideSponsoredContentContextMapper$flights_release(FlightsResultModule flightsResultModule) {
        return (SponsoredContentContextMapper) C86010f.m270122e(flightsResultModule.provideSponsoredContentContextMapper$flights_release());
    }

    @Override // xt3.InterfaceC83974a
    public SponsoredContentContextMapper get() {
        return provideSponsoredContentContextMapper$flights_release(this.module);
    }
}
