package com.expedia.bookings.storefront.signin;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.utils.ResourceFinder;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class SignInPromptItemFactoryImpl_Factory implements InterfaceC86007c<SignInPromptItemFactoryImpl> {
    private final InterfaceC83974a<ABTestEvaluator> abTestEvaluatorProvider;
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<ProductFlavourFeatureConfig> productFlavourFeatureConfigProvider;
    private final InterfaceC83974a<ResourceFinder> resourceFinderProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public SignInPromptItemFactoryImpl_Factory(InterfaceC83974a<ABTestEvaluator> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<BuildConfigProvider> interfaceC83974a3, InterfaceC83974a<ResourceFinder> interfaceC83974a4, InterfaceC83974a<TnLEvaluator> interfaceC83974a5, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a6) {
        this.abTestEvaluatorProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
        this.buildConfigProvider = interfaceC83974a3;
        this.resourceFinderProvider = interfaceC83974a4;
        this.tnLEvaluatorProvider = interfaceC83974a5;
        this.productFlavourFeatureConfigProvider = interfaceC83974a6;
    }

    public static SignInPromptItemFactoryImpl_Factory create(InterfaceC83974a<ABTestEvaluator> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<BuildConfigProvider> interfaceC83974a3, InterfaceC83974a<ResourceFinder> interfaceC83974a4, InterfaceC83974a<TnLEvaluator> interfaceC83974a5, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a6) {
        return new SignInPromptItemFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static SignInPromptItemFactoryImpl newInstance(ABTestEvaluator aBTestEvaluator, StringSource stringSource, BuildConfigProvider buildConfigProvider, ResourceFinder resourceFinder, TnLEvaluator tnLEvaluator, ProductFlavourFeatureConfig productFlavourFeatureConfig) {
        return new SignInPromptItemFactoryImpl(aBTestEvaluator, stringSource, buildConfigProvider, resourceFinder, tnLEvaluator, productFlavourFeatureConfig);
    }

    @Override // xt3.InterfaceC83974a
    public SignInPromptItemFactoryImpl get() {
        return newInstance(this.abTestEvaluatorProvider.get(), this.stringSourceProvider.get(), this.buildConfigProvider.get(), this.resourceFinderProvider.get(), this.tnLEvaluatorProvider.get(), this.productFlavourFeatureConfigProvider.get());
    }
}
