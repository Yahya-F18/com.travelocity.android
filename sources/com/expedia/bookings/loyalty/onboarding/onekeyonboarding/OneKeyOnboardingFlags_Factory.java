package com.expedia.bookings.loyalty.onboarding.onekeyonboarding;

import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class OneKeyOnboardingFlags_Factory implements InterfaceC86007c<OneKeyOnboardingFlags> {
    private final InterfaceC83974a<PersistenceProvider> persistenceProvider;

    public OneKeyOnboardingFlags_Factory(InterfaceC83974a<PersistenceProvider> interfaceC83974a) {
        this.persistenceProvider = interfaceC83974a;
    }

    public static OneKeyOnboardingFlags_Factory create(InterfaceC83974a<PersistenceProvider> interfaceC83974a) {
        return new OneKeyOnboardingFlags_Factory(interfaceC83974a);
    }

    public static OneKeyOnboardingFlags newInstance(PersistenceProvider persistenceProvider) {
        return new OneKeyOnboardingFlags(persistenceProvider);
    }

    @Override // xt3.InterfaceC83974a
    public OneKeyOnboardingFlags get() {
        return newInstance(this.persistenceProvider.get());
    }
}
