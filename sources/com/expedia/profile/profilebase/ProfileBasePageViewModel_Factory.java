package com.expedia.profile.profilebase;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileBasePageViewModel_Factory implements InterfaceC86007c<ProfileBasePageViewModel> {

    public static final class InstanceHolder {
        private static final ProfileBasePageViewModel_Factory INSTANCE = new ProfileBasePageViewModel_Factory();

        private InstanceHolder() {
        }
    }

    public static ProfileBasePageViewModel_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ProfileBasePageViewModel newInstance() {
        return new ProfileBasePageViewModel();
    }

    @Override // xt3.InterfaceC83974a
    public ProfileBasePageViewModel get() {
        return newInstance();
    }
}
