package com.expedia.bookings.storefront.searchentry;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class GlobalNavLobProviderImpl_Factory implements InterfaceC86007c<GlobalNavLobProviderImpl> {
    private final InterfaceC83974a<FeatureSource> featureSourceProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<BaseFeatureConfigurationInterface> productFlavorFeatureConfigurationProvider;

    public GlobalNavLobProviderImpl_Factory(InterfaceC83974a<PointOfSaleSource> interfaceC83974a, InterfaceC83974a<BaseFeatureConfigurationInterface> interfaceC83974a2, InterfaceC83974a<FeatureSource> interfaceC83974a3) {
        this.pointOfSaleSourceProvider = interfaceC83974a;
        this.productFlavorFeatureConfigurationProvider = interfaceC83974a2;
        this.featureSourceProvider = interfaceC83974a3;
    }

    public static GlobalNavLobProviderImpl_Factory create(InterfaceC83974a<PointOfSaleSource> interfaceC83974a, InterfaceC83974a<BaseFeatureConfigurationInterface> interfaceC83974a2, InterfaceC83974a<FeatureSource> interfaceC83974a3) {
        return new GlobalNavLobProviderImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static GlobalNavLobProviderImpl newInstance(PointOfSaleSource pointOfSaleSource, BaseFeatureConfigurationInterface baseFeatureConfigurationInterface, FeatureSource featureSource) {
        return new GlobalNavLobProviderImpl(pointOfSaleSource, baseFeatureConfigurationInterface, featureSource);
    }

    @Override // xt3.InterfaceC83974a
    public GlobalNavLobProviderImpl get() {
        return newInstance(this.pointOfSaleSourceProvider.get(), this.productFlavorFeatureConfigurationProvider.get(), this.featureSourceProvider.get());
    }
}
