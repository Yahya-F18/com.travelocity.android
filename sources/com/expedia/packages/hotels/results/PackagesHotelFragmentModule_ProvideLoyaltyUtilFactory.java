package com.expedia.packages.hotels.results;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.utils.LoyaltyUtil;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesHotelFragmentModule_ProvideLoyaltyUtilFactory implements InterfaceC86007c<LoyaltyUtil> {
    private final PackagesHotelFragmentModule module;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<ProductFlavourFeatureConfig> productFeatureConfigurationProvider;

    public PackagesHotelFragmentModule_ProvideLoyaltyUtilFactory(PackagesHotelFragmentModule packagesHotelFragmentModule, InterfaceC83974a<PointOfSaleSource> interfaceC83974a, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a2) {
        this.module = packagesHotelFragmentModule;
        this.pointOfSaleSourceProvider = interfaceC83974a;
        this.productFeatureConfigurationProvider = interfaceC83974a2;
    }

    public static PackagesHotelFragmentModule_ProvideLoyaltyUtilFactory create(PackagesHotelFragmentModule packagesHotelFragmentModule, InterfaceC83974a<PointOfSaleSource> interfaceC83974a, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a2) {
        return new PackagesHotelFragmentModule_ProvideLoyaltyUtilFactory(packagesHotelFragmentModule, interfaceC83974a, interfaceC83974a2);
    }

    public static LoyaltyUtil provideLoyaltyUtil(PackagesHotelFragmentModule packagesHotelFragmentModule, PointOfSaleSource pointOfSaleSource, ProductFlavourFeatureConfig productFlavourFeatureConfig) {
        return (LoyaltyUtil) C86010f.m270122e(packagesHotelFragmentModule.provideLoyaltyUtil(pointOfSaleSource, productFlavourFeatureConfig));
    }

    @Override // xt3.InterfaceC83974a
    public LoyaltyUtil get() {
        return provideLoyaltyUtil(this.module, this.pointOfSaleSourceProvider.get(), this.productFeatureConfigurationProvider.get());
    }
}
