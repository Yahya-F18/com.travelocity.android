package com.expedia.bookings.loyalty.onboarding;

import android.content.Context;
import android.net.Uri;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: OnboardingController.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0003H&J\u0012\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\fH&J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/loyalty/onboarding/OnboardingController;", "", "hasAvailableSections", "", "launchOnboarding", "", "context", "Landroid/content/Context;", "setShouldOpenHomeScreenOnFinish", "openHomeScreenOnFinish", "setDeeplinkParameter", "uri", "Landroid/net/Uri;", "onSectionEnd", "onOnboardingTerminated", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface OnboardingController {
    boolean hasAvailableSections();

    void launchOnboarding(@NotNull Context context);

    void onOnboardingTerminated(@NotNull Context context);

    void onSectionEnd(@NotNull Context context);

    void setDeeplinkParameter(Uri uri);

    void setShouldOpenHomeScreenOnFinish(boolean openHomeScreenOnFinish);
}
