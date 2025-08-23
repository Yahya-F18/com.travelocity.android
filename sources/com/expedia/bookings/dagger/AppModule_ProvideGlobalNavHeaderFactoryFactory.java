package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.globalnav.GlobalNavHeaderFactory;
import com.expedia.bookings.androidcommon.searchentry.GlobalNavLobProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideGlobalNavHeaderFactoryFactory implements InterfaceC86007c<GlobalNavHeaderFactory> {
    private final InterfaceC83974a<GlobalNavLobProvider> lobProvider;
    private final InterfaceC83974a<ProductFlavourFeatureConfig> productFlavourFeatureConfigProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public AppModule_ProvideGlobalNavHeaderFactoryFactory(InterfaceC83974a<GlobalNavLobProvider> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a4) {
        this.lobProvider = interfaceC83974a;
        this.tnLEvaluatorProvider = interfaceC83974a2;
        this.stringSourceProvider = interfaceC83974a3;
        this.productFlavourFeatureConfigProvider = interfaceC83974a4;
    }

    public static AppModule_ProvideGlobalNavHeaderFactoryFactory create(InterfaceC83974a<GlobalNavLobProvider> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a4) {
        return new AppModule_ProvideGlobalNavHeaderFactoryFactory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static GlobalNavHeaderFactory provideGlobalNavHeaderFactory(GlobalNavLobProvider globalNavLobProvider, TnLEvaluator tnLEvaluator, StringSource stringSource, ProductFlavourFeatureConfig productFlavourFeatureConfig) {
        return (GlobalNavHeaderFactory) C86010f.m270122e(AppModule.INSTANCE.provideGlobalNavHeaderFactory(globalNavLobProvider, tnLEvaluator, stringSource, productFlavourFeatureConfig));
    }

    @Override // xt3.InterfaceC83974a
    public GlobalNavHeaderFactory get() {
        return provideGlobalNavHeaderFactory(this.lobProvider.get(), this.tnLEvaluatorProvider.get(), this.stringSourceProvider.get(), this.productFlavourFeatureConfigProvider.get());
    }
}
