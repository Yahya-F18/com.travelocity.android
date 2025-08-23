package com.expedia.bookings.loyalty.onboarding;

import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingRepository;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UniversalOnboardingContextualSection_Factory implements InterfaceC86007c<UniversalOnboardingContextualSection> {
    private final InterfaceC83974a<UniversalOnboardingRepository> universalOnboaringRepositoryProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public UniversalOnboardingContextualSection_Factory(InterfaceC83974a<IUserStateManager> interfaceC83974a, InterfaceC83974a<UniversalOnboardingRepository> interfaceC83974a2) {
        this.userStateManagerProvider = interfaceC83974a;
        this.universalOnboaringRepositoryProvider = interfaceC83974a2;
    }

    public static UniversalOnboardingContextualSection_Factory create(InterfaceC83974a<IUserStateManager> interfaceC83974a, InterfaceC83974a<UniversalOnboardingRepository> interfaceC83974a2) {
        return new UniversalOnboardingContextualSection_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static UniversalOnboardingContextualSection newInstance(IUserStateManager iUserStateManager, UniversalOnboardingRepository universalOnboardingRepository) {
        return new UniversalOnboardingContextualSection(iUserStateManager, universalOnboardingRepository);
    }

    @Override // xt3.InterfaceC83974a
    public UniversalOnboardingContextualSection get() {
        return newInstance(this.userStateManagerProvider.get(), this.universalOnboaringRepositoryProvider.get());
    }
}
