package com.expedia.packages.hotels.details;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.utils.LoyaltyUtil;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesHotelDetailFragmentModule_ProvideLoyaltyUtilFactory implements InterfaceC86007c<LoyaltyUtil> {
    private final PackagesHotelDetailFragmentModule module;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<ProductFlavourFeatureConfig> productFeatureConfigurationProvider;

    public PackagesHotelDetailFragmentModule_ProvideLoyaltyUtilFactory(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, InterfaceC83974a<PointOfSaleSource> interfaceC83974a, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a2) {
        this.module = packagesHotelDetailFragmentModule;
        this.pointOfSaleSourceProvider = interfaceC83974a;
        this.productFeatureConfigurationProvider = interfaceC83974a2;
    }

    public static PackagesHotelDetailFragmentModule_ProvideLoyaltyUtilFactory create(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, InterfaceC83974a<PointOfSaleSource> interfaceC83974a, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a2) {
        return new PackagesHotelDetailFragmentModule_ProvideLoyaltyUtilFactory(packagesHotelDetailFragmentModule, interfaceC83974a, interfaceC83974a2);
    }

    public static LoyaltyUtil provideLoyaltyUtil(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, PointOfSaleSource pointOfSaleSource, ProductFlavourFeatureConfig productFlavourFeatureConfig) {
        return (LoyaltyUtil) C86010f.m270122e(packagesHotelDetailFragmentModule.provideLoyaltyUtil(pointOfSaleSource, productFlavourFeatureConfig));
    }

    @Override // xt3.InterfaceC83974a
    public LoyaltyUtil get() {
        return provideLoyaltyUtil(this.module, this.pointOfSaleSourceProvider.get(), this.productFeatureConfigurationProvider.get());
    }
}
