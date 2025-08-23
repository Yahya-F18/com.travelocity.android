package com.expedia.bookings.dagger;

import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.BrandNameProvider;
import com.expedia.util.UniversalLoginFeatureFilter;
import mr3.InterfaceC53109a;
import xt3.InterfaceC83974a;
import yr3.C86006b;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UniversalLoginModule_ProvideUniversalLoginFeatureFilterFactory implements InterfaceC86007c<UniversalLoginFeatureFilter> {
    private final InterfaceC83974a<BrandNameProvider> brandNameProvider;
    private final UniversalLoginModule module;
    private final InterfaceC83974a<TnLEvaluator> tnlEvaluatorProvider;

    public UniversalLoginModule_ProvideUniversalLoginFeatureFilterFactory(UniversalLoginModule universalLoginModule, InterfaceC83974a<BrandNameProvider> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        this.module = universalLoginModule;
        this.brandNameProvider = interfaceC83974a;
        this.tnlEvaluatorProvider = interfaceC83974a2;
    }

    public static UniversalLoginModule_ProvideUniversalLoginFeatureFilterFactory create(UniversalLoginModule universalLoginModule, InterfaceC83974a<BrandNameProvider> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        return new UniversalLoginModule_ProvideUniversalLoginFeatureFilterFactory(universalLoginModule, interfaceC83974a, interfaceC83974a2);
    }

    public static UniversalLoginFeatureFilter provideUniversalLoginFeatureFilter(UniversalLoginModule universalLoginModule, BrandNameProvider brandNameProvider, InterfaceC53109a<TnLEvaluator> interfaceC53109a) {
        return (UniversalLoginFeatureFilter) C86010f.m270122e(universalLoginModule.provideUniversalLoginFeatureFilter(brandNameProvider, interfaceC53109a));
    }

    @Override // xt3.InterfaceC83974a
    public UniversalLoginFeatureFilter get() {
        return provideUniversalLoginFeatureFilter(this.module, this.brandNameProvider.get(), C86006b.m270108a(this.tnlEvaluatorProvider));
    }
}
