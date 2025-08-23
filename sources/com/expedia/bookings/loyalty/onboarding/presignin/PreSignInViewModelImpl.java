package com.expedia.bookings.loyalty.onboarding.presignin;

import androidx.view.AbstractC4086d1;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.loyalty.onboarding.OnboardingComponentId;
import com.expedia.bookings.loyalty.onboarding.OnboardingComponentsKt;
import com.expedia.bookings.loyalty.onboarding.onekeyonboarding.OneKeyOnboardingFlags;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.performance.tracker.model.ScreenId;
import com.expedia.util.RouterBucketingUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import re.LoyaltyAnonymousOnboardingScreenFragment;
import tj0.ComponentReadyForInteraction;
import tj0.InterfaceC72640c0;
import tj0.ViewInit;
import tj0.ViewUsable;

/* compiled from: PreSignInViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B)\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001aR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001bR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001cR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/bookings/loyalty/onboarding/presignin/PreSignInViewModelImpl;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/loyalty/onboarding/presignin/PreSignInViewModel;", "Lcom/expedia/bookings/loyalty/onboarding/presignin/PreSignInRepository;", "repository", "Ltj0/c0;", "rumTrackerProvider", "Lcom/expedia/bookings/loyalty/onboarding/onekeyonboarding/OneKeyOnboardingFlags;", "oneKeyOnboardingFlags", "Lcom/expedia/util/RouterBucketingUtil;", "routerBucketingUtil", "<init>", "(Lcom/expedia/bookings/loyalty/onboarding/presignin/PreSignInRepository;Ltj0/c0;Lcom/expedia/bookings/loyalty/onboarding/onekeyonboarding/OneKeyOnboardingFlags;Lcom/expedia/util/RouterBucketingUtil;)V", "Law3/s0;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lre/kz;", "getPreSignInData", "()Law3/s0;", "", "saveUserHasSeenPreSignInScreen", "()V", "startPreSignInScreenPerformanceTracking", "endPreSignInScreenPerformanceTracking", "", "isPrefetchDisabled", "()Z", "Lcom/expedia/bookings/loyalty/onboarding/presignin/PreSignInRepository;", "Ltj0/c0;", "Lcom/expedia/bookings/loyalty/onboarding/onekeyonboarding/OneKeyOnboardingFlags;", "Lcom/expedia/util/RouterBucketingUtil;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PreSignInViewModelImpl extends AbstractC4086d1 implements PreSignInViewModel {
    public static final int $stable = 8;

    @NotNull
    private final OneKeyOnboardingFlags oneKeyOnboardingFlags;

    @NotNull
    private final PreSignInRepository repository;

    @NotNull
    private final RouterBucketingUtil routerBucketingUtil;

    @NotNull
    private final InterfaceC72640c0 rumTrackerProvider;

    public PreSignInViewModelImpl(@NotNull PreSignInRepository repository, @NotNull InterfaceC72640c0 rumTrackerProvider, @NotNull OneKeyOnboardingFlags oneKeyOnboardingFlags, @NotNull RouterBucketingUtil routerBucketingUtil) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(rumTrackerProvider, "rumTrackerProvider");
        Intrinsics.checkNotNullParameter(oneKeyOnboardingFlags, "oneKeyOnboardingFlags");
        Intrinsics.checkNotNullParameter(routerBucketingUtil, "routerBucketingUtil");
        this.repository = repository;
        this.rumTrackerProvider = rumTrackerProvider;
        this.oneKeyOnboardingFlags = oneKeyOnboardingFlags;
        this.routerBucketingUtil = routerBucketingUtil;
    }

    @Override // com.expedia.bookings.loyalty.onboarding.presignin.PreSignInViewModel
    public void endPreSignInScreenPerformanceTracking() {
        InterfaceC72640c0 interfaceC72640c0 = this.rumTrackerProvider;
        ScreenId screenId = ScreenId.ONBOARDING_PRE_SIGNIN_SCREEN_ID;
        interfaceC72640c0.trackEvent(new ViewUsable(screenId.getId(), null, 2, null));
        this.rumTrackerProvider.trackEvent(new ComponentReadyForInteraction(screenId.getId(), OnboardingComponentId.PRE_SIGN_IN_VIEW_ID.getId(), 0, null, 12, null));
    }

    @Override // com.expedia.bookings.loyalty.onboarding.presignin.PreSignInViewModel
    @NotNull
    public InterfaceC5625s0<EGResult<LoyaltyAnonymousOnboardingScreenFragment>> getPreSignInData() {
        return this.repository.getResponseStateFlow();
    }

    @Override // com.expedia.bookings.loyalty.onboarding.presignin.PreSignInViewModel
    public boolean isPrefetchDisabled() {
        return !this.routerBucketingUtil.isOnboardingPrefetchInitialSectionEnabled();
    }

    @Override // com.expedia.bookings.loyalty.onboarding.presignin.PreSignInViewModel
    public void saveUserHasSeenPreSignInScreen() {
        this.oneKeyOnboardingFlags.markGenericOnboardingAsSeen();
    }

    @Override // com.expedia.bookings.loyalty.onboarding.presignin.PreSignInViewModel
    public void startPreSignInScreenPerformanceTracking() {
        InterfaceC72640c0 interfaceC72640c0 = this.rumTrackerProvider;
        ScreenId screenId = ScreenId.ONBOARDING_PRE_SIGNIN_SCREEN_ID;
        interfaceC72640c0.trackEvent(new ViewInit(screenId.getId(), screenId.getId(), OnboardingComponentsKt.getPreSignInKeyComponentsIds(), null, 8, null));
    }
}
