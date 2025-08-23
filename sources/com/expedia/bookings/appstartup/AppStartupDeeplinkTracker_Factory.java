package com.expedia.bookings.appstartup;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppStartupDeeplinkTracker_Factory implements InterfaceC86007c<AppStartupDeeplinkTracker> {
    private final InterfaceC83974a<AppStartupDeeplinkHandler> appStartupDeeplinkHandlerProvider;

    public AppStartupDeeplinkTracker_Factory(InterfaceC83974a<AppStartupDeeplinkHandler> interfaceC83974a) {
        this.appStartupDeeplinkHandlerProvider = interfaceC83974a;
    }

    public static AppStartupDeeplinkTracker_Factory create(InterfaceC83974a<AppStartupDeeplinkHandler> interfaceC83974a) {
        return new AppStartupDeeplinkTracker_Factory(interfaceC83974a);
    }

    public static AppStartupDeeplinkTracker newInstance(AppStartupDeeplinkHandler appStartupDeeplinkHandler) {
        return new AppStartupDeeplinkTracker(appStartupDeeplinkHandler);
    }

    @Override // xt3.InterfaceC83974a
    public AppStartupDeeplinkTracker get() {
        return newInstance(this.appStartupDeeplinkHandlerProvider.get());
    }
}
