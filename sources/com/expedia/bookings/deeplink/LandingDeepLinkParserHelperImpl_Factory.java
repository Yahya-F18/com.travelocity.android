package com.expedia.bookings.deeplink;

import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LandingDeepLinkParserHelperImpl_Factory implements InterfaceC86007c<LandingDeepLinkParserHelperImpl> {
    private final InterfaceC83974a<BrandNameSource> brandNameSourceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public LandingDeepLinkParserHelperImpl_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<BrandNameSource> interfaceC83974a2) {
        this.tnLEvaluatorProvider = interfaceC83974a;
        this.brandNameSourceProvider = interfaceC83974a2;
    }

    public static LandingDeepLinkParserHelperImpl_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<BrandNameSource> interfaceC83974a2) {
        return new LandingDeepLinkParserHelperImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static LandingDeepLinkParserHelperImpl newInstance(TnLEvaluator tnLEvaluator, BrandNameSource brandNameSource) {
        return new LandingDeepLinkParserHelperImpl(tnLEvaluator, brandNameSource);
    }

    @Override // xt3.InterfaceC83974a
    public LandingDeepLinkParserHelperImpl get() {
        return newInstance(this.tnLEvaluatorProvider.get(), this.brandNameSourceProvider.get());
    }
}
