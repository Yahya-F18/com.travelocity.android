package com.expedia.bookings.universallogin.oneidentityonboarding;

import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.loyalty.onboarding.oneidentityonboarding.OneIdentityOnboardingFlags;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class OneIdentityOnboardingSection_Factory implements InterfaceC86007c<OneIdentityOnboardingSection> {
    private final InterfaceC83974a<InterfaceC84103o0> mainScopeProvider;
    private final InterfaceC83974a<INavUtilsWrapper> navUtilsProvider;
    private final InterfaceC83974a<OneIdentityOnboardingFlags> oiOnboardingFlagsProvider;
    private final InterfaceC83974a<OneIdentityOnboardingService> serviceProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<IUserStateManager> userSateManagerProvider;

    public OneIdentityOnboardingSection_Factory(InterfaceC83974a<OneIdentityOnboardingService> interfaceC83974a, InterfaceC83974a<OneIdentityOnboardingFlags> interfaceC83974a2, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a3, InterfaceC83974a<IUserStateManager> interfaceC83974a4, InterfaceC83974a<SystemEventLogger> interfaceC83974a5, InterfaceC83974a<INavUtilsWrapper> interfaceC83974a6) {
        this.serviceProvider = interfaceC83974a;
        this.oiOnboardingFlagsProvider = interfaceC83974a2;
        this.mainScopeProvider = interfaceC83974a3;
        this.userSateManagerProvider = interfaceC83974a4;
        this.systemEventLoggerProvider = interfaceC83974a5;
        this.navUtilsProvider = interfaceC83974a6;
    }

    public static OneIdentityOnboardingSection_Factory create(InterfaceC83974a<OneIdentityOnboardingService> interfaceC83974a, InterfaceC83974a<OneIdentityOnboardingFlags> interfaceC83974a2, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a3, InterfaceC83974a<IUserStateManager> interfaceC83974a4, InterfaceC83974a<SystemEventLogger> interfaceC83974a5, InterfaceC83974a<INavUtilsWrapper> interfaceC83974a6) {
        return new OneIdentityOnboardingSection_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static OneIdentityOnboardingSection newInstance(OneIdentityOnboardingService oneIdentityOnboardingService, OneIdentityOnboardingFlags oneIdentityOnboardingFlags, InterfaceC84103o0 interfaceC84103o0, IUserStateManager iUserStateManager, SystemEventLogger systemEventLogger, INavUtilsWrapper iNavUtilsWrapper) {
        return new OneIdentityOnboardingSection(oneIdentityOnboardingService, oneIdentityOnboardingFlags, interfaceC84103o0, iUserStateManager, systemEventLogger, iNavUtilsWrapper);
    }

    @Override // xt3.InterfaceC83974a
    public OneIdentityOnboardingSection get() {
        return newInstance(this.serviceProvider.get(), this.oiOnboardingFlagsProvider.get(), this.mainScopeProvider.get(), this.userSateManagerProvider.get(), this.systemEventLoggerProvider.get(), this.navUtilsProvider.get());
    }
}
