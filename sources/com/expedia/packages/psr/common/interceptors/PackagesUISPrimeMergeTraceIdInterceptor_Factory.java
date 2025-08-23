package com.expedia.packages.psr.common.interceptors;

import com.expedia.analytics.legacy.LegacyUISPrimeProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesUISPrimeMergeTraceIdInterceptor_Factory implements InterfaceC86007c<PackagesUISPrimeMergeTraceIdInterceptor> {
    private final InterfaceC83974a<LegacyUISPrimeProvider> uisPrimeProvider;

    public PackagesUISPrimeMergeTraceIdInterceptor_Factory(InterfaceC83974a<LegacyUISPrimeProvider> interfaceC83974a) {
        this.uisPrimeProvider = interfaceC83974a;
    }

    public static PackagesUISPrimeMergeTraceIdInterceptor_Factory create(InterfaceC83974a<LegacyUISPrimeProvider> interfaceC83974a) {
        return new PackagesUISPrimeMergeTraceIdInterceptor_Factory(interfaceC83974a);
    }

    public static PackagesUISPrimeMergeTraceIdInterceptor newInstance(LegacyUISPrimeProvider legacyUISPrimeProvider) {
        return new PackagesUISPrimeMergeTraceIdInterceptor(legacyUISPrimeProvider);
    }

    @Override // xt3.InterfaceC83974a
    public PackagesUISPrimeMergeTraceIdInterceptor get() {
        return newInstance(this.uisPrimeProvider.get());
    }
}
