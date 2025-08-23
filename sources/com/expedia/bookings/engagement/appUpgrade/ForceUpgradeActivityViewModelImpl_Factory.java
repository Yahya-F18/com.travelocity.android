package com.expedia.bookings.engagement.appUpgrade;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ForceUpgradeActivityViewModelImpl_Factory implements InterfaceC86007c<ForceUpgradeActivityViewModelImpl> {
    private final InterfaceC83974a<AppUpgradeResourcesProvider> appUpgradeResourcesProvider;
    private final InterfaceC83974a<AppUpgradeSessionStore> appUpgradeSessionStoreProvider;

    public ForceUpgradeActivityViewModelImpl_Factory(InterfaceC83974a<AppUpgradeSessionStore> interfaceC83974a, InterfaceC83974a<AppUpgradeResourcesProvider> interfaceC83974a2) {
        this.appUpgradeSessionStoreProvider = interfaceC83974a;
        this.appUpgradeResourcesProvider = interfaceC83974a2;
    }

    public static ForceUpgradeActivityViewModelImpl_Factory create(InterfaceC83974a<AppUpgradeSessionStore> interfaceC83974a, InterfaceC83974a<AppUpgradeResourcesProvider> interfaceC83974a2) {
        return new ForceUpgradeActivityViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static ForceUpgradeActivityViewModelImpl newInstance(AppUpgradeSessionStore appUpgradeSessionStore, AppUpgradeResourcesProvider appUpgradeResourcesProvider) {
        return new ForceUpgradeActivityViewModelImpl(appUpgradeSessionStore, appUpgradeResourcesProvider);
    }

    @Override // xt3.InterfaceC83974a
    public ForceUpgradeActivityViewModelImpl get() {
        return newInstance(this.appUpgradeSessionStoreProvider.get(), this.appUpgradeResourcesProvider.get());
    }
}
