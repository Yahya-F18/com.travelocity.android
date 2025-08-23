package com.expedia.analytics.dagger;

import com.expedia.analytics.tracking.trace.BexTraceProvider;
import com.expedia.analytics.tracking.trace.OneTrustTraceProviderImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TraceModule_ProvideOneTrustTraceProviderImplFactory implements InterfaceC86007c<OneTrustTraceProviderImpl> {
    private final InterfaceC83974a<BexTraceProvider> bexTraceProvider;

    public TraceModule_ProvideOneTrustTraceProviderImplFactory(InterfaceC83974a<BexTraceProvider> interfaceC83974a) {
        this.bexTraceProvider = interfaceC83974a;
    }

    public static TraceModule_ProvideOneTrustTraceProviderImplFactory create(InterfaceC83974a<BexTraceProvider> interfaceC83974a) {
        return new TraceModule_ProvideOneTrustTraceProviderImplFactory(interfaceC83974a);
    }

    public static OneTrustTraceProviderImpl provideOneTrustTraceProviderImpl(BexTraceProvider bexTraceProvider) {
        return (OneTrustTraceProviderImpl) C86010f.m270122e(TraceModule.INSTANCE.provideOneTrustTraceProviderImpl(bexTraceProvider));
    }

    @Override // xt3.InterfaceC83974a
    public OneTrustTraceProviderImpl get() {
        return provideOneTrustTraceProviderImpl(this.bexTraceProvider.get());
    }
}
