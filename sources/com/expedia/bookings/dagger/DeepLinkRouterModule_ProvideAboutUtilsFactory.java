package com.expedia.bookings.dagger;

import android.content.Context;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.utils.AboutUtils;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DeepLinkRouterModule_ProvideAboutUtilsFactory implements InterfaceC86007c<AboutUtils> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final DeepLinkRouterModule module;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<ProductFlavourFeatureConfig> productFlavourFeatureConfigProvider;

    public DeepLinkRouterModule_ProvideAboutUtilsFactory(DeepLinkRouterModule deepLinkRouterModule, InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a3, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a4) {
        this.module = deepLinkRouterModule;
        this.contextProvider = interfaceC83974a;
        this.pointOfSaleSourceProvider = interfaceC83974a2;
        this.productFlavourFeatureConfigProvider = interfaceC83974a3;
        this.endpointProvider = interfaceC83974a4;
    }

    public static DeepLinkRouterModule_ProvideAboutUtilsFactory create(DeepLinkRouterModule deepLinkRouterModule, InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a3, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a4) {
        return new DeepLinkRouterModule_ProvideAboutUtilsFactory(deepLinkRouterModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static AboutUtils provideAboutUtils(DeepLinkRouterModule deepLinkRouterModule, Context context, PointOfSaleSource pointOfSaleSource, ProductFlavourFeatureConfig productFlavourFeatureConfig, EndpointProviderInterface endpointProviderInterface) {
        return (AboutUtils) C86010f.m270122e(deepLinkRouterModule.provideAboutUtils(context, pointOfSaleSource, productFlavourFeatureConfig, endpointProviderInterface));
    }

    @Override // xt3.InterfaceC83974a
    public AboutUtils get() {
        return provideAboutUtils(this.module, this.contextProvider.get(), this.pointOfSaleSourceProvider.get(), this.productFlavourFeatureConfigProvider.get(), this.endpointProvider.get());
    }
}
