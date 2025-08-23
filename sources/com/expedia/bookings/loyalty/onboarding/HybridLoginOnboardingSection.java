package com.expedia.bookings.loyalty.onboarding;

import android.content.Context;
import com.expedia.bookings.loyalty.onboarding.onekeyonboarding.OneKeyOnboardingFlags;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xs3.C83961b;

/* compiled from: HybridLoginOnboardingSection.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/loyalty/onboarding/HybridLoginOnboardingSection;", "Lcom/expedia/bookings/loyalty/onboarding/OnboardingSection;", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "navUtilsWrapper", "Lcom/expedia/bookings/loyalty/onboarding/onekeyonboarding/OneKeyOnboardingFlags;", "oneKeyOnboardingFlags", "Lcom/expedia/bookings/loyalty/onboarding/HybridLoginEligibilityProvider;", "hybridLoginEligibilityProvider", "<init>", "(Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;Lcom/expedia/bookings/loyalty/onboarding/onekeyonboarding/OneKeyOnboardingFlags;Lcom/expedia/bookings/loyalty/onboarding/HybridLoginEligibilityProvider;)V", "", "shouldShowSection", "()Z", "Landroid/content/Context;", "context", "Lkotlin/Function0;", "", "endSectionCallback", "showSection", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "Lcom/expedia/bookings/loyalty/onboarding/onekeyonboarding/OneKeyOnboardingFlags;", "Lcom/expedia/bookings/loyalty/onboarding/HybridLoginEligibilityProvider;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class HybridLoginOnboardingSection implements OnboardingSection {
    public static final int $stable = 8;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final HybridLoginEligibilityProvider hybridLoginEligibilityProvider;

    @NotNull
    private final INavUtilsWrapper navUtilsWrapper;

    @NotNull
    private final OneKeyOnboardingFlags oneKeyOnboardingFlags;

    public HybridLoginOnboardingSection(@NotNull INavUtilsWrapper navUtilsWrapper, @NotNull OneKeyOnboardingFlags oneKeyOnboardingFlags, @NotNull HybridLoginEligibilityProvider hybridLoginEligibilityProvider) {
        Intrinsics.checkNotNullParameter(navUtilsWrapper, "navUtilsWrapper");
        Intrinsics.checkNotNullParameter(oneKeyOnboardingFlags, "oneKeyOnboardingFlags");
        Intrinsics.checkNotNullParameter(hybridLoginEligibilityProvider, "hybridLoginEligibilityProvider");
        this.navUtilsWrapper = navUtilsWrapper;
        this.oneKeyOnboardingFlags = oneKeyOnboardingFlags;
        this.hybridLoginEligibilityProvider = hybridLoginEligibilityProvider;
        this.compositeDisposable = new C83961b();
    }

    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @Override // com.expedia.bookings.loyalty.onboarding.OnboardingSection
    public boolean shouldShowSection() {
        return this.hybridLoginEligibilityProvider.isUserEligibleToSeeHybridLogin();
    }

    @Override // com.expedia.bookings.loyalty.onboarding.OnboardingSection
    public void showSection(@NotNull Context context, @NotNull Function0<Unit> endSectionCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(endSectionCallback, "endSectionCallback");
        this.navUtilsWrapper.goToHybridLogin(context);
        this.oneKeyOnboardingFlags.markGenericOnboardingAsSeen();
    }
}
