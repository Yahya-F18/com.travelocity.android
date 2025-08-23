package com.expedia.flights.shared.tracking;

import com.expedia.bookings.services.NonFatalLogger;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsPageIdentityProviderImpl_Factory implements InterfaceC86007c<FlightsPageIdentityProviderImpl> {
    private final InterfaceC83974a<NonFatalLogger> nonFatalLoggerProvider;
    private final InterfaceC83974a<PageNameProvider> pageNameProvider;

    public FlightsPageIdentityProviderImpl_Factory(InterfaceC83974a<PageNameProvider> interfaceC83974a, InterfaceC83974a<NonFatalLogger> interfaceC83974a2) {
        this.pageNameProvider = interfaceC83974a;
        this.nonFatalLoggerProvider = interfaceC83974a2;
    }

    public static FlightsPageIdentityProviderImpl_Factory create(InterfaceC83974a<PageNameProvider> interfaceC83974a, InterfaceC83974a<NonFatalLogger> interfaceC83974a2) {
        return new FlightsPageIdentityProviderImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static FlightsPageIdentityProviderImpl newInstance(PageNameProvider pageNameProvider, NonFatalLogger nonFatalLogger) {
        return new FlightsPageIdentityProviderImpl(pageNameProvider, nonFatalLogger);
    }

    @Override // xt3.InterfaceC83974a
    public FlightsPageIdentityProviderImpl get() {
        return newInstance(this.pageNameProvider.get(), this.nonFatalLoggerProvider.get());
    }
}
