package com.expedia.bookings.androidcommon.util;

import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class ForceBucketPreferencesHelper_Factory implements InterfaceC86007c<ForceBucketPreferencesHelper> {
    private final InterfaceC83974a<PersistenceProvider> forceBucketPersistenceProvider;

    public ForceBucketPreferencesHelper_Factory(InterfaceC83974a<PersistenceProvider> interfaceC83974a) {
        this.forceBucketPersistenceProvider = interfaceC83974a;
    }

    public static ForceBucketPreferencesHelper_Factory create(InterfaceC83974a<PersistenceProvider> interfaceC83974a) {
        return new ForceBucketPreferencesHelper_Factory(interfaceC83974a);
    }

    public static ForceBucketPreferencesHelper newInstance(PersistenceProvider persistenceProvider) {
        return new ForceBucketPreferencesHelper(persistenceProvider);
    }

    @Override // xt3.InterfaceC83974a
    public ForceBucketPreferencesHelper get() {
        return newInstance(this.forceBucketPersistenceProvider.get());
    }
}
