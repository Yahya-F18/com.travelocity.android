package com.expedia.bookings.loyalty.onboarding;

import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.androidcommon.connectivity.NetworkConnectivity;
import com.expedia.bookings.loyalty.onboarding.onekeyonboarding.OneKeyOnboardingFlags;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HybridLoginEligibilityProvider.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/loyalty/onboarding/HybridLoginEligibilityProvider;", "", "userStateManager", "Lcom/expedia/account/user/IUserStateManager;", "oneKeyOnboardingFlags", "Lcom/expedia/bookings/loyalty/onboarding/onekeyonboarding/OneKeyOnboardingFlags;", "networkConnectivity", "Lcom/expedia/bookings/androidcommon/connectivity/NetworkConnectivity;", "<init>", "(Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/loyalty/onboarding/onekeyonboarding/OneKeyOnboardingFlags;Lcom/expedia/bookings/androidcommon/connectivity/NetworkConnectivity;)V", "isUserEligibleToSeeHybridLogin", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class HybridLoginEligibilityProvider {
    public static final int $stable = 8;

    @NotNull
    private final NetworkConnectivity networkConnectivity;

    @NotNull
    private final OneKeyOnboardingFlags oneKeyOnboardingFlags;

    @NotNull
    private final IUserStateManager userStateManager;

    public HybridLoginEligibilityProvider(@NotNull IUserStateManager userStateManager, @NotNull OneKeyOnboardingFlags oneKeyOnboardingFlags, @NotNull NetworkConnectivity networkConnectivity) {
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(oneKeyOnboardingFlags, "oneKeyOnboardingFlags");
        Intrinsics.checkNotNullParameter(networkConnectivity, "networkConnectivity");
        this.userStateManager = userStateManager;
        this.oneKeyOnboardingFlags = oneKeyOnboardingFlags;
        this.networkConnectivity = networkConnectivity;
    }

    public final boolean isUserEligibleToSeeHybridLogin() {
        return (!this.networkConnectivity.hasInternetCapability() || this.oneKeyOnboardingFlags.hasUserSeenGenericOnboarding() || this.userStateManager.isUserAuthenticated()) ? false : true;
    }
}
