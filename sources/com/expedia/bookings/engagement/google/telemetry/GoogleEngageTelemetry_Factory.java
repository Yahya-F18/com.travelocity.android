package com.expedia.bookings.engagement.google.telemetry;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class GoogleEngageTelemetry_Factory implements InterfaceC86007c<GoogleEngageTelemetry> {
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public GoogleEngageTelemetry_Factory(InterfaceC83974a<SystemEventLogger> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        this.systemEventLoggerProvider = interfaceC83974a;
        this.tnLEvaluatorProvider = interfaceC83974a2;
    }

    public static GoogleEngageTelemetry_Factory create(InterfaceC83974a<SystemEventLogger> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        return new GoogleEngageTelemetry_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static GoogleEngageTelemetry newInstance(SystemEventLogger systemEventLogger, TnLEvaluator tnLEvaluator) {
        return new GoogleEngageTelemetry(systemEventLogger, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public GoogleEngageTelemetry get() {
        return newInstance(this.systemEventLoggerProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
