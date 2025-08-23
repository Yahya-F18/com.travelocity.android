package com.expedia.bookings.launch.profilecompleteness;

import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import g03.C28687b;
import g03.C28688c;
import g03.InterfaceC28686a;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileCompletenessFlags.kt */
@kotlin.Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\nJ\r\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\fJ\u0015\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\nJ\r\u0010\u001a\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\fJ\u001d\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\b¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0006¢\u0006\u0004\b#\u0010\fJ\r\u0010$\u001a\u00020\u0006¢\u0006\u0004\b$\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%¨\u0006&"}, m122960d2 = {"Lcom/expedia/bookings/launch/profilecompleteness/ProfileCompletenessFlags;", "", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "persistenceProvider", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;)V", "", "isFeatureActivated", "", "setProfileCompletenessActivated", "(Z)V", "isFirstTimeToShowFeature", "()Z", "isSecondTimeToShowFeature", "isProfileCompletenessFeatureActive", "isFeatureCompleted", "setProfileCompletenessFeatureCompleted", "getProfileCompletenessFeatureCompleted", "", ProfileCompletenessFlagsKt.NEWLY_AUTHENTICATED_USER_SESSION_COUNTER, "setProfileCompletenessAuthCounter", "(I)V", "getProfileCompletenessAuthCounter", "()I", "isFeaturePostponed", "setProfileCompletenessPostponed", "getProfileCompletenessPostponed", "Lg03/a;", "authenticationState", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "onLoginStateChanged", "(Lg03/a;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "setFlagsToDefaultState", "()V", "getProfileCompletenessActivated", "shouldDisplayProfileCompletenessDialog", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ProfileCompletenessFlags {
    public static final int $stable = 8;

    @NotNull
    private final PersistenceProvider persistenceProvider;

    public ProfileCompletenessFlags(@NotNull PersistenceProvider persistenceProvider) {
        Intrinsics.checkNotNullParameter(persistenceProvider, "persistenceProvider");
        this.persistenceProvider = persistenceProvider;
    }

    private final boolean isFirstTimeToShowFeature() {
        return isProfileCompletenessFeatureActive() && !getProfileCompletenessPostponed() && getProfileCompletenessAuthCounter() >= 1;
    }

    private final boolean isProfileCompletenessFeatureActive() {
        return getProfileCompletenessActivated() && !getProfileCompletenessFeatureCompleted();
    }

    private final boolean isSecondTimeToShowFeature() {
        return isProfileCompletenessFeatureActive() && getProfileCompletenessPostponed() && getProfileCompletenessAuthCounter() >= 10;
    }

    private final void setProfileCompletenessActivated(boolean isFeatureActivated) {
        this.persistenceProvider.putBoolean(ProfileCompletenessFlagsKt.PROFILE_COMPLETENESS_ACTIVATED, isFeatureActivated);
    }

    public final boolean getProfileCompletenessActivated() {
        return this.persistenceProvider.getBoolean(ProfileCompletenessFlagsKt.PROFILE_COMPLETENESS_ACTIVATED, false);
    }

    public final int getProfileCompletenessAuthCounter() {
        return this.persistenceProvider.getInt(ProfileCompletenessFlagsKt.NEWLY_AUTHENTICATED_USER_SESSION_COUNTER, 0);
    }

    public final boolean getProfileCompletenessFeatureCompleted() {
        return this.persistenceProvider.getBoolean(ProfileCompletenessFlagsKt.PROFILE_COMPLETENESS_COMPLETED, false);
    }

    public final boolean getProfileCompletenessPostponed() {
        return this.persistenceProvider.getBoolean(ProfileCompletenessFlagsKt.PROFILE_COMPLETENESS_POSTPONED, false);
    }

    public final void onLoginStateChanged(@NotNull InterfaceC28686a authenticationState, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(authenticationState, "authenticationState");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        if ((authenticationState instanceof C28687b) && TnLEvaluator.DefaultImpls.isVariant$default(tnLEvaluator, TnLMVTValue.ONBOARDING_INCREASE_EMAIL_MARKETING, false, 2, null)) {
            setProfileCompletenessActivated(true);
        } else if (authenticationState instanceof C28688c) {
            setFlagsToDefaultState();
        }
    }

    public final void setFlagsToDefaultState() {
        setProfileCompletenessActivated(false);
        setProfileCompletenessAuthCounter(0);
        setProfileCompletenessPostponed(false);
        setProfileCompletenessFeatureCompleted(false);
    }

    public final void setProfileCompletenessAuthCounter(int newlyAuthenticatedUserSessionCounter) {
        this.persistenceProvider.putInt(ProfileCompletenessFlagsKt.NEWLY_AUTHENTICATED_USER_SESSION_COUNTER, newlyAuthenticatedUserSessionCounter);
    }

    public final void setProfileCompletenessFeatureCompleted(boolean isFeatureCompleted) {
        this.persistenceProvider.putBoolean(ProfileCompletenessFlagsKt.PROFILE_COMPLETENESS_COMPLETED, isFeatureCompleted);
    }

    public final void setProfileCompletenessPostponed(boolean isFeaturePostponed) {
        this.persistenceProvider.putBoolean(ProfileCompletenessFlagsKt.PROFILE_COMPLETENESS_POSTPONED, isFeaturePostponed);
    }

    public final boolean shouldDisplayProfileCompletenessDialog() {
        return isFirstTimeToShowFeature() || isSecondTimeToShowFeature();
    }
}
