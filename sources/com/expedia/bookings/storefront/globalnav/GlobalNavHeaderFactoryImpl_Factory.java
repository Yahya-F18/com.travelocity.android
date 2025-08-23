package com.expedia.bookings.storefront.globalnav;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.searchentry.GlobalNavLobProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class GlobalNavHeaderFactoryImpl_Factory implements InterfaceC86007c<GlobalNavHeaderFactoryImpl> {
    private final InterfaceC83974a<GlobalNavLobProvider> lobProvider;
    private final InterfaceC83974a<ProductFlavourFeatureConfig> productFlavourFeatureConfigProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public GlobalNavHeaderFactoryImpl_Factory(InterfaceC83974a<GlobalNavLobProvider> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a4) {
        this.lobProvider = interfaceC83974a;
        this.tnLEvaluatorProvider = interfaceC83974a2;
        this.stringSourceProvider = interfaceC83974a3;
        this.productFlavourFeatureConfigProvider = interfaceC83974a4;
    }

    public static GlobalNavHeaderFactoryImpl_Factory create(InterfaceC83974a<GlobalNavLobProvider> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a4) {
        return new GlobalNavHeaderFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static GlobalNavHeaderFactoryImpl newInstance(GlobalNavLobProvider globalNavLobProvider, TnLEvaluator tnLEvaluator, StringSource stringSource, ProductFlavourFeatureConfig productFlavourFeatureConfig) {
        return new GlobalNavHeaderFactoryImpl(globalNavLobProvider, tnLEvaluator, stringSource, productFlavourFeatureConfig);
    }

    @Override // xt3.InterfaceC83974a
    public GlobalNavHeaderFactoryImpl get() {
        return newInstance(this.lobProvider.get(), this.tnLEvaluatorProvider.get(), this.stringSourceProvider.get(), this.productFlavourFeatureConfigProvider.get());
    }
}
