package com.expedia.bookings.storefront.searchentry;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class GlobalNavHeaderWithFocusedSearchEntryFactoryImpl_Factory implements InterfaceC86007c<GlobalNavHeaderWithFocusedSearchEntryFactoryImpl> {
    private final InterfaceC83974a<ProductFlavourFeatureConfig> productFlavourFeatureConfigProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public GlobalNavHeaderWithFocusedSearchEntryFactoryImpl_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a3) {
        this.tnLEvaluatorProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
        this.productFlavourFeatureConfigProvider = interfaceC83974a3;
    }

    public static GlobalNavHeaderWithFocusedSearchEntryFactoryImpl_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a3) {
        return new GlobalNavHeaderWithFocusedSearchEntryFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static GlobalNavHeaderWithFocusedSearchEntryFactoryImpl newInstance(TnLEvaluator tnLEvaluator, StringSource stringSource, ProductFlavourFeatureConfig productFlavourFeatureConfig) {
        return new GlobalNavHeaderWithFocusedSearchEntryFactoryImpl(tnLEvaluator, stringSource, productFlavourFeatureConfig);
    }

    @Override // xt3.InterfaceC83974a
    public GlobalNavHeaderWithFocusedSearchEntryFactoryImpl get() {
        return newInstance(this.tnLEvaluatorProvider.get(), this.stringSourceProvider.get(), this.productFlavourFeatureConfigProvider.get());
    }
}
