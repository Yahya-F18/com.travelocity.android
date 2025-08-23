package com.expedia.util;

import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.BrandNameProvider;
import mr3.InterfaceC53109a;
import xt3.InterfaceC83974a;
import yr3.C86006b;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class UniversalLoginFeatureFilterImp_Factory implements InterfaceC86007c<UniversalLoginFeatureFilterImp> {
    private final InterfaceC83974a<BrandNameProvider> brandNameProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public UniversalLoginFeatureFilterImp_Factory(InterfaceC83974a<BrandNameProvider> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        this.brandNameProvider = interfaceC83974a;
        this.tnLEvaluatorProvider = interfaceC83974a2;
    }

    public static UniversalLoginFeatureFilterImp_Factory create(InterfaceC83974a<BrandNameProvider> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        return new UniversalLoginFeatureFilterImp_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static UniversalLoginFeatureFilterImp newInstance(BrandNameProvider brandNameProvider, InterfaceC53109a<TnLEvaluator> interfaceC53109a) {
        return new UniversalLoginFeatureFilterImp(brandNameProvider, interfaceC53109a);
    }

    @Override // xt3.InterfaceC83974a
    public UniversalLoginFeatureFilterImp get() {
        return newInstance(this.brandNameProvider.get(), C86006b.m270108a(this.tnLEvaluatorProvider));
    }
}
