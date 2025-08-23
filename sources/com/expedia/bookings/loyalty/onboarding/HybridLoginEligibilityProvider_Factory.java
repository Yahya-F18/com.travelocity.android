package com.expedia.bookings.loyalty.onboarding;

import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.androidcommon.connectivity.NetworkConnectivity;
import com.expedia.bookings.loyalty.onboarding.onekeyonboarding.OneKeyOnboardingFlags;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HybridLoginEligibilityProvider_Factory implements InterfaceC86007c<HybridLoginEligibilityProvider> {
    private final InterfaceC83974a<NetworkConnectivity> networkConnectivityProvider;
    private final InterfaceC83974a<OneKeyOnboardingFlags> oneKeyOnboardingFlagsProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public HybridLoginEligibilityProvider_Factory(InterfaceC83974a<IUserStateManager> interfaceC83974a, InterfaceC83974a<OneKeyOnboardingFlags> interfaceC83974a2, InterfaceC83974a<NetworkConnectivity> interfaceC83974a3) {
        this.userStateManagerProvider = interfaceC83974a;
        this.oneKeyOnboardingFlagsProvider = interfaceC83974a2;
        this.networkConnectivityProvider = interfaceC83974a3;
    }

    public static HybridLoginEligibilityProvider_Factory create(InterfaceC83974a<IUserStateManager> interfaceC83974a, InterfaceC83974a<OneKeyOnboardingFlags> interfaceC83974a2, InterfaceC83974a<NetworkConnectivity> interfaceC83974a3) {
        return new HybridLoginEligibilityProvider_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static HybridLoginEligibilityProvider newInstance(IUserStateManager iUserStateManager, OneKeyOnboardingFlags oneKeyOnboardingFlags, NetworkConnectivity networkConnectivity) {
        return new HybridLoginEligibilityProvider(iUserStateManager, oneKeyOnboardingFlags, networkConnectivity);
    }

    @Override // xt3.InterfaceC83974a
    public HybridLoginEligibilityProvider get() {
        return newInstance(this.userStateManagerProvider.get(), this.oneKeyOnboardingFlagsProvider.get(), this.networkConnectivityProvider.get());
    }
}
