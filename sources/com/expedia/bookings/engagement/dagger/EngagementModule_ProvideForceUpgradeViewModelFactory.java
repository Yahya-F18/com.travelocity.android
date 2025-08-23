package com.expedia.bookings.engagement.dagger;

import com.expedia.bookings.engagement.appUpgrade.ForceUpgradeActivityViewModel;
import com.expedia.bookings.engagement.appUpgrade.ForceUpgradeActivityViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class EngagementModule_ProvideForceUpgradeViewModelFactory implements InterfaceC86007c<ForceUpgradeActivityViewModel> {
    private final InterfaceC83974a<ForceUpgradeActivityViewModelImpl> implProvider;
    private final EngagementModule module;

    public EngagementModule_ProvideForceUpgradeViewModelFactory(EngagementModule engagementModule, InterfaceC83974a<ForceUpgradeActivityViewModelImpl> interfaceC83974a) {
        this.module = engagementModule;
        this.implProvider = interfaceC83974a;
    }

    public static EngagementModule_ProvideForceUpgradeViewModelFactory create(EngagementModule engagementModule, InterfaceC83974a<ForceUpgradeActivityViewModelImpl> interfaceC83974a) {
        return new EngagementModule_ProvideForceUpgradeViewModelFactory(engagementModule, interfaceC83974a);
    }

    public static ForceUpgradeActivityViewModel provideForceUpgradeViewModel(EngagementModule engagementModule, ForceUpgradeActivityViewModelImpl forceUpgradeActivityViewModelImpl) {
        return (ForceUpgradeActivityViewModel) C86010f.m270122e(engagementModule.provideForceUpgradeViewModel(forceUpgradeActivityViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ForceUpgradeActivityViewModel get() {
        return provideForceUpgradeViewModel(this.module, this.implProvider.get());
    }
}
