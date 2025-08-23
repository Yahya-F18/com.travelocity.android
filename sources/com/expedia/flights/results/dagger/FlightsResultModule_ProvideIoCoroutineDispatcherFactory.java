package com.expedia.flights.results.dagger;

import xv3.AbstractC84087k0;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsResultModule_ProvideIoCoroutineDispatcherFactory implements InterfaceC86007c<AbstractC84087k0> {
    private final FlightsResultModule module;

    public FlightsResultModule_ProvideIoCoroutineDispatcherFactory(FlightsResultModule flightsResultModule) {
        this.module = flightsResultModule;
    }

    public static FlightsResultModule_ProvideIoCoroutineDispatcherFactory create(FlightsResultModule flightsResultModule) {
        return new FlightsResultModule_ProvideIoCoroutineDispatcherFactory(flightsResultModule);
    }

    public static AbstractC84087k0 provideIoCoroutineDispatcher(FlightsResultModule flightsResultModule) {
        return (AbstractC84087k0) C86010f.m270122e(flightsResultModule.provideIoCoroutineDispatcher());
    }

    @Override // xt3.InterfaceC83974a
    public AbstractC84087k0 get() {
        return provideIoCoroutineDispatcher(this.module);
    }
}
