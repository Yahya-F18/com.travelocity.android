package com.expedia.bookings.loyalty.onboarding.universalonboarding;

import android.os.Bundle;
import com.expedia.bookings.loyalty.onboarding.OnboardingClickstreamTrackingProvider;
import com.expedia.bookings.loyalty.onboarding.OnboardingController;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p163d.C21021e;

/* compiled from: UniversalOnboardingActivity.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0014R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/loyalty/onboarding/universalonboarding/UniversalOnboardingActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "onboardingController", "Lcom/expedia/bookings/loyalty/onboarding/OnboardingController;", "getOnboardingController", "()Lcom/expedia/bookings/loyalty/onboarding/OnboardingController;", "setOnboardingController", "(Lcom/expedia/bookings/loyalty/onboarding/OnboardingController;)V", "onboardingClickstreamTrackingProvider", "Lcom/expedia/bookings/loyalty/onboarding/OnboardingClickstreamTrackingProvider;", "getOnboardingClickstreamTrackingProvider", "()Lcom/expedia/bookings/loyalty/onboarding/OnboardingClickstreamTrackingProvider;", "setOnboardingClickstreamTrackingProvider", "(Lcom/expedia/bookings/loyalty/onboarding/OnboardingClickstreamTrackingProvider;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class UniversalOnboardingActivity extends Hilt_UniversalOnboardingActivity {
    public static final int $stable = 8;
    public OnboardingClickstreamTrackingProvider onboardingClickstreamTrackingProvider;
    public OnboardingController onboardingController;

    @NotNull
    public final OnboardingClickstreamTrackingProvider getOnboardingClickstreamTrackingProvider() {
        OnboardingClickstreamTrackingProvider onboardingClickstreamTrackingProvider = this.onboardingClickstreamTrackingProvider;
        if (onboardingClickstreamTrackingProvider != null) {
            return onboardingClickstreamTrackingProvider;
        }
        Intrinsics.m123828w("onboardingClickstreamTrackingProvider");
        return null;
    }

    @NotNull
    public final OnboardingController getOnboardingController() {
        OnboardingController onboardingController = this.onboardingController;
        if (onboardingController != null) {
            return onboardingController;
        }
        Intrinsics.m123828w("onboardingController");
        return null;
    }

    @Override // com.expedia.bookings.loyalty.onboarding.universalonboarding.Hilt_UniversalOnboardingActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        C21021e.m61612b(this, null, ComposableSingletons$UniversalOnboardingActivityKt.INSTANCE.m279883getLambda1$project_travelocityRelease(), 1, null);
        getOnboardingController().launchOnboarding(this);
    }

    public final void setOnboardingClickstreamTrackingProvider(@NotNull OnboardingClickstreamTrackingProvider onboardingClickstreamTrackingProvider) {
        Intrinsics.checkNotNullParameter(onboardingClickstreamTrackingProvider, "<set-?>");
        this.onboardingClickstreamTrackingProvider = onboardingClickstreamTrackingProvider;
    }

    public final void setOnboardingController(@NotNull OnboardingController onboardingController) {
        Intrinsics.checkNotNullParameter(onboardingController, "<set-?>");
        this.onboardingController = onboardingController;
    }
}
