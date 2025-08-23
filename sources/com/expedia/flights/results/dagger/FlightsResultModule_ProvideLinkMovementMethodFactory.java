package com.expedia.flights.results.dagger;

import android.text.method.MovementMethod;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsResultModule_ProvideLinkMovementMethodFactory implements InterfaceC86007c<MovementMethod> {
    private final FlightsResultModule module;

    public FlightsResultModule_ProvideLinkMovementMethodFactory(FlightsResultModule flightsResultModule) {
        this.module = flightsResultModule;
    }

    public static FlightsResultModule_ProvideLinkMovementMethodFactory create(FlightsResultModule flightsResultModule) {
        return new FlightsResultModule_ProvideLinkMovementMethodFactory(flightsResultModule);
    }

    public static MovementMethod provideLinkMovementMethod(FlightsResultModule flightsResultModule) {
        return (MovementMethod) C86010f.m270122e(flightsResultModule.provideLinkMovementMethod());
    }

    @Override // xt3.InterfaceC83974a
    public MovementMethod get() {
        return provideLinkMovementMethod(this.module);
    }
}
