package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.featureconfig.BaseFeatureConfiguration;
import com.expedia.bookings.utils.LoyaltyUtil;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvideLoyaltyUtilFactory implements InterfaceC86007c<LoyaltyUtil> {
    private final HotelModule module;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<BaseFeatureConfiguration> productFeatureConfigurationProvider;

    public HotelModule_ProvideLoyaltyUtilFactory(HotelModule hotelModule, InterfaceC83974a<PointOfSaleSource> interfaceC83974a, InterfaceC83974a<BaseFeatureConfiguration> interfaceC83974a2) {
        this.module = hotelModule;
        this.pointOfSaleSourceProvider = interfaceC83974a;
        this.productFeatureConfigurationProvider = interfaceC83974a2;
    }

    public static HotelModule_ProvideLoyaltyUtilFactory create(HotelModule hotelModule, InterfaceC83974a<PointOfSaleSource> interfaceC83974a, InterfaceC83974a<BaseFeatureConfiguration> interfaceC83974a2) {
        return new HotelModule_ProvideLoyaltyUtilFactory(hotelModule, interfaceC83974a, interfaceC83974a2);
    }

    public static LoyaltyUtil provideLoyaltyUtil(HotelModule hotelModule, PointOfSaleSource pointOfSaleSource, BaseFeatureConfiguration baseFeatureConfiguration) {
        return (LoyaltyUtil) C86010f.m270122e(hotelModule.provideLoyaltyUtil(pointOfSaleSource, baseFeatureConfiguration));
    }

    @Override // xt3.InterfaceC83974a
    public LoyaltyUtil get() {
        return provideLoyaltyUtil(this.module, this.pointOfSaleSourceProvider.get(), this.productFeatureConfigurationProvider.get());
    }
}
