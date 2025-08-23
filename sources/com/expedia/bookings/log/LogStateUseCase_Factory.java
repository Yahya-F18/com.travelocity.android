package com.expedia.bookings.log;

import com.expedia.analytics.legacy.LoggingProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LogStateUseCase_Factory implements InterfaceC86007c<LogStateUseCase> {
    private final InterfaceC83974a<LoggingProvider> loggingProvider;

    public LogStateUseCase_Factory(InterfaceC83974a<LoggingProvider> interfaceC83974a) {
        this.loggingProvider = interfaceC83974a;
    }

    public static LogStateUseCase_Factory create(InterfaceC83974a<LoggingProvider> interfaceC83974a) {
        return new LogStateUseCase_Factory(interfaceC83974a);
    }

    public static LogStateUseCase newInstance(LoggingProvider loggingProvider) {
        return new LogStateUseCase(loggingProvider);
    }

    @Override // xt3.InterfaceC83974a
    public LogStateUseCase get() {
        return newInstance(this.loggingProvider.get());
    }
}
