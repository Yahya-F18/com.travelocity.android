package com.expedia.bookings.androidcommon.error;

import com.expedia.bookings.services.NonFatalLogger;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class CoroutineNetworkErrorHandler_Factory implements InterfaceC86007c<CoroutineNetworkErrorHandler> {
    private final InterfaceC83974a<NonFatalLogger> nonFatalLoggerProvider;

    public CoroutineNetworkErrorHandler_Factory(InterfaceC83974a<NonFatalLogger> interfaceC83974a) {
        this.nonFatalLoggerProvider = interfaceC83974a;
    }

    public static CoroutineNetworkErrorHandler_Factory create(InterfaceC83974a<NonFatalLogger> interfaceC83974a) {
        return new CoroutineNetworkErrorHandler_Factory(interfaceC83974a);
    }

    public static CoroutineNetworkErrorHandler newInstance(NonFatalLogger nonFatalLogger) {
        return new CoroutineNetworkErrorHandler(nonFatalLogger);
    }

    @Override // xt3.InterfaceC83974a
    public CoroutineNetworkErrorHandler get() {
        return newInstance(this.nonFatalLoggerProvider.get());
    }
}
