package com.expedia.bookings.loyalty.onboarding;

import android.content.Context;
import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingRepository;
import com.expedia.bookings.utils.navigation.NavUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalOnboardingContextualSection.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/loyalty/onboarding/UniversalOnboardingContextualSection;", "Lcom/expedia/bookings/loyalty/onboarding/OnboardingSection;", "userStateManager", "Lcom/expedia/account/user/IUserStateManager;", "universalOnboaringRepository", "Lcom/expedia/bookings/loyalty/onboarding/universalonboarding/UniversalOnboardingRepository;", "<init>", "(Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/loyalty/onboarding/universalonboarding/UniversalOnboardingRepository;)V", "shouldShowSection", "", "showSection", "", "context", "Landroid/content/Context;", "endSectionCallback", "Lkotlin/Function0;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class UniversalOnboardingContextualSection implements OnboardingSection {
    public static final int $stable = 8;

    @NotNull
    private final UniversalOnboardingRepository universalOnboaringRepository;

    @NotNull
    private final IUserStateManager userStateManager;

    public UniversalOnboardingContextualSection(@NotNull IUserStateManager userStateManager, @NotNull UniversalOnboardingRepository universalOnboaringRepository) {
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(universalOnboaringRepository, "universalOnboaringRepository");
        this.userStateManager = userStateManager;
        this.universalOnboaringRepository = universalOnboaringRepository;
    }

    @Override // com.expedia.bookings.loyalty.onboarding.OnboardingSection
    public boolean shouldShowSection() {
        return this.userStateManager.isUserAuthenticated() && this.universalOnboaringRepository.getHasContextualData();
    }

    @Override // com.expedia.bookings.loyalty.onboarding.OnboardingSection
    public void showSection(@NotNull Context context, @NotNull Function0<Unit> endSectionCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(endSectionCallback, "endSectionCallback");
        NavUtils.goToUniversalOnboardingContextualScreen(context);
    }
}
