package com.expedia.bookings.launch.profilecompleteness;

import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UserSessionCounter.kt */
@kotlin.Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/launch/profilecompleteness/UserSessionCounter;", "", "flags", "Lcom/expedia/bookings/launch/profilecompleteness/ProfileCompletenessFlags;", "userStateManager", "Lcom/expedia/account/user/IUserStateManager;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "<init>", "(Lcom/expedia/bookings/launch/profilecompleteness/ProfileCompletenessFlags;Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "incrementUserSessionCounter", "", "shouldIncrementSessionCounter", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class UserSessionCounter {
    public static final int $stable = 8;

    @NotNull
    private final ProfileCompletenessFlags flags;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final IUserStateManager userStateManager;

    public UserSessionCounter(@NotNull ProfileCompletenessFlags flags, @NotNull IUserStateManager userStateManager, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(flags, "flags");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.flags = flags;
        this.userStateManager = userStateManager;
        this.tnLEvaluator = tnLEvaluator;
    }

    public final void incrementUserSessionCounter() {
        if (shouldIncrementSessionCounter()) {
            this.flags.setProfileCompletenessAuthCounter(this.flags.getProfileCompletenessAuthCounter() + 1);
        }
    }

    public final boolean shouldIncrementSessionCounter() {
        return this.userStateManager.isUserAuthenticated() && this.flags.getProfileCompletenessActivated() && !this.flags.getProfileCompletenessFeatureCompleted() && TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.ONBOARDING_INCREASE_EMAIL_MARKETING, false, 2, null);
    }
}
