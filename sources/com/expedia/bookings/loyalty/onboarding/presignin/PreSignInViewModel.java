package com.expedia.bookings.loyalty.onboarding.presignin;

import aw3.InterfaceC5625s0;
import com.expedia.bookings.platformfeatures.result.EGResult;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import re.LoyaltyAnonymousOnboardingScreenFragment;

/* compiled from: PreSignInViewModel.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H&¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/loyalty/onboarding/presignin/PreSignInViewModel;", "", "Law3/s0;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lre/kz;", "getPreSignInData", "()Law3/s0;", "", "saveUserHasSeenPreSignInScreen", "()V", "startPreSignInScreenPerformanceTracking", "endPreSignInScreenPerformanceTracking", "", "isPrefetchDisabled", "()Z", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface PreSignInViewModel {
    void endPreSignInScreenPerformanceTracking();

    @NotNull
    InterfaceC5625s0<EGResult<LoyaltyAnonymousOnboardingScreenFragment>> getPreSignInData();

    boolean isPrefetchDisabled();

    void saveUserHasSeenPreSignInScreen();

    void startPreSignInScreenPerformanceTracking();
}
