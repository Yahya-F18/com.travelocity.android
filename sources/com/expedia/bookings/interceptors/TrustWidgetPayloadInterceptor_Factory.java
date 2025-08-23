package com.expedia.bookings.interceptors;

import android.content.Context;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TrustWidgetPayloadInterceptor_Factory implements InterfaceC86007c<TrustWidgetPayloadInterceptor> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public TrustWidgetPayloadInterceptor_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<Context> interfaceC83974a2) {
        this.tnLEvaluatorProvider = interfaceC83974a;
        this.contextProvider = interfaceC83974a2;
    }

    public static TrustWidgetPayloadInterceptor_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<Context> interfaceC83974a2) {
        return new TrustWidgetPayloadInterceptor_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static TrustWidgetPayloadInterceptor newInstance(TnLEvaluator tnLEvaluator, Context context) {
        return new TrustWidgetPayloadInterceptor(tnLEvaluator, context);
    }

    @Override // xt3.InterfaceC83974a
    public TrustWidgetPayloadInterceptor get() {
        return newInstance(this.tnLEvaluatorProvider.get(), this.contextProvider.get());
    }
}
