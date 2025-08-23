package com.expedia.bookings.storefront.rewards;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.featureconfig.BaseFeatureConfiguration;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class LaunchRewardsDataItemFactoryImpl_Factory implements InterfaceC86007c<LaunchRewardsDataItemFactoryImpl> {
    private final InterfaceC83974a<BaseFeatureConfiguration> featureConfigurationProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public LaunchRewardsDataItemFactoryImpl_Factory(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2, InterfaceC83974a<BaseFeatureConfiguration> interfaceC83974a3) {
        this.stringSourceProvider = interfaceC83974a;
        this.pointOfSaleSourceProvider = interfaceC83974a2;
        this.featureConfigurationProvider = interfaceC83974a3;
    }

    public static LaunchRewardsDataItemFactoryImpl_Factory create(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2, InterfaceC83974a<BaseFeatureConfiguration> interfaceC83974a3) {
        return new LaunchRewardsDataItemFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static LaunchRewardsDataItemFactoryImpl newInstance(StringSource stringSource, PointOfSaleSource pointOfSaleSource, BaseFeatureConfiguration baseFeatureConfiguration) {
        return new LaunchRewardsDataItemFactoryImpl(stringSource, pointOfSaleSource, baseFeatureConfiguration);
    }

    @Override // xt3.InterfaceC83974a
    public LaunchRewardsDataItemFactoryImpl get() {
        return newInstance(this.stringSourceProvider.get(), this.pointOfSaleSourceProvider.get(), this.featureConfigurationProvider.get());
    }
}
