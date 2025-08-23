package com.expedia.bookings.dagger;

import com.expedia.bookings.loyalty.nondismissiblebanner.NonDismissibleBannerRepository;
import com.expedia.bookings.loyalty.nondismissiblebanner.NonDismissibleBannerRepositoryImpl;
import com.expedia.bookings.loyalty.nondismissiblebanner.NonDismissibleBannerViewModel;
import com.expedia.bookings.loyalty.nondismissiblebanner.NonDismissibleBannerViewModelImpl;
import com.expedia.bookings.loyalty.onboarding.onboardinglogger.OnboardingLogger;
import com.expedia.bookings.loyalty.onboarding.onboardinglogger.OnboardingSplunkLogger;
import com.expedia.bookings.loyalty.onboarding.oneidentityonboarding.OneIdentityOnboardingFlags;
import com.expedia.bookings.loyalty.onboarding.oneidentityonboarding.OneIdentityOnboardingFlagsImpl;
import com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalContextualOnboardingViewModel;
import com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalContextualOnboardingViewModelImpl;
import com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingRepository;
import com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingRepositoryImpl;
import com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenViewModel;
import com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingWelcomeScreenViewModelImpl;
import com.expedia.bookings.universallogin.oneidentityonboarding.OneIdentityOnboardingService;
import com.expedia.bookings.universallogin.oneidentityonboarding.OneIdentityOnboardingServiceImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OnboardingModule.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0012H\u0007J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u0015H\u0007J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0007J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u001cH\u0007J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0007¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/dagger/OnboardingModule;", "", "<init>", "()V", "providesNonDismissibleBannerViewModel", "Lcom/expedia/bookings/loyalty/nondismissiblebanner/NonDismissibleBannerViewModel;", "viewModel", "Lcom/expedia/bookings/loyalty/nondismissiblebanner/NonDismissibleBannerViewModelImpl;", "providesNonDismissibleBannerRepository", "Lcom/expedia/bookings/loyalty/nondismissiblebanner/NonDismissibleBannerRepository;", "nonDismissibleBannerRepository", "Lcom/expedia/bookings/loyalty/nondismissiblebanner/NonDismissibleBannerRepositoryImpl;", "providesUniversalOnboardingRepository", "Lcom/expedia/bookings/loyalty/onboarding/universalonboarding/UniversalOnboardingRepository;", "repository", "Lcom/expedia/bookings/loyalty/onboarding/universalonboarding/UniversalOnboardingRepositoryImpl;", "providesUniversalOnboardingWelcomeScreenViewModel", "Lcom/expedia/bookings/loyalty/onboarding/universalonboarding/UniversalOnboardingWelcomeScreenViewModel;", "Lcom/expedia/bookings/loyalty/onboarding/universalonboarding/UniversalOnboardingWelcomeScreenViewModelImpl;", "providesUniversalContextualOnboardingViewModel", "Lcom/expedia/bookings/loyalty/onboarding/universalonboarding/UniversalContextualOnboardingViewModel;", "Lcom/expedia/bookings/loyalty/onboarding/universalonboarding/UniversalContextualOnboardingViewModelImpl;", "provideOneIdentityOnboardingFlags", "Lcom/expedia/bookings/loyalty/onboarding/oneidentityonboarding/OneIdentityOnboardingFlags;", "impl", "Lcom/expedia/bookings/loyalty/onboarding/oneidentityonboarding/OneIdentityOnboardingFlagsImpl;", "provideOneIdentityOnboardingRepo", "Lcom/expedia/bookings/universallogin/oneidentityonboarding/OneIdentityOnboardingService;", "Lcom/expedia/bookings/universallogin/oneidentityonboarding/OneIdentityOnboardingServiceImpl;", "provideOnboardingSplunkLogger", "Lcom/expedia/bookings/loyalty/onboarding/onboardinglogger/OnboardingLogger;", "onboardingSplunkLogger", "Lcom/expedia/bookings/loyalty/onboarding/onboardinglogger/OnboardingSplunkLogger;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class OnboardingModule {
    public static final int $stable = 0;

    @NotNull
    public final OnboardingLogger provideOnboardingSplunkLogger(@NotNull OnboardingSplunkLogger onboardingSplunkLogger) {
        Intrinsics.checkNotNullParameter(onboardingSplunkLogger, "onboardingSplunkLogger");
        return onboardingSplunkLogger;
    }

    @NotNull
    public final OneIdentityOnboardingFlags provideOneIdentityOnboardingFlags(@NotNull OneIdentityOnboardingFlagsImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final OneIdentityOnboardingService provideOneIdentityOnboardingRepo(@NotNull OneIdentityOnboardingServiceImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final NonDismissibleBannerRepository providesNonDismissibleBannerRepository(@NotNull NonDismissibleBannerRepositoryImpl nonDismissibleBannerRepository) {
        Intrinsics.checkNotNullParameter(nonDismissibleBannerRepository, "nonDismissibleBannerRepository");
        return nonDismissibleBannerRepository;
    }

    @NotNull
    public final NonDismissibleBannerViewModel providesNonDismissibleBannerViewModel(@NotNull NonDismissibleBannerViewModelImpl viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        return viewModel;
    }

    @NotNull
    public final UniversalContextualOnboardingViewModel providesUniversalContextualOnboardingViewModel(@NotNull UniversalContextualOnboardingViewModelImpl viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        return viewModel;
    }

    @NotNull
    public final UniversalOnboardingRepository providesUniversalOnboardingRepository(@NotNull UniversalOnboardingRepositoryImpl repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        return repository;
    }

    @NotNull
    public final UniversalOnboardingWelcomeScreenViewModel providesUniversalOnboardingWelcomeScreenViewModel(@NotNull UniversalOnboardingWelcomeScreenViewModelImpl viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        return viewModel;
    }
}
