package com.expedia.profile.fragment;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileNavigationViewModel_Factory implements InterfaceC86007c<ProfileNavigationViewModel> {

    public static final class InstanceHolder {
        private static final ProfileNavigationViewModel_Factory INSTANCE = new ProfileNavigationViewModel_Factory();

        private InstanceHolder() {
        }
    }

    public static ProfileNavigationViewModel_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ProfileNavigationViewModel newInstance() {
        return new ProfileNavigationViewModel();
    }

    @Override // xt3.InterfaceC83974a
    public ProfileNavigationViewModel get() {
        return newInstance();
    }
}
