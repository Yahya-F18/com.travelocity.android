package com.expedia.bookings.telemetry;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.ICookieManager;
import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class WebkitCookieStoreTelemetry_Factory implements InterfaceC86007c<WebkitCookieStoreTelemetry> {
    private final InterfaceC83974a<ICookieManager> cookieManagerProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<InterfaceC84103o0> ioScopeProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public WebkitCookieStoreTelemetry_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<SystemEventLogger> interfaceC83974a2, InterfaceC83974a<ICookieManager> interfaceC83974a3, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a4, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a5) {
        this.tnLEvaluatorProvider = interfaceC83974a;
        this.systemEventLoggerProvider = interfaceC83974a2;
        this.cookieManagerProvider = interfaceC83974a3;
        this.endpointProvider = interfaceC83974a4;
        this.ioScopeProvider = interfaceC83974a5;
    }

    public static WebkitCookieStoreTelemetry_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<SystemEventLogger> interfaceC83974a2, InterfaceC83974a<ICookieManager> interfaceC83974a3, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a4, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a5) {
        return new WebkitCookieStoreTelemetry_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static WebkitCookieStoreTelemetry newInstance(TnLEvaluator tnLEvaluator, SystemEventLogger systemEventLogger, ICookieManager iCookieManager, EndpointProviderInterface endpointProviderInterface, InterfaceC84103o0 interfaceC84103o0) {
        return new WebkitCookieStoreTelemetry(tnLEvaluator, systemEventLogger, iCookieManager, endpointProviderInterface, interfaceC84103o0);
    }

    @Override // xt3.InterfaceC83974a
    public WebkitCookieStoreTelemetry get() {
        return newInstance(this.tnLEvaluatorProvider.get(), this.systemEventLoggerProvider.get(), this.cookieManagerProvider.get(), this.endpointProvider.get(), this.ioScopeProvider.get());
    }
}
