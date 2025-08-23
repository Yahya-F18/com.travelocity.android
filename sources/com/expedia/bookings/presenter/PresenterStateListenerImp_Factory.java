package com.expedia.bookings.presenter;

import com.expedia.analytics.legacy.LoggingProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PresenterStateListenerImp_Factory implements InterfaceC86007c<PresenterStateListenerImp> {
    private final InterfaceC83974a<LoggingProvider> loggingProvider;

    public PresenterStateListenerImp_Factory(InterfaceC83974a<LoggingProvider> interfaceC83974a) {
        this.loggingProvider = interfaceC83974a;
    }

    public static PresenterStateListenerImp_Factory create(InterfaceC83974a<LoggingProvider> interfaceC83974a) {
        return new PresenterStateListenerImp_Factory(interfaceC83974a);
    }

    public static PresenterStateListenerImp newInstance(LoggingProvider loggingProvider) {
        return new PresenterStateListenerImp(loggingProvider);
    }

    @Override // xt3.InterfaceC83974a
    public PresenterStateListenerImp get() {
        return newInstance(this.loggingProvider.get());
    }
}
