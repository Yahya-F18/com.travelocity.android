package com.expedia.bookings.launch.reward;

import com.expedia.bookings.featureconfig.BaseFeatureConfiguration;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LaunchRewardTracking_Factory implements InterfaceC86007c<LaunchRewardTracking> {
    private final InterfaceC83974a<BaseFeatureConfiguration> featureConfigurationProvider;

    public LaunchRewardTracking_Factory(InterfaceC83974a<BaseFeatureConfiguration> interfaceC83974a) {
        this.featureConfigurationProvider = interfaceC83974a;
    }

    public static LaunchRewardTracking_Factory create(InterfaceC83974a<BaseFeatureConfiguration> interfaceC83974a) {
        return new LaunchRewardTracking_Factory(interfaceC83974a);
    }

    public static LaunchRewardTracking newInstance(BaseFeatureConfiguration baseFeatureConfiguration) {
        return new LaunchRewardTracking(baseFeatureConfiguration);
    }

    @Override // xt3.InterfaceC83974a
    public LaunchRewardTracking get() {
        return newInstance(this.featureConfigurationProvider.get());
    }
}
