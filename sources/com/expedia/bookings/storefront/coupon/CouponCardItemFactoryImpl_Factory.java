package com.expedia.bookings.storefront.coupon;

import com.expedia.bookings.analytics.AnalyticsLogger;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CouponCardItemFactoryImpl_Factory implements InterfaceC86007c<CouponCardItemFactoryImpl> {
    private final InterfaceC83974a<ABTestEvaluator> abTestEvaluatorProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<AnalyticsLogger> loggerProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public CouponCardItemFactoryImpl_Factory(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2, InterfaceC83974a<AnalyticsLogger> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4, InterfaceC83974a<ABTestEvaluator> interfaceC83974a5) {
        this.stringSourceProvider = interfaceC83974a;
        this.endpointProvider = interfaceC83974a2;
        this.loggerProvider = interfaceC83974a3;
        this.tnLEvaluatorProvider = interfaceC83974a4;
        this.abTestEvaluatorProvider = interfaceC83974a5;
    }

    public static CouponCardItemFactoryImpl_Factory create(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2, InterfaceC83974a<AnalyticsLogger> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4, InterfaceC83974a<ABTestEvaluator> interfaceC83974a5) {
        return new CouponCardItemFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static CouponCardItemFactoryImpl newInstance(StringSource stringSource, EndpointProviderInterface endpointProviderInterface, AnalyticsLogger analyticsLogger, TnLEvaluator tnLEvaluator, ABTestEvaluator aBTestEvaluator) {
        return new CouponCardItemFactoryImpl(stringSource, endpointProviderInterface, analyticsLogger, tnLEvaluator, aBTestEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public CouponCardItemFactoryImpl get() {
        return newInstance(this.stringSourceProvider.get(), this.endpointProvider.get(), this.loggerProvider.get(), this.tnLEvaluatorProvider.get(), this.abTestEvaluatorProvider.get());
    }
}
