package com.expedia.bookings.dagger;

import com.expedia.analytics.tracking.trace.BexTrace;
import com.expedia.analytics.tracking.trace.BexTraceProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TnlModule_ProvidesTnlCacheTraceFactory implements InterfaceC86007c<BexTrace> {
    private final InterfaceC83974a<BexTraceProvider> providerProvider;

    public TnlModule_ProvidesTnlCacheTraceFactory(InterfaceC83974a<BexTraceProvider> interfaceC83974a) {
        this.providerProvider = interfaceC83974a;
    }

    public static TnlModule_ProvidesTnlCacheTraceFactory create(InterfaceC83974a<BexTraceProvider> interfaceC83974a) {
        return new TnlModule_ProvidesTnlCacheTraceFactory(interfaceC83974a);
    }

    public static BexTrace providesTnlCacheTrace(BexTraceProvider bexTraceProvider) {
        return (BexTrace) C86010f.m270122e(TnlModule.INSTANCE.providesTnlCacheTrace(bexTraceProvider));
    }

    @Override // xt3.InterfaceC83974a
    public BexTrace get() {
        return providesTnlCacheTrace(this.providerProvider.get());
    }
}
