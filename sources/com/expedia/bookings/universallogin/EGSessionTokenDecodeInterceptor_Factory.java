package com.expedia.bookings.universallogin;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.tnl.TnLEvaluator;
import mr3.InterfaceC53109a;
import xt3.InterfaceC83974a;
import yr3.C86006b;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class EGSessionTokenDecodeInterceptor_Factory implements InterfaceC86007c<EGSessionTokenDecodeInterceptor> {
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public EGSessionTokenDecodeInterceptor_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<SystemEventLogger> interfaceC83974a2) {
        this.tnLEvaluatorProvider = interfaceC83974a;
        this.systemEventLoggerProvider = interfaceC83974a2;
    }

    public static EGSessionTokenDecodeInterceptor_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<SystemEventLogger> interfaceC83974a2) {
        return new EGSessionTokenDecodeInterceptor_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static EGSessionTokenDecodeInterceptor newInstance(InterfaceC53109a<TnLEvaluator> interfaceC53109a, InterfaceC53109a<SystemEventLogger> interfaceC53109a2) {
        return new EGSessionTokenDecodeInterceptor(interfaceC53109a, interfaceC53109a2);
    }

    @Override // xt3.InterfaceC83974a
    public EGSessionTokenDecodeInterceptor get() {
        return newInstance(C86006b.m270108a(this.tnLEvaluatorProvider), C86006b.m270108a(this.systemEventLoggerProvider));
    }
}
