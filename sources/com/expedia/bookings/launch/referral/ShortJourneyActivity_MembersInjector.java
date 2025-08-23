package com.expedia.bookings.launch.referral;

import android.content.SharedPreferences;
import androidx.view.C4095g1;
import com.expedia.bookings.loyalty.onboarding.OnboardingController;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes4.dex */
public final class ShortJourneyActivity_MembersInjector implements InterfaceC53110b<ShortJourneyActivity> {
    private final InterfaceC83974a<OnboardingController> onBoardingControllerProvider;
    private final InterfaceC83974a<SharedPreferences> sharedPreferencesProvider;
    private final InterfaceC83974a<C4095g1.c> viewModelFactoryProvider;

    public ShortJourneyActivity_MembersInjector(InterfaceC83974a<SharedPreferences> interfaceC83974a, InterfaceC83974a<C4095g1.c> interfaceC83974a2, InterfaceC83974a<OnboardingController> interfaceC83974a3) {
        this.sharedPreferencesProvider = interfaceC83974a;
        this.viewModelFactoryProvider = interfaceC83974a2;
        this.onBoardingControllerProvider = interfaceC83974a3;
    }

    public static InterfaceC53110b<ShortJourneyActivity> create(InterfaceC83974a<SharedPreferences> interfaceC83974a, InterfaceC83974a<C4095g1.c> interfaceC83974a2, InterfaceC83974a<OnboardingController> interfaceC83974a3) {
        return new ShortJourneyActivity_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static void injectOnBoardingController(ShortJourneyActivity shortJourneyActivity, OnboardingController onboardingController) {
        shortJourneyActivity.onBoardingController = onboardingController;
    }

    public static void injectSharedPreferences(ShortJourneyActivity shortJourneyActivity, SharedPreferences sharedPreferences) {
        shortJourneyActivity.sharedPreferences = sharedPreferences;
    }

    public static void injectViewModelFactory(ShortJourneyActivity shortJourneyActivity, C4095g1.c cVar) {
        shortJourneyActivity.viewModelFactory = cVar;
    }

    public void injectMembers(ShortJourneyActivity shortJourneyActivity) {
        injectSharedPreferences(shortJourneyActivity, this.sharedPreferencesProvider.get());
        injectViewModelFactory(shortJourneyActivity, this.viewModelFactoryProvider.get());
        injectOnBoardingController(shortJourneyActivity, this.onBoardingControllerProvider.get());
    }
}
