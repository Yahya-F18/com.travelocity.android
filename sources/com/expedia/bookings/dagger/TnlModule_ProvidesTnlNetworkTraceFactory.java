package com.expedia.bookings.dagger;

import com.expedia.analytics.tracking.trace.BexTrace;
import com.expedia.analytics.tracking.trace.BexTraceProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TnlModule_ProvidesTnlNetworkTraceFactory implements InterfaceC86007c<BexTrace> {
    private final InterfaceC83974a<BexTraceProvider> providerProvider;

    public TnlModule_ProvidesTnlNetworkTraceFactory(InterfaceC83974a<BexTraceProvider> interfaceC83974a) {
        this.providerProvider = interfaceC83974a;
    }

    public static TnlModule_ProvidesTnlNetworkTraceFactory create(InterfaceC83974a<BexTraceProvider> interfaceC83974a) {
        return new TnlModule_ProvidesTnlNetworkTraceFactory(interfaceC83974a);
    }

    public static BexTrace providesTnlNetworkTrace(BexTraceProvider bexTraceProvider) {
        return (BexTrace) C86010f.m270122e(TnlModule.INSTANCE.providesTnlNetworkTrace(bexTraceProvider));
    }

    @Override // xt3.InterfaceC83974a
    public BexTrace get() {
        return providesTnlNetworkTrace(this.providerProvider.get());
    }
}
