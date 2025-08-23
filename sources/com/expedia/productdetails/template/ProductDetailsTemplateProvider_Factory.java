package com.expedia.productdetails.template;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.productdetails.template.repository.ProductDetailsTemplateRepository;
import xj0.C83040c;
import xj0.InterfaceC83041d;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProductDetailsTemplateProvider_Factory implements InterfaceC86007c<ProductDetailsTemplateProvider> {
    private final InterfaceC83974a<ProductFlavourFeatureConfig> configProvider;
    private final InterfaceC83974a<ProductDetailsTemplateRepository> repositoryProvider;
    private final InterfaceC83974a<C83040c> staticTemplateDataSourceProvider;
    private final InterfaceC83974a<InterfaceC83041d> templateDataProvider;

    public ProductDetailsTemplateProvider_Factory(InterfaceC83974a<InterfaceC83041d> interfaceC83974a, InterfaceC83974a<C83040c> interfaceC83974a2, InterfaceC83974a<ProductDetailsTemplateRepository> interfaceC83974a3, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a4) {
        this.templateDataProvider = interfaceC83974a;
        this.staticTemplateDataSourceProvider = interfaceC83974a2;
        this.repositoryProvider = interfaceC83974a3;
        this.configProvider = interfaceC83974a4;
    }

    public static ProductDetailsTemplateProvider_Factory create(InterfaceC83974a<InterfaceC83041d> interfaceC83974a, InterfaceC83974a<C83040c> interfaceC83974a2, InterfaceC83974a<ProductDetailsTemplateRepository> interfaceC83974a3, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a4) {
        return new ProductDetailsTemplateProvider_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static ProductDetailsTemplateProvider newInstance(InterfaceC83041d interfaceC83041d, C83040c c83040c, ProductDetailsTemplateRepository productDetailsTemplateRepository, ProductFlavourFeatureConfig productFlavourFeatureConfig) {
        return new ProductDetailsTemplateProvider(interfaceC83041d, c83040c, productDetailsTemplateRepository, productFlavourFeatureConfig);
    }

    @Override // xt3.InterfaceC83974a
    public ProductDetailsTemplateProvider get() {
        return newInstance(this.templateDataProvider.get(), this.staticTemplateDataSourceProvider.get(), this.repositoryProvider.get(), this.configProvider.get());
    }
}
