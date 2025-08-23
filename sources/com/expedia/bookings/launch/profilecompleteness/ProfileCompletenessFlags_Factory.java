package com.expedia.bookings.launch.profilecompleteness;

import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ProfileCompletenessFlags_Factory implements InterfaceC86007c<ProfileCompletenessFlags> {
    private final InterfaceC83974a<PersistenceProvider> persistenceProvider;

    public ProfileCompletenessFlags_Factory(InterfaceC83974a<PersistenceProvider> interfaceC83974a) {
        this.persistenceProvider = interfaceC83974a;
    }

    public static ProfileCompletenessFlags_Factory create(InterfaceC83974a<PersistenceProvider> interfaceC83974a) {
        return new ProfileCompletenessFlags_Factory(interfaceC83974a);
    }

    public static ProfileCompletenessFlags newInstance(PersistenceProvider persistenceProvider) {
        return new ProfileCompletenessFlags(persistenceProvider);
    }

    @Override // xt3.InterfaceC83974a
    public ProfileCompletenessFlags get() {
        return newInstance(this.persistenceProvider.get());
    }
}
