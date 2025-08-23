package com.expedia.bookings.dagger;

import com.expedia.bookings.loyalty.onboarding.OnboardingController;
import com.expedia.bookings.loyalty.onboarding.OnboardingControllerImpl;
import com.expedia.bookings.loyalty.onboarding.presignin.PreSignInRepository;
import com.expedia.bookings.loyalty.onboarding.presignin.PreSignInRepositoryImpl;
import com.expedia.bookings.loyalty.onboarding.presignin.PreSignInViewModel;
import com.expedia.bookings.loyalty.onboarding.presignin.PreSignInViewModelImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OnboardingCoordinatorModule.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/dagger/OnboardingCoordinatorModule;", "", "<init>", "()V", "provideOnboardingController", "Lcom/expedia/bookings/loyalty/onboarding/OnboardingController;", "impl", "Lcom/expedia/bookings/loyalty/onboarding/OnboardingControllerImpl;", "providePreSignInRepository", "Lcom/expedia/bookings/loyalty/onboarding/presignin/PreSignInRepository;", "repository", "Lcom/expedia/bookings/loyalty/onboarding/presignin/PreSignInRepositoryImpl;", "providePreSignInViewModel", "Lcom/expedia/bookings/loyalty/onboarding/presignin/PreSignInViewModel;", "viewModel", "Lcom/expedia/bookings/loyalty/onboarding/presignin/PreSignInViewModelImpl;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class OnboardingCoordinatorModule {
    public static final int $stable = 0;

    @NotNull
    public final OnboardingController provideOnboardingController(@NotNull OnboardingControllerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final PreSignInRepository providePreSignInRepository(@NotNull PreSignInRepositoryImpl repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        return repository;
    }

    @NotNull
    public final PreSignInViewModel providePreSignInViewModel(@NotNull PreSignInViewModelImpl viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        return viewModel;
    }
}
