package com.expedia.analytics.dagger;

import com.expedia.bookings.data.abacus.AbacusResponse;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AnalyticsModule_ProvideAbacusResponseFactory implements InterfaceC86007c<AbacusResponse> {
    private final AnalyticsModule module;

    public AnalyticsModule_ProvideAbacusResponseFactory(AnalyticsModule analyticsModule) {
        this.module = analyticsModule;
    }

    public static AnalyticsModule_ProvideAbacusResponseFactory create(AnalyticsModule analyticsModule) {
        return new AnalyticsModule_ProvideAbacusResponseFactory(analyticsModule);
    }

    public static AbacusResponse provideAbacusResponse(AnalyticsModule analyticsModule) {
        return (AbacusResponse) C86010f.m270122e(analyticsModule.provideAbacusResponse());
    }

    @Override // xt3.InterfaceC83974a
    public AbacusResponse get() {
        return provideAbacusResponse(this.module);
    }
}
