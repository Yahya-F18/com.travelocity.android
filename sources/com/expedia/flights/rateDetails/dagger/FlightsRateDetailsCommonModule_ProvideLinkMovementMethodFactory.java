package com.expedia.flights.rateDetails.dagger;

import android.text.method.MovementMethod;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsRateDetailsCommonModule_ProvideLinkMovementMethodFactory implements InterfaceC86007c<MovementMethod> {
    private final FlightsRateDetailsCommonModule module;

    public FlightsRateDetailsCommonModule_ProvideLinkMovementMethodFactory(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule) {
        this.module = flightsRateDetailsCommonModule;
    }

    public static FlightsRateDetailsCommonModule_ProvideLinkMovementMethodFactory create(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule) {
        return new FlightsRateDetailsCommonModule_ProvideLinkMovementMethodFactory(flightsRateDetailsCommonModule);
    }

    public static MovementMethod provideLinkMovementMethod(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule) {
        return (MovementMethod) C86010f.m270122e(flightsRateDetailsCommonModule.provideLinkMovementMethod());
    }

    @Override // xt3.InterfaceC83974a
    public MovementMethod get() {
        return provideLinkMovementMethod(this.module);
    }
}
