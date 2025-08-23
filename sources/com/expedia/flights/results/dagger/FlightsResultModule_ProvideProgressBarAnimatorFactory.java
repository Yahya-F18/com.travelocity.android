package com.expedia.flights.results.dagger;

import k23.C38631d;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsResultModule_ProvideProgressBarAnimatorFactory implements InterfaceC86007c<C38631d> {
    private final FlightsResultModule module;

    public FlightsResultModule_ProvideProgressBarAnimatorFactory(FlightsResultModule flightsResultModule) {
        this.module = flightsResultModule;
    }

    public static FlightsResultModule_ProvideProgressBarAnimatorFactory create(FlightsResultModule flightsResultModule) {
        return new FlightsResultModule_ProvideProgressBarAnimatorFactory(flightsResultModule);
    }

    public static C38631d provideProgressBarAnimator(FlightsResultModule flightsResultModule) {
        return (C38631d) C86010f.m270122e(flightsResultModule.provideProgressBarAnimator());
    }

    @Override // xt3.InterfaceC83974a
    public C38631d get() {
        return provideProgressBarAnimator(this.module);
    }
}
