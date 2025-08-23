package com.expedia.bookings.appstartup;

import com.expedia.analytics.tracking.trace.BexTraceProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppStartupDeeplinkHandler_Factory implements InterfaceC86007c<AppStartupDeeplinkHandler> {
    private final InterfaceC83974a<BexTraceProvider> traceProvider;

    public AppStartupDeeplinkHandler_Factory(InterfaceC83974a<BexTraceProvider> interfaceC83974a) {
        this.traceProvider = interfaceC83974a;
    }

    public static AppStartupDeeplinkHandler_Factory create(InterfaceC83974a<BexTraceProvider> interfaceC83974a) {
        return new AppStartupDeeplinkHandler_Factory(interfaceC83974a);
    }

    public static AppStartupDeeplinkHandler newInstance(BexTraceProvider bexTraceProvider) {
        return new AppStartupDeeplinkHandler(bexTraceProvider);
    }

    @Override // xt3.InterfaceC83974a
    public AppStartupDeeplinkHandler get() {
        return newInstance(this.traceProvider.get());
    }
}
