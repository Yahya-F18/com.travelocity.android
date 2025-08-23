package com.expedia.shopping.flights.dagger;

import com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.shopping.flights.dagger.FlightModule_Companion_ProvideFlightsRateDetailsDataHandlerFactory */
/* loaded from: classes6.dex */
public final class C17898xb7faaeb4 implements InterfaceC86007c<FlightsRateDetailsDataHandler> {

    /* renamed from: com.expedia.shopping.flights.dagger.FlightModule_Companion_ProvideFlightsRateDetailsDataHandlerFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C17898xb7faaeb4 INSTANCE = new C17898xb7faaeb4();

        private InstanceHolder() {
        }
    }

    public static C17898xb7faaeb4 create() {
        return InstanceHolder.INSTANCE;
    }

    public static FlightsRateDetailsDataHandler provideFlightsRateDetailsDataHandler() {
        return (FlightsRateDetailsDataHandler) C86010f.m270122e(FlightModule.INSTANCE.provideFlightsRateDetailsDataHandler());
    }

    @Override // xt3.InterfaceC83974a
    public FlightsRateDetailsDataHandler get() {
        return provideFlightsRateDetailsDataHandler();
    }
}
