package com.expedia.bookings.storefront.merch;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class MerchStorefrontHelperImpl_Factory implements InterfaceC86007c<MerchStorefrontHelperImpl> {
    private final InterfaceC83974a<ABTestEvaluator> abTestEvaluatorProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public MerchStorefrontHelperImpl_Factory(InterfaceC83974a<ABTestEvaluator> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2) {
        this.abTestEvaluatorProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
    }

    public static MerchStorefrontHelperImpl_Factory create(InterfaceC83974a<ABTestEvaluator> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2) {
        return new MerchStorefrontHelperImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static MerchStorefrontHelperImpl newInstance(ABTestEvaluator aBTestEvaluator, StringSource stringSource) {
        return new MerchStorefrontHelperImpl(aBTestEvaluator, stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public MerchStorefrontHelperImpl get() {
        return newInstance(this.abTestEvaluatorProvider.get(), this.stringSourceProvider.get());
    }
}
