package com.expedia.bookings.androidcommon.searchentry;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class SearchEntryLobBlockComposer_Factory implements InterfaceC86007c<SearchEntryLobBlockComposer> {
    private final InterfaceC83974a<ProductSelectorActionFactory> actionFactoryProvider;
    private final InterfaceC83974a<AppGlobalNavItemFactory> globalNavItemFactoryProvider;
    private final InterfaceC83974a<GlobalNavLobProvider> lobProvider;
    private final InterfaceC83974a<ProductFlavourFeatureConfig> productFlavourFeatureConfigProvider;
    private final InterfaceC83974a<ProductSelectorHelper> productSelectorHelperProvider;
    private final InterfaceC83974a<ProductSelectorMapper> productSelectorMapperProvider;

    public SearchEntryLobBlockComposer_Factory(InterfaceC83974a<ProductSelectorMapper> interfaceC83974a, InterfaceC83974a<ProductSelectorActionFactory> interfaceC83974a2, InterfaceC83974a<GlobalNavLobProvider> interfaceC83974a3, InterfaceC83974a<ProductSelectorHelper> interfaceC83974a4, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a5, InterfaceC83974a<AppGlobalNavItemFactory> interfaceC83974a6) {
        this.productSelectorMapperProvider = interfaceC83974a;
        this.actionFactoryProvider = interfaceC83974a2;
        this.lobProvider = interfaceC83974a3;
        this.productSelectorHelperProvider = interfaceC83974a4;
        this.productFlavourFeatureConfigProvider = interfaceC83974a5;
        this.globalNavItemFactoryProvider = interfaceC83974a6;
    }

    public static SearchEntryLobBlockComposer_Factory create(InterfaceC83974a<ProductSelectorMapper> interfaceC83974a, InterfaceC83974a<ProductSelectorActionFactory> interfaceC83974a2, InterfaceC83974a<GlobalNavLobProvider> interfaceC83974a3, InterfaceC83974a<ProductSelectorHelper> interfaceC83974a4, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a5, InterfaceC83974a<AppGlobalNavItemFactory> interfaceC83974a6) {
        return new SearchEntryLobBlockComposer_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static SearchEntryLobBlockComposer newInstance(ProductSelectorMapper productSelectorMapper, ProductSelectorActionFactory productSelectorActionFactory, GlobalNavLobProvider globalNavLobProvider, ProductSelectorHelper productSelectorHelper, ProductFlavourFeatureConfig productFlavourFeatureConfig, AppGlobalNavItemFactory appGlobalNavItemFactory) {
        return new SearchEntryLobBlockComposer(productSelectorMapper, productSelectorActionFactory, globalNavLobProvider, productSelectorHelper, productFlavourFeatureConfig, appGlobalNavItemFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SearchEntryLobBlockComposer get() {
        return newInstance(this.productSelectorMapperProvider.get(), this.actionFactoryProvider.get(), this.lobProvider.get(), this.productSelectorHelperProvider.get(), this.productFlavourFeatureConfigProvider.get(), this.globalNavItemFactoryProvider.get());
    }
}
