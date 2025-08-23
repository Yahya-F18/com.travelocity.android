package com.expedia.bookings.interceptors;

import com.expedia.analytics.legacy.LegacyUISPrimeProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UISPrimeMergeTraceIdInterceptor_Factory implements InterfaceC86007c<UISPrimeMergeTraceIdInterceptor> {
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<LegacyUISPrimeProvider> uisPrimeProvider;

    public UISPrimeMergeTraceIdInterceptor_Factory(InterfaceC83974a<LegacyUISPrimeProvider> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        this.uisPrimeProvider = interfaceC83974a;
        this.tnLEvaluatorProvider = interfaceC83974a2;
    }

    public static UISPrimeMergeTraceIdInterceptor_Factory create(InterfaceC83974a<LegacyUISPrimeProvider> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        return new UISPrimeMergeTraceIdInterceptor_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static UISPrimeMergeTraceIdInterceptor newInstance(LegacyUISPrimeProvider legacyUISPrimeProvider, TnLEvaluator tnLEvaluator) {
        return new UISPrimeMergeTraceIdInterceptor(legacyUISPrimeProvider, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public UISPrimeMergeTraceIdInterceptor get() {
        return newInstance(this.uisPrimeProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
