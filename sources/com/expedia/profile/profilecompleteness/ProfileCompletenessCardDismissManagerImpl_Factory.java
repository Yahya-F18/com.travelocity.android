package com.expedia.profile.profilecompleteness;

import com.expedia.util.SystemTimeSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileCompletenessCardDismissManagerImpl_Factory implements InterfaceC86007c<ProfileCompletenessCardDismissManagerImpl> {
    private final InterfaceC83974a<ProfileCompletenessRepo> repoProvider;
    private final InterfaceC83974a<SystemTimeSource> systemTimeSourceProvider;

    public ProfileCompletenessCardDismissManagerImpl_Factory(InterfaceC83974a<ProfileCompletenessRepo> interfaceC83974a, InterfaceC83974a<SystemTimeSource> interfaceC83974a2) {
        this.repoProvider = interfaceC83974a;
        this.systemTimeSourceProvider = interfaceC83974a2;
    }

    public static ProfileCompletenessCardDismissManagerImpl_Factory create(InterfaceC83974a<ProfileCompletenessRepo> interfaceC83974a, InterfaceC83974a<SystemTimeSource> interfaceC83974a2) {
        return new ProfileCompletenessCardDismissManagerImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static ProfileCompletenessCardDismissManagerImpl newInstance(ProfileCompletenessRepo profileCompletenessRepo, SystemTimeSource systemTimeSource) {
        return new ProfileCompletenessCardDismissManagerImpl(profileCompletenessRepo, systemTimeSource);
    }

    @Override // xt3.InterfaceC83974a
    public ProfileCompletenessCardDismissManagerImpl get() {
        return newInstance(this.repoProvider.get(), this.systemTimeSourceProvider.get());
    }
}
