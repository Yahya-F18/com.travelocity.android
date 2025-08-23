package com.expedia.bookings.activity;

import com.expedia.bookings.engagement.appUpgrade.ForceUpgradeActivityViewModel;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes3.dex */
public final class ForceUpgradeActivity_MembersInjector implements InterfaceC53110b<ForceUpgradeActivity> {
    private final InterfaceC83974a<ForceUpgradeActivityViewModel> viewModelProvider;

    public ForceUpgradeActivity_MembersInjector(InterfaceC83974a<ForceUpgradeActivityViewModel> interfaceC83974a) {
        this.viewModelProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<ForceUpgradeActivity> create(InterfaceC83974a<ForceUpgradeActivityViewModel> interfaceC83974a) {
        return new ForceUpgradeActivity_MembersInjector(interfaceC83974a);
    }

    public static void injectViewModel(ForceUpgradeActivity forceUpgradeActivity, ForceUpgradeActivityViewModel forceUpgradeActivityViewModel) {
        forceUpgradeActivity.viewModel = forceUpgradeActivityViewModel;
    }

    public void injectMembers(ForceUpgradeActivity forceUpgradeActivity) {
        injectViewModel(forceUpgradeActivity, this.viewModelProvider.get());
    }
}
