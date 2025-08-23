package com.expedia.bookings.loyalty.onboarding.onekeyonboarding;

import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OneKeyOnboardingFlags.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\u0007J\u0006\u0010\u000b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/loyalty/onboarding/onekeyonboarding/OneKeyOnboardingFlags;", "", "persistenceProvider", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;)V", "markGenericOnboardingAsSeen", "", "hasUserSeenGenericOnboarding", "", "markContextualOnboardingAsSeen", "hasUserSeenContextualOnboarding", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class OneKeyOnboardingFlags {
    public static final int $stable = 8;

    @NotNull
    private final PersistenceProvider persistenceProvider;

    public OneKeyOnboardingFlags(@NotNull PersistenceProvider persistenceProvider) {
        Intrinsics.checkNotNullParameter(persistenceProvider, "persistenceProvider");
        this.persistenceProvider = persistenceProvider;
    }

    public final boolean hasUserSeenContextualOnboarding() {
        return this.persistenceProvider.getBoolean("oneKeyOnboarding_hasUserSeenOneKeyOnboarding", false);
    }

    public final boolean hasUserSeenGenericOnboarding() {
        return this.persistenceProvider.getBoolean("oneKeyOnboarding_hasUserSeenGenericOnboarding", false);
    }

    public final void markContextualOnboardingAsSeen() {
        this.persistenceProvider.putBoolean("oneKeyOnboarding_hasUserSeenOneKeyOnboarding", true);
    }

    public final void markGenericOnboardingAsSeen() {
        this.persistenceProvider.putBoolean("oneKeyOnboarding_hasUserSeenGenericOnboarding", true);
    }
}
