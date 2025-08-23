package com.expedia.bookings.services.homeawaysessionrefresh;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class HomeAwaySessionRefreshServiceImpl_Factory implements InterfaceC86007c<HomeAwaySessionRefreshServiceImpl> {
    private final InterfaceC83974a<AbstractC84087k0> ioDispatcherProvider;
    private final InterfaceC83974a<HomeAwaySessionRefreshApi> refreshApiProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;

    public HomeAwaySessionRefreshServiceImpl_Factory(InterfaceC83974a<HomeAwaySessionRefreshApi> interfaceC83974a, InterfaceC83974a<SystemEventLogger> interfaceC83974a2, InterfaceC83974a<AbstractC84087k0> interfaceC83974a3) {
        this.refreshApiProvider = interfaceC83974a;
        this.systemEventLoggerProvider = interfaceC83974a2;
        this.ioDispatcherProvider = interfaceC83974a3;
    }

    public static HomeAwaySessionRefreshServiceImpl_Factory create(InterfaceC83974a<HomeAwaySessionRefreshApi> interfaceC83974a, InterfaceC83974a<SystemEventLogger> interfaceC83974a2, InterfaceC83974a<AbstractC84087k0> interfaceC83974a3) {
        return new HomeAwaySessionRefreshServiceImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static HomeAwaySessionRefreshServiceImpl newInstance(HomeAwaySessionRefreshApi homeAwaySessionRefreshApi, SystemEventLogger systemEventLogger, AbstractC84087k0 abstractC84087k0) {
        return new HomeAwaySessionRefreshServiceImpl(homeAwaySessionRefreshApi, systemEventLogger, abstractC84087k0);
    }

    @Override // xt3.InterfaceC83974a
    public HomeAwaySessionRefreshServiceImpl get() {
        return newInstance(this.refreshApiProvider.get(), this.systemEventLoggerProvider.get(), this.ioDispatcherProvider.get());
    }
}
