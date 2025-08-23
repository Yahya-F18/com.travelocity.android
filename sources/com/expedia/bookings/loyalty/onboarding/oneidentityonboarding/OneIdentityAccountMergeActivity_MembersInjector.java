package com.expedia.bookings.loyalty.onboarding.oneidentityonboarding;

import com.expedia.bookings.loyalty.onboarding.OnboardingController;
import com.expedia.profile.webview.WebviewBuilderSource;
import mr3.InterfaceC53110b;
import tj0.InterfaceC72640c0;
import xt3.InterfaceC83974a;

/* loaded from: classes4.dex */
public final class OneIdentityAccountMergeActivity_MembersInjector implements InterfaceC53110b<OneIdentityAccountMergeActivity> {
    private final InterfaceC83974a<OnboardingController> onboardingControllerProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackerProvider;
    private final InterfaceC83974a<WebviewBuilderSource> webViewBuilderProvider;

    public OneIdentityAccountMergeActivity_MembersInjector(InterfaceC83974a<OnboardingController> interfaceC83974a, InterfaceC83974a<WebviewBuilderSource> interfaceC83974a2, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a3) {
        this.onboardingControllerProvider = interfaceC83974a;
        this.webViewBuilderProvider = interfaceC83974a2;
        this.rumTrackerProvider = interfaceC83974a3;
    }

    public static InterfaceC53110b<OneIdentityAccountMergeActivity> create(InterfaceC83974a<OnboardingController> interfaceC83974a, InterfaceC83974a<WebviewBuilderSource> interfaceC83974a2, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a3) {
        return new OneIdentityAccountMergeActivity_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static void injectOnboardingController(OneIdentityAccountMergeActivity oneIdentityAccountMergeActivity, OnboardingController onboardingController) {
        oneIdentityAccountMergeActivity.onboardingController = onboardingController;
    }

    public static void injectRumTrackerProvider(OneIdentityAccountMergeActivity oneIdentityAccountMergeActivity, InterfaceC72640c0 interfaceC72640c0) {
        oneIdentityAccountMergeActivity.rumTrackerProvider = interfaceC72640c0;
    }

    public static void injectWebViewBuilder(OneIdentityAccountMergeActivity oneIdentityAccountMergeActivity, WebviewBuilderSource webviewBuilderSource) {
        oneIdentityAccountMergeActivity.webViewBuilder = webviewBuilderSource;
    }

    public void injectMembers(OneIdentityAccountMergeActivity oneIdentityAccountMergeActivity) {
        injectOnboardingController(oneIdentityAccountMergeActivity, this.onboardingControllerProvider.get());
        injectWebViewBuilder(oneIdentityAccountMergeActivity, this.webViewBuilderProvider.get());
        injectRumTrackerProvider(oneIdentityAccountMergeActivity, this.rumTrackerProvider.get());
    }
}
