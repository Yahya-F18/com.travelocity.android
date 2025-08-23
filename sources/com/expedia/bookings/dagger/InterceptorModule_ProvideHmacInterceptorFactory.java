package com.expedia.bookings.dagger;

import android.content.Context;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.utils.CurrentDomainSource;
import mr3.InterfaceC53109a;
import okhttp3.Interceptor;
import xt3.InterfaceC83974a;
import yr3.C86006b;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class InterceptorModule_ProvideHmacInterceptorFactory implements InterfaceC86007c<Interceptor> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<CurrentDomainSource> currentDomainSourceProvider;
    private final InterfaceC83974a<SystemEventLogger> eventLoggerProvider;

    public InterceptorModule_ProvideHmacInterceptorFactory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<CurrentDomainSource> interfaceC83974a2, InterfaceC83974a<SystemEventLogger> interfaceC83974a3) {
        this.contextProvider = interfaceC83974a;
        this.currentDomainSourceProvider = interfaceC83974a2;
        this.eventLoggerProvider = interfaceC83974a3;
    }

    public static InterceptorModule_ProvideHmacInterceptorFactory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<CurrentDomainSource> interfaceC83974a2, InterfaceC83974a<SystemEventLogger> interfaceC83974a3) {
        return new InterceptorModule_ProvideHmacInterceptorFactory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static Interceptor provideHmacInterceptor(Context context, CurrentDomainSource currentDomainSource, InterfaceC53109a<SystemEventLogger> interfaceC53109a) {
        return (Interceptor) C86010f.m270122e(InterceptorModule.INSTANCE.provideHmacInterceptor(context, currentDomainSource, interfaceC53109a));
    }

    @Override // xt3.InterfaceC83974a
    public Interceptor get() {
        return provideHmacInterceptor(this.contextProvider.get(), this.currentDomainSourceProvider.get(), C86006b.m270108a(this.eventLoggerProvider));
    }
}
