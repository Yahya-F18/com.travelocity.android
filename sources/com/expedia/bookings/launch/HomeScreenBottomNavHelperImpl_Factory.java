package com.expedia.bookings.launch;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.featureconfig.BaseFeatureConfiguration;
import com.expedia.communications.inbox.CommunicationCenterBucketingUtil;
import com.expedia.search.utils.SearchFormHelper;
import sg3.C68683b;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HomeScreenBottomNavHelperImpl_Factory implements InterfaceC86007c<HomeScreenBottomNavHelperImpl> {
    private final InterfaceC83974a<BaseFeatureConfiguration> baseFeatureConfigurationProvider;
    private final InterfaceC83974a<CommunicationCenterBucketingUtil> communicationCenterBucketingUtilProvider;
    private final InterfaceC83974a<C68683b> discoverTabBucketingUtilProvider;
    private final InterfaceC83974a<ProductFlavourFeatureConfig> productFlavourFeatureConfigProvider;
    private final InterfaceC83974a<SearchFormHelper> searchFormHelperProvider;

    public HomeScreenBottomNavHelperImpl_Factory(InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a, InterfaceC83974a<BaseFeatureConfiguration> interfaceC83974a2, InterfaceC83974a<CommunicationCenterBucketingUtil> interfaceC83974a3, InterfaceC83974a<SearchFormHelper> interfaceC83974a4, InterfaceC83974a<C68683b> interfaceC83974a5) {
        this.productFlavourFeatureConfigProvider = interfaceC83974a;
        this.baseFeatureConfigurationProvider = interfaceC83974a2;
        this.communicationCenterBucketingUtilProvider = interfaceC83974a3;
        this.searchFormHelperProvider = interfaceC83974a4;
        this.discoverTabBucketingUtilProvider = interfaceC83974a5;
    }

    public static HomeScreenBottomNavHelperImpl_Factory create(InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a, InterfaceC83974a<BaseFeatureConfiguration> interfaceC83974a2, InterfaceC83974a<CommunicationCenterBucketingUtil> interfaceC83974a3, InterfaceC83974a<SearchFormHelper> interfaceC83974a4, InterfaceC83974a<C68683b> interfaceC83974a5) {
        return new HomeScreenBottomNavHelperImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static HomeScreenBottomNavHelperImpl newInstance(ProductFlavourFeatureConfig productFlavourFeatureConfig, BaseFeatureConfiguration baseFeatureConfiguration, CommunicationCenterBucketingUtil communicationCenterBucketingUtil, SearchFormHelper searchFormHelper, C68683b c68683b) {
        return new HomeScreenBottomNavHelperImpl(productFlavourFeatureConfig, baseFeatureConfiguration, communicationCenterBucketingUtil, searchFormHelper, c68683b);
    }

    @Override // xt3.InterfaceC83974a
    public HomeScreenBottomNavHelperImpl get() {
        return newInstance(this.productFlavourFeatureConfigProvider.get(), this.baseFeatureConfigurationProvider.get(), this.communicationCenterBucketingUtilProvider.get(), this.searchFormHelperProvider.get(), this.discoverTabBucketingUtilProvider.get());
    }
}
