package com.expedia.creditcard.analytics;

import tz2.InterfaceC74590v;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CreditCardClickstreamTracking_Factory implements InterfaceC86007c<CreditCardClickstreamTracking> {
    private final InterfaceC83974a<InterfaceC74590v> trackingProvider;

    public CreditCardClickstreamTracking_Factory(InterfaceC83974a<InterfaceC74590v> interfaceC83974a) {
        this.trackingProvider = interfaceC83974a;
    }

    public static CreditCardClickstreamTracking_Factory create(InterfaceC83974a<InterfaceC74590v> interfaceC83974a) {
        return new CreditCardClickstreamTracking_Factory(interfaceC83974a);
    }

    public static CreditCardClickstreamTracking newInstance(InterfaceC74590v interfaceC74590v) {
        return new CreditCardClickstreamTracking(interfaceC74590v);
    }

    @Override // xt3.InterfaceC83974a
    public CreditCardClickstreamTracking get() {
        return newInstance(this.trackingProvider.get());
    }
}
