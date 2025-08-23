package com.expedia.bookings.interceptors;

import com.expedia.appstatus.AppStatusProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class OfflineRequestHeaderApolloInterceptor_Factory implements InterfaceC86007c<OfflineRequestHeaderApolloInterceptor> {
    private final InterfaceC83974a<AppStatusProvider> appStatusProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public OfflineRequestHeaderApolloInterceptor_Factory(InterfaceC83974a<AppStatusProvider> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        this.appStatusProvider = interfaceC83974a;
        this.tnLEvaluatorProvider = interfaceC83974a2;
    }

    public static OfflineRequestHeaderApolloInterceptor_Factory create(InterfaceC83974a<AppStatusProvider> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        return new OfflineRequestHeaderApolloInterceptor_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static OfflineRequestHeaderApolloInterceptor newInstance(AppStatusProvider appStatusProvider, TnLEvaluator tnLEvaluator) {
        return new OfflineRequestHeaderApolloInterceptor(appStatusProvider, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public OfflineRequestHeaderApolloInterceptor get() {
        return newInstance(this.appStatusProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
