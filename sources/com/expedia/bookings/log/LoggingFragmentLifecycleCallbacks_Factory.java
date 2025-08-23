package com.expedia.bookings.log;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LoggingFragmentLifecycleCallbacks_Factory implements InterfaceC86007c<LoggingFragmentLifecycleCallbacks> {
    private final InterfaceC83974a<LogStateUseCase> logStateUseCaseProvider;

    public LoggingFragmentLifecycleCallbacks_Factory(InterfaceC83974a<LogStateUseCase> interfaceC83974a) {
        this.logStateUseCaseProvider = interfaceC83974a;
    }

    public static LoggingFragmentLifecycleCallbacks_Factory create(InterfaceC83974a<LogStateUseCase> interfaceC83974a) {
        return new LoggingFragmentLifecycleCallbacks_Factory(interfaceC83974a);
    }

    public static LoggingFragmentLifecycleCallbacks newInstance(LogStateUseCase logStateUseCase) {
        return new LoggingFragmentLifecycleCallbacks(logStateUseCase);
    }

    @Override // xt3.InterfaceC83974a
    public LoggingFragmentLifecycleCallbacks get() {
        return newInstance(this.logStateUseCaseProvider.get());
    }
}
