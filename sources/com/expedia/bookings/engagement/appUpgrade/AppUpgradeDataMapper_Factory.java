package com.expedia.bookings.engagement.appUpgrade;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppUpgradeDataMapper_Factory implements InterfaceC86007c<AppUpgradeDataMapper> {

    public static final class InstanceHolder {
        private static final AppUpgradeDataMapper_Factory INSTANCE = new AppUpgradeDataMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static AppUpgradeDataMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AppUpgradeDataMapper newInstance() {
        return new AppUpgradeDataMapper();
    }

    @Override // xt3.InterfaceC83974a
    public AppUpgradeDataMapper get() {
        return newInstance();
    }
}
