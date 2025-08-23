package com.expedia.bookings.loyalty.onboarding.oneidentityonboarding;

import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class OneIdentityOnboardingFlagsImpl_Factory implements InterfaceC86007c<OneIdentityOnboardingFlagsImpl> {
    private final InterfaceC83974a<PersistenceProvider> persistenceProvider;

    public OneIdentityOnboardingFlagsImpl_Factory(InterfaceC83974a<PersistenceProvider> interfaceC83974a) {
        this.persistenceProvider = interfaceC83974a;
    }

    public static OneIdentityOnboardingFlagsImpl_Factory create(InterfaceC83974a<PersistenceProvider> interfaceC83974a) {
        return new OneIdentityOnboardingFlagsImpl_Factory(interfaceC83974a);
    }

    public static OneIdentityOnboardingFlagsImpl newInstance(PersistenceProvider persistenceProvider) {
        return new OneIdentityOnboardingFlagsImpl(persistenceProvider);
    }

    @Override // xt3.InterfaceC83974a
    public OneIdentityOnboardingFlagsImpl get() {
        return newInstance(this.persistenceProvider.get());
    }
}
