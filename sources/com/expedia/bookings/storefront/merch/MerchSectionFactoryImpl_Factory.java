package com.expedia.bookings.storefront.merch;

import com.expedia.bookings.androidcommon.merch.MerchItemFactory;
import com.expedia.bookings.androidcommon.merch.MerchStorefrontHelper;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class MerchSectionFactoryImpl_Factory implements InterfaceC86007c<MerchSectionFactoryImpl> {
    private final InterfaceC83974a<BaseFeatureConfigurationInterface> featureConfigurationProvider;
    private final InterfaceC83974a<MerchStorefrontHelper> helperProvider;
    private final InterfaceC83974a<MerchItemFactory> merchItemFactoryProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;

    public MerchSectionFactoryImpl_Factory(InterfaceC83974a<PointOfSaleSource> interfaceC83974a, InterfaceC83974a<BaseFeatureConfigurationInterface> interfaceC83974a2, InterfaceC83974a<MerchStorefrontHelper> interfaceC83974a3, InterfaceC83974a<MerchItemFactory> interfaceC83974a4) {
        this.pointOfSaleSourceProvider = interfaceC83974a;
        this.featureConfigurationProvider = interfaceC83974a2;
        this.helperProvider = interfaceC83974a3;
        this.merchItemFactoryProvider = interfaceC83974a4;
    }

    public static MerchSectionFactoryImpl_Factory create(InterfaceC83974a<PointOfSaleSource> interfaceC83974a, InterfaceC83974a<BaseFeatureConfigurationInterface> interfaceC83974a2, InterfaceC83974a<MerchStorefrontHelper> interfaceC83974a3, InterfaceC83974a<MerchItemFactory> interfaceC83974a4) {
        return new MerchSectionFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static MerchSectionFactoryImpl newInstance(PointOfSaleSource pointOfSaleSource, BaseFeatureConfigurationInterface baseFeatureConfigurationInterface, MerchStorefrontHelper merchStorefrontHelper, MerchItemFactory merchItemFactory) {
        return new MerchSectionFactoryImpl(pointOfSaleSource, baseFeatureConfigurationInterface, merchStorefrontHelper, merchItemFactory);
    }

    @Override // xt3.InterfaceC83974a
    public MerchSectionFactoryImpl get() {
        return newInstance(this.pointOfSaleSourceProvider.get(), this.featureConfigurationProvider.get(), this.helperProvider.get(), this.merchItemFactoryProvider.get());
    }
}
