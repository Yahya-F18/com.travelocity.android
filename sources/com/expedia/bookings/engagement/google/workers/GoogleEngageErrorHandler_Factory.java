package com.expedia.bookings.engagement.google.workers;

import com.expedia.bookings.engagement.google.telemetry.GoogleEngageTelemetry;
import com.expedia.bookings.tnl.TnLEvaluator;
import el3.C25046a;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class GoogleEngageErrorHandler_Factory implements InterfaceC86007c<GoogleEngageErrorHandler> {
    private final InterfaceC83974a<C25046a> engageTravelClientProvider;
    private final InterfaceC83974a<GoogleEngageTelemetry> googleEngageTelemetryProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public GoogleEngageErrorHandler_Factory(InterfaceC83974a<C25046a> interfaceC83974a, InterfaceC83974a<GoogleEngageTelemetry> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3) {
        this.engageTravelClientProvider = interfaceC83974a;
        this.googleEngageTelemetryProvider = interfaceC83974a2;
        this.tnLEvaluatorProvider = interfaceC83974a3;
    }

    public static GoogleEngageErrorHandler_Factory create(InterfaceC83974a<C25046a> interfaceC83974a, InterfaceC83974a<GoogleEngageTelemetry> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3) {
        return new GoogleEngageErrorHandler_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static GoogleEngageErrorHandler newInstance(C25046a c25046a, GoogleEngageTelemetry googleEngageTelemetry, TnLEvaluator tnLEvaluator) {
        return new GoogleEngageErrorHandler(c25046a, googleEngageTelemetry, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public GoogleEngageErrorHandler get() {
        return newInstance(this.engageTravelClientProvider.get(), this.googleEngageTelemetryProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
