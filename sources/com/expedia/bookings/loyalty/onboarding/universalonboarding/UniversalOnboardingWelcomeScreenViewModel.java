package com.expedia.bookings.loyalty.onboarding.universalonboarding;

import android.content.Context;
import aw3.InterfaceC5597e0;
import com.expedia.bookings.platformfeatures.result.EGResult;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import re.OneKeyUniversalOnboardingWelcomeScreen;

/* compiled from: UniversalOnboardingWelcomeScreenViewModel.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0004H&¢\u0006\u0004\b\f\u0010\bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u0006H&¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H&¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0013\u0010\u000eJ\u000f\u0010\u0014\u001a\u00020\u0006H&¢\u0006\u0004\b\u0014\u0010\u0011R \u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/loyalty/onboarding/universalonboarding/UniversalOnboardingWelcomeScreenViewModel;", "", "Landroid/content/Context;", "context", "", "learnMoreLink", "", "onLearnMoreLinkClicked", "(Landroid/content/Context;Ljava/lang/String;)V", "termsAndConditionsLink", "onTermsAndConditionsCLicked", "privacyStatementLink", "onPrivacyStatementClicked", "onPrimaryButtonClicked", "(Landroid/content/Context;)V", "onDismissIconClicked", "startWelcomeScreenPerformanceTracking", "()V", "endWelcomeScreenPerformanceTracking", "endSection", "subscribeUIToRepositoryState", "Law3/e0;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lre/o70;", "getUniversalOnboardingObservable", "()Law3/e0;", "universalOnboardingObservable", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface UniversalOnboardingWelcomeScreenViewModel {
    void endSection(@NotNull Context context);

    void endWelcomeScreenPerformanceTracking();

    @NotNull
    InterfaceC5597e0<EGResult<OneKeyUniversalOnboardingWelcomeScreen>> getUniversalOnboardingObservable();

    void onDismissIconClicked(@NotNull Context context);

    void onLearnMoreLinkClicked(@NotNull Context context, @NotNull String learnMoreLink);

    void onPrimaryButtonClicked(@NotNull Context context);

    void onPrivacyStatementClicked(@NotNull Context context, @NotNull String privacyStatementLink);

    void onTermsAndConditionsCLicked(@NotNull Context context, @NotNull String termsAndConditionsLink);

    void startWelcomeScreenPerformanceTracking();

    void subscribeUIToRepositoryState();
}
