package com.expedia.bookings.interceptors;

import com.expedia.appstatus.AppStatusProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class OfflineRequestHeaderInterceptor_Factory implements InterfaceC86007c<OfflineRequestHeaderInterceptor> {
    private final InterfaceC83974a<AppStatusProvider> appStatusProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public OfflineRequestHeaderInterceptor_Factory(InterfaceC83974a<AppStatusProvider> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        this.appStatusProvider = interfaceC83974a;
        this.tnLEvaluatorProvider = interfaceC83974a2;
    }

    public static OfflineRequestHeaderInterceptor_Factory create(InterfaceC83974a<AppStatusProvider> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        return new OfflineRequestHeaderInterceptor_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static OfflineRequestHeaderInterceptor newInstance(AppStatusProvider appStatusProvider, TnLEvaluator tnLEvaluator) {
        return new OfflineRequestHeaderInterceptor(appStatusProvider, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public OfflineRequestHeaderInterceptor get() {
        return newInstance(this.appStatusProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
