package com.expedia.bookings.engagement.appUpgrade;

import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppUpgradeResourcesProvider_Factory implements InterfaceC86007c<AppUpgradeResourcesProvider> {
    private final InterfaceC83974a<BuildConfigProvider> brandProvider;

    public AppUpgradeResourcesProvider_Factory(InterfaceC83974a<BuildConfigProvider> interfaceC83974a) {
        this.brandProvider = interfaceC83974a;
    }

    public static AppUpgradeResourcesProvider_Factory create(InterfaceC83974a<BuildConfigProvider> interfaceC83974a) {
        return new AppUpgradeResourcesProvider_Factory(interfaceC83974a);
    }

    public static AppUpgradeResourcesProvider newInstance(BuildConfigProvider buildConfigProvider) {
        return new AppUpgradeResourcesProvider(buildConfigProvider);
    }

    @Override // xt3.InterfaceC83974a
    public AppUpgradeResourcesProvider get() {
        return newInstance(this.brandProvider.get());
    }
}
