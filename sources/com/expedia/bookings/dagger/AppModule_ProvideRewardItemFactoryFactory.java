package com.expedia.bookings.dagger;

import com.expedia.bookings.storefront.rewards.LaunchRewardsDataItemFactory;
import com.expedia.bookings.storefront.rewards.LaunchRewardsDataItemFactoryImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideRewardItemFactoryFactory implements InterfaceC86007c<LaunchRewardsDataItemFactory> {
    private final InterfaceC83974a<LaunchRewardsDataItemFactoryImpl> implProvider;

    public AppModule_ProvideRewardItemFactoryFactory(InterfaceC83974a<LaunchRewardsDataItemFactoryImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideRewardItemFactoryFactory create(InterfaceC83974a<LaunchRewardsDataItemFactoryImpl> interfaceC83974a) {
        return new AppModule_ProvideRewardItemFactoryFactory(interfaceC83974a);
    }

    public static LaunchRewardsDataItemFactory provideRewardItemFactory(LaunchRewardsDataItemFactoryImpl launchRewardsDataItemFactoryImpl) {
        return (LaunchRewardsDataItemFactory) C86010f.m270122e(AppModule.INSTANCE.provideRewardItemFactory(launchRewardsDataItemFactoryImpl));
    }

    @Override // xt3.InterfaceC83974a
    public LaunchRewardsDataItemFactory get() {
        return provideRewardItemFactory(this.implProvider.get());
    }
}
