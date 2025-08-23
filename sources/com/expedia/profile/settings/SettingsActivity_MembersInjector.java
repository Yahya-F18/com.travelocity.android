package com.expedia.profile.settings;

import androidx.view.C4095g1;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes6.dex */
public final class SettingsActivity_MembersInjector implements InterfaceC53110b<SettingsActivity> {
    private final InterfaceC83974a<C4095g1.c> viewModelProvider;

    public SettingsActivity_MembersInjector(InterfaceC83974a<C4095g1.c> interfaceC83974a) {
        this.viewModelProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<SettingsActivity> create(InterfaceC83974a<C4095g1.c> interfaceC83974a) {
        return new SettingsActivity_MembersInjector(interfaceC83974a);
    }

    public static void injectViewModelProvider(SettingsActivity settingsActivity, C4095g1.c cVar) {
        settingsActivity.viewModelProvider = cVar;
    }

    public void injectMembers(SettingsActivity settingsActivity) {
        injectViewModelProvider(settingsActivity, this.viewModelProvider.get());
    }
}
