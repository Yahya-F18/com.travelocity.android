package com.expedia.bookings.loyalty.onboarding.oneidentityonboarding;

import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OneIdentityOnboardingFlags.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/loyalty/onboarding/oneidentityonboarding/OneIdentityOnboardingFlagsImpl;", "Lcom/expedia/bookings/loyalty/onboarding/oneidentityonboarding/OneIdentityOnboardingFlags;", "persistenceProvider", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;)V", "markOnboardingAsSeen", "", "hasUserSeenOnboarding", "", "clear", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class OneIdentityOnboardingFlagsImpl implements OneIdentityOnboardingFlags {
    public static final int $stable = 8;

    @NotNull
    private final PersistenceProvider persistenceProvider;

    public OneIdentityOnboardingFlagsImpl(@NotNull PersistenceProvider persistenceProvider) {
        Intrinsics.checkNotNullParameter(persistenceProvider, "persistenceProvider");
        this.persistenceProvider = persistenceProvider;
    }

    @Override // com.expedia.bookings.androidcommon.Clearable
    public void clear() {
        this.persistenceProvider.removeKey("oneIdentityOnboarding_isUserJourneyComplete");
    }

    @Override // com.expedia.bookings.loyalty.onboarding.oneidentityonboarding.OneIdentityOnboardingFlags
    public boolean hasUserSeenOnboarding() {
        return this.persistenceProvider.getBoolean("oneIdentityOnboarding_isUserJourneyComplete", false);
    }

    @Override // com.expedia.bookings.loyalty.onboarding.oneidentityonboarding.OneIdentityOnboardingFlags
    public void markOnboardingAsSeen() {
        this.persistenceProvider.putBoolean("oneIdentityOnboarding_isUserJourneyComplete", true);
    }
}
