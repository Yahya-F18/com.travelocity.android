package com.expedia.bookings.utils.exceptions;

import com.expedia.bookings.services.NonFatalLogger;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class OkHttpExceptionHandlerInterceptor_Factory implements InterfaceC86007c<OkHttpExceptionHandlerInterceptor> {
    private final InterfaceC83974a<NonFatalLogger> nonFatalLoggerProvider;

    public OkHttpExceptionHandlerInterceptor_Factory(InterfaceC83974a<NonFatalLogger> interfaceC83974a) {
        this.nonFatalLoggerProvider = interfaceC83974a;
    }

    public static OkHttpExceptionHandlerInterceptor_Factory create(InterfaceC83974a<NonFatalLogger> interfaceC83974a) {
        return new OkHttpExceptionHandlerInterceptor_Factory(interfaceC83974a);
    }

    public static OkHttpExceptionHandlerInterceptor newInstance(NonFatalLogger nonFatalLogger) {
        return new OkHttpExceptionHandlerInterceptor(nonFatalLogger);
    }

    @Override // xt3.InterfaceC83974a
    public OkHttpExceptionHandlerInterceptor get() {
        return newInstance(this.nonFatalLoggerProvider.get());
    }
}
