package com.expedia.profile.settings;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SettingsActivityViewModel_Factory implements InterfaceC86007c<SettingsActivityViewModel> {

    public static final class InstanceHolder {
        private static final SettingsActivityViewModel_Factory INSTANCE = new SettingsActivityViewModel_Factory();

        private InstanceHolder() {
        }
    }

    public static SettingsActivityViewModel_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SettingsActivityViewModel newInstance() {
        return new SettingsActivityViewModel();
    }

    @Override // xt3.InterfaceC83974a
    public SettingsActivityViewModel get() {
        return newInstance();
    }
}
