package com.expedia.bookings.loyalty.onboarding.presignin;

import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.androidcommon.viewmodel.ViewModelFactory;
import com.expedia.bookings.loyalty.onboarding.OnboardingClickstreamTrackingProvider;
import com.expedia.bookings.loyalty.onboarding.OnboardingController;
import com.expedia.bookings.loyalty.onboarding.onboardinglogger.OnboardingSplunkLogger;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes4.dex */
public final class PreSignInActivityV2_MembersInjector implements InterfaceC53110b<PreSignInActivityV2> {
    private final InterfaceC83974a<OnboardingClickstreamTrackingProvider> clickstreamTrackingProvider;
    private final InterfaceC83974a<OnboardingController> onboardingControllerProvider;
    private final InterfaceC83974a<OnboardingSplunkLogger> onboardingSplunkLoggerProvider;
    private final InterfaceC83974a<PreSignInRepository> preSignInRepositoryProvider;
    private final InterfaceC83974a<SignInLauncher> signInLauncherProvider;
    private final InterfaceC83974a<ViewModelFactory> viewModelFactoryProvider;
    private final InterfaceC83974a<PreSignInViewModel> viewModelProvider;

    public PreSignInActivityV2_MembersInjector(InterfaceC83974a<SignInLauncher> interfaceC83974a, InterfaceC83974a<ViewModelFactory> interfaceC83974a2, InterfaceC83974a<PreSignInViewModel> interfaceC83974a3, InterfaceC83974a<PreSignInRepository> interfaceC83974a4, InterfaceC83974a<OnboardingController> interfaceC83974a5, InterfaceC83974a<OnboardingSplunkLogger> interfaceC83974a6, InterfaceC83974a<OnboardingClickstreamTrackingProvider> interfaceC83974a7) {
        this.signInLauncherProvider = interfaceC83974a;
        this.viewModelFactoryProvider = interfaceC83974a2;
        this.viewModelProvider = interfaceC83974a3;
        this.preSignInRepositoryProvider = interfaceC83974a4;
        this.onboardingControllerProvider = interfaceC83974a5;
        this.onboardingSplunkLoggerProvider = interfaceC83974a6;
        this.clickstreamTrackingProvider = interfaceC83974a7;
    }

    public static InterfaceC53110b<PreSignInActivityV2> create(InterfaceC83974a<SignInLauncher> interfaceC83974a, InterfaceC83974a<ViewModelFactory> interfaceC83974a2, InterfaceC83974a<PreSignInViewModel> interfaceC83974a3, InterfaceC83974a<PreSignInRepository> interfaceC83974a4, InterfaceC83974a<OnboardingController> interfaceC83974a5, InterfaceC83974a<OnboardingSplunkLogger> interfaceC83974a6, InterfaceC83974a<OnboardingClickstreamTrackingProvider> interfaceC83974a7) {
        return new PreSignInActivityV2_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7);
    }

    public static void injectClickstreamTrackingProvider(PreSignInActivityV2 preSignInActivityV2, OnboardingClickstreamTrackingProvider onboardingClickstreamTrackingProvider) {
        preSignInActivityV2.clickstreamTrackingProvider = onboardingClickstreamTrackingProvider;
    }

    public static void injectOnboardingController(PreSignInActivityV2 preSignInActivityV2, OnboardingController onboardingController) {
        preSignInActivityV2.onboardingController = onboardingController;
    }

    public static void injectOnboardingSplunkLogger(PreSignInActivityV2 preSignInActivityV2, OnboardingSplunkLogger onboardingSplunkLogger) {
        preSignInActivityV2.onboardingSplunkLogger = onboardingSplunkLogger;
    }

    public static void injectPreSignInRepository(PreSignInActivityV2 preSignInActivityV2, PreSignInRepository preSignInRepository) {
        preSignInActivityV2.preSignInRepository = preSignInRepository;
    }

    public static void injectSignInLauncher(PreSignInActivityV2 preSignInActivityV2, SignInLauncher signInLauncher) {
        preSignInActivityV2.signInLauncher = signInLauncher;
    }

    public static void injectViewModelFactory(PreSignInActivityV2 preSignInActivityV2, ViewModelFactory viewModelFactory) {
        preSignInActivityV2.viewModelFactory = viewModelFactory;
    }

    public static void injectViewModelProvider(PreSignInActivityV2 preSignInActivityV2, InterfaceC83974a<PreSignInViewModel> interfaceC83974a) {
        preSignInActivityV2.viewModelProvider = interfaceC83974a;
    }

    public void injectMembers(PreSignInActivityV2 preSignInActivityV2) {
        injectSignInLauncher(preSignInActivityV2, this.signInLauncherProvider.get());
        injectViewModelFactory(preSignInActivityV2, this.viewModelFactoryProvider.get());
        injectViewModelProvider(preSignInActivityV2, this.viewModelProvider);
        injectPreSignInRepository(preSignInActivityV2, this.preSignInRepositoryProvider.get());
        injectOnboardingController(preSignInActivityV2, this.onboardingControllerProvider.get());
        injectOnboardingSplunkLogger(preSignInActivityV2, this.onboardingSplunkLoggerProvider.get());
        injectClickstreamTrackingProvider(preSignInActivityV2, this.clickstreamTrackingProvider.get());
    }
}
