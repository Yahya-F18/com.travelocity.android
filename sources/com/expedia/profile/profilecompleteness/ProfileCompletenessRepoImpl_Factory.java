package com.expedia.profile.profilecompleteness;

import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileCompletenessRepoImpl_Factory implements InterfaceC86007c<ProfileCompletenessRepoImpl> {
    private final InterfaceC83974a<PersistenceProvider> persistenceProvider;

    public ProfileCompletenessRepoImpl_Factory(InterfaceC83974a<PersistenceProvider> interfaceC83974a) {
        this.persistenceProvider = interfaceC83974a;
    }

    public static ProfileCompletenessRepoImpl_Factory create(InterfaceC83974a<PersistenceProvider> interfaceC83974a) {
        return new ProfileCompletenessRepoImpl_Factory(interfaceC83974a);
    }

    public static ProfileCompletenessRepoImpl newInstance(PersistenceProvider persistenceProvider) {
        return new ProfileCompletenessRepoImpl(persistenceProvider);
    }

    @Override // xt3.InterfaceC83974a
    public ProfileCompletenessRepoImpl get() {
        return newInstance(this.persistenceProvider.get());
    }
}
