package com.expedia.bookings.loyalty.onboarding.universalonboarding;

import android.content.Context;
import com.expedia.bookings.platformfeatures.result.EGResult;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import re.OneKeyUniversalOnboardingContextualScreenFragment;

/* compiled from: UniversalContextualOnboardingViewModel.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0010\u0010\nJ\u000f\u0010\u0011\u001a\u00020\bH&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH&¢\u0006\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/loyalty/onboarding/universalonboarding/UniversalContextualOnboardingViewModel;", "", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lre/p60;", "getContextualOnboardingScreenData", "()Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Landroid/content/Context;", "context", "", "onPrimaryButtonClicked", "(Landroid/content/Context;)V", "onDismissButtonClicked", "", "url", "onPrimaryLinkClicked", "(Landroid/content/Context;Ljava/lang/String;)V", "onError", "startContextualScreenPerformanceTracking", "()V", "endContextualScreenPerformanceTracking", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface UniversalContextualOnboardingViewModel {
    void endContextualScreenPerformanceTracking();

    @NotNull
    EGResult<OneKeyUniversalOnboardingContextualScreenFragment> getContextualOnboardingScreenData();

    void onDismissButtonClicked(@NotNull Context context);

    void onError(@NotNull Context context);

    void onPrimaryButtonClicked(@NotNull Context context);

    void onPrimaryLinkClicked(@NotNull Context context, @NotNull String url);

    void startContextualScreenPerformanceTracking();
}
