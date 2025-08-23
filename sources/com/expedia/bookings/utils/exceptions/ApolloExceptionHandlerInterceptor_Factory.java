package com.expedia.bookings.utils.exceptions;

import com.expedia.bookings.services.NonFatalLogger;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ApolloExceptionHandlerInterceptor_Factory implements InterfaceC86007c<ApolloExceptionHandlerInterceptor> {
    private final InterfaceC83974a<NonFatalLogger> nonFatalLoggerProvider;

    public ApolloExceptionHandlerInterceptor_Factory(InterfaceC83974a<NonFatalLogger> interfaceC83974a) {
        this.nonFatalLoggerProvider = interfaceC83974a;
    }

    public static ApolloExceptionHandlerInterceptor_Factory create(InterfaceC83974a<NonFatalLogger> interfaceC83974a) {
        return new ApolloExceptionHandlerInterceptor_Factory(interfaceC83974a);
    }

    public static ApolloExceptionHandlerInterceptor newInstance(NonFatalLogger nonFatalLogger) {
        return new ApolloExceptionHandlerInterceptor(nonFatalLogger);
    }

    @Override // xt3.InterfaceC83974a
    public ApolloExceptionHandlerInterceptor get() {
        return newInstance(this.nonFatalLoggerProvider.get());
    }
}
