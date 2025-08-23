package com.expedia.bookings.interceptors;

import com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger;
import po3.C60766e;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class FirebasePerformanceInterceptor_Factory implements InterfaceC86007c<FirebasePerformanceInterceptor> {
    private final InterfaceC83974a<FirebaseCrashlyticsLogger> loggerProvider;
    private final InterfaceC83974a<C60766e> performanceInstanceProvider;
    private final InterfaceC83974a<FirebaseHttpTraceUrlProvider> traceUrlProvider;

    public FirebasePerformanceInterceptor_Factory(InterfaceC83974a<C60766e> interfaceC83974a, InterfaceC83974a<FirebaseHttpTraceUrlProvider> interfaceC83974a2, InterfaceC83974a<FirebaseCrashlyticsLogger> interfaceC83974a3) {
        this.performanceInstanceProvider = interfaceC83974a;
        this.traceUrlProvider = interfaceC83974a2;
        this.loggerProvider = interfaceC83974a3;
    }

    public static FirebasePerformanceInterceptor_Factory create(InterfaceC83974a<C60766e> interfaceC83974a, InterfaceC83974a<FirebaseHttpTraceUrlProvider> interfaceC83974a2, InterfaceC83974a<FirebaseCrashlyticsLogger> interfaceC83974a3) {
        return new FirebasePerformanceInterceptor_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static FirebasePerformanceInterceptor newInstance(C60766e c60766e, FirebaseHttpTraceUrlProvider firebaseHttpTraceUrlProvider, FirebaseCrashlyticsLogger firebaseCrashlyticsLogger) {
        return new FirebasePerformanceInterceptor(c60766e, firebaseHttpTraceUrlProvider, firebaseCrashlyticsLogger);
    }

    @Override // xt3.InterfaceC83974a
    public FirebasePerformanceInterceptor get() {
        return newInstance(this.performanceInstanceProvider.get(), this.traceUrlProvider.get(), this.loggerProvider.get());
    }
}
