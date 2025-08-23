package com.expedia.analytics.appsflyer;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AppsFlyerDeepLinkSourceImpl_Factory implements InterfaceC86007c<AppsFlyerDeepLinkSourceImpl> {
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public AppsFlyerDeepLinkSourceImpl_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnLEvaluatorProvider = interfaceC83974a;
    }

    public static AppsFlyerDeepLinkSourceImpl_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new AppsFlyerDeepLinkSourceImpl_Factory(interfaceC83974a);
    }

    public static AppsFlyerDeepLinkSourceImpl newInstance(TnLEvaluator tnLEvaluator) {
        return new AppsFlyerDeepLinkSourceImpl(tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public AppsFlyerDeepLinkSourceImpl get() {
        return newInstance(this.tnLEvaluatorProvider.get());
    }
}
