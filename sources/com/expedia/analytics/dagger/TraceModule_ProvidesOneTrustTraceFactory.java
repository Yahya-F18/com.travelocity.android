package com.expedia.analytics.dagger;

import com.expedia.analytics.tracking.trace.OneTrustTraceProviderImpl;
import com.expedia.bookings.androidcommon.onetrust.OneTrustTraceProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TraceModule_ProvidesOneTrustTraceFactory implements InterfaceC86007c<OneTrustTraceProvider> {
    private final InterfaceC83974a<OneTrustTraceProviderImpl> implProvider;

    public TraceModule_ProvidesOneTrustTraceFactory(InterfaceC83974a<OneTrustTraceProviderImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static TraceModule_ProvidesOneTrustTraceFactory create(InterfaceC83974a<OneTrustTraceProviderImpl> interfaceC83974a) {
        return new TraceModule_ProvidesOneTrustTraceFactory(interfaceC83974a);
    }

    public static OneTrustTraceProvider providesOneTrustTrace(OneTrustTraceProviderImpl oneTrustTraceProviderImpl) {
        return (OneTrustTraceProvider) C86010f.m270122e(TraceModule.INSTANCE.providesOneTrustTrace(oneTrustTraceProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public OneTrustTraceProvider get() {
        return providesOneTrustTrace(this.implProvider.get());
    }
}
