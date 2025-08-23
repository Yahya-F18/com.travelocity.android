package com.expedia.util;

import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ForceEnableFeatureFlagHelper_Factory implements InterfaceC86007c<ForceEnableFeatureFlagHelper> {
    private final InterfaceC83974a<PersistenceProvider> persistenceProvider;

    public ForceEnableFeatureFlagHelper_Factory(InterfaceC83974a<PersistenceProvider> interfaceC83974a) {
        this.persistenceProvider = interfaceC83974a;
    }

    public static ForceEnableFeatureFlagHelper_Factory create(InterfaceC83974a<PersistenceProvider> interfaceC83974a) {
        return new ForceEnableFeatureFlagHelper_Factory(interfaceC83974a);
    }

    public static ForceEnableFeatureFlagHelper newInstance(PersistenceProvider persistenceProvider) {
        return new ForceEnableFeatureFlagHelper(persistenceProvider);
    }

    @Override // xt3.InterfaceC83974a
    public ForceEnableFeatureFlagHelper get() {
        return newInstance(this.persistenceProvider.get());
    }
}
