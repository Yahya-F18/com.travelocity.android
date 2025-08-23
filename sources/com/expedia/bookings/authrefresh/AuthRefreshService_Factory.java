package com.expedia.bookings.authrefresh;

import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.tracking.AuthenticationTracking;
import com.google.gson.C19427e;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AuthRefreshService_Factory implements InterfaceC86007c<AuthRefreshService> {
    private final InterfaceC83974a<AuthRefreshApi> apiProvider;
    private final InterfaceC83974a<AuthenticationTracking> authenticationTrackingProvider;
    private final InterfaceC83974a<SystemEvent> eventProvider;
    private final InterfaceC83974a<C19427e> gsonProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;

    public AuthRefreshService_Factory(InterfaceC83974a<AuthRefreshApi> interfaceC83974a, InterfaceC83974a<C19427e> interfaceC83974a2, InterfaceC83974a<AuthenticationTracking> interfaceC83974a3, InterfaceC83974a<SystemEventLogger> interfaceC83974a4, InterfaceC83974a<SystemEvent> interfaceC83974a5) {
        this.apiProvider = interfaceC83974a;
        this.gsonProvider = interfaceC83974a2;
        this.authenticationTrackingProvider = interfaceC83974a3;
        this.systemEventLoggerProvider = interfaceC83974a4;
        this.eventProvider = interfaceC83974a5;
    }

    public static AuthRefreshService_Factory create(InterfaceC83974a<AuthRefreshApi> interfaceC83974a, InterfaceC83974a<C19427e> interfaceC83974a2, InterfaceC83974a<AuthenticationTracking> interfaceC83974a3, InterfaceC83974a<SystemEventLogger> interfaceC83974a4, InterfaceC83974a<SystemEvent> interfaceC83974a5) {
        return new AuthRefreshService_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static AuthRefreshService newInstance(AuthRefreshApi authRefreshApi, C19427e c19427e, AuthenticationTracking authenticationTracking, SystemEventLogger systemEventLogger, SystemEvent systemEvent) {
        return new AuthRefreshService(authRefreshApi, c19427e, authenticationTracking, systemEventLogger, systemEvent);
    }

    @Override // xt3.InterfaceC83974a
    public AuthRefreshService get() {
        return newInstance(this.apiProvider.get(), this.gsonProvider.get(), this.authenticationTrackingProvider.get(), this.systemEventLoggerProvider.get(), this.eventProvider.get());
    }
}
