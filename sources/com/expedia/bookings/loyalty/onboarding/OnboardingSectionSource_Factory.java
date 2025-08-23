package com.expedia.bookings.loyalty.onboarding;

import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.universallogin.oneidentityonboarding.OneIdentityOnboardingSection;
import com.expedia.util.RouterBucketingUtil;
import mr3.InterfaceC53109a;
import xt3.InterfaceC83974a;
import yr3.C86006b;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class OnboardingSectionSource_Factory implements InterfaceC86007c<OnboardingSectionSource> {
    private final InterfaceC83974a<HybridLoginEligibilityProvider> hybridLoginEligibilityProvider;
    private final InterfaceC83974a<HybridLoginOnboardingSection> hybridLoginOnboardingSectionProvider;
    private final InterfaceC83974a<OneIdentityOnboardingSection> oiOnboardingSectionProvider;
    private final InterfaceC83974a<RouterBucketingUtil> routerBucketingUtilProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<UniversalLoginSection> universalLoginSectionProvider;
    private final InterfaceC83974a<UniversalOnboardingContextualSection> universalOnboardingContextualSectionProvider;
    private final InterfaceC83974a<UniversalOnboardingInitialSection> universalOnboardingInitialSectionProvider;
    private final InterfaceC83974a<UniversalOnboardingPostSection> universalOnboardingPostSectionProvider;

    public OnboardingSectionSource_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<UniversalOnboardingInitialSection> interfaceC83974a2, InterfaceC83974a<UniversalLoginSection> interfaceC83974a3, InterfaceC83974a<UniversalOnboardingPostSection> interfaceC83974a4, InterfaceC83974a<UniversalOnboardingContextualSection> interfaceC83974a5, InterfaceC83974a<OneIdentityOnboardingSection> interfaceC83974a6, InterfaceC83974a<HybridLoginOnboardingSection> interfaceC83974a7, InterfaceC83974a<HybridLoginEligibilityProvider> interfaceC83974a8, InterfaceC83974a<RouterBucketingUtil> interfaceC83974a9) {
        this.tnLEvaluatorProvider = interfaceC83974a;
        this.universalOnboardingInitialSectionProvider = interfaceC83974a2;
        this.universalLoginSectionProvider = interfaceC83974a3;
        this.universalOnboardingPostSectionProvider = interfaceC83974a4;
        this.universalOnboardingContextualSectionProvider = interfaceC83974a5;
        this.oiOnboardingSectionProvider = interfaceC83974a6;
        this.hybridLoginOnboardingSectionProvider = interfaceC83974a7;
        this.hybridLoginEligibilityProvider = interfaceC83974a8;
        this.routerBucketingUtilProvider = interfaceC83974a9;
    }

    public static OnboardingSectionSource_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<UniversalOnboardingInitialSection> interfaceC83974a2, InterfaceC83974a<UniversalLoginSection> interfaceC83974a3, InterfaceC83974a<UniversalOnboardingPostSection> interfaceC83974a4, InterfaceC83974a<UniversalOnboardingContextualSection> interfaceC83974a5, InterfaceC83974a<OneIdentityOnboardingSection> interfaceC83974a6, InterfaceC83974a<HybridLoginOnboardingSection> interfaceC83974a7, InterfaceC83974a<HybridLoginEligibilityProvider> interfaceC83974a8, InterfaceC83974a<RouterBucketingUtil> interfaceC83974a9) {
        return new OnboardingSectionSource_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9);
    }

    public static OnboardingSectionSource newInstance(TnLEvaluator tnLEvaluator, InterfaceC53109a<UniversalOnboardingInitialSection> interfaceC53109a, InterfaceC53109a<UniversalLoginSection> interfaceC53109a2, InterfaceC53109a<UniversalOnboardingPostSection> interfaceC53109a3, InterfaceC53109a<UniversalOnboardingContextualSection> interfaceC53109a4, InterfaceC53109a<OneIdentityOnboardingSection> interfaceC53109a5, InterfaceC53109a<HybridLoginOnboardingSection> interfaceC53109a6, HybridLoginEligibilityProvider hybridLoginEligibilityProvider, RouterBucketingUtil routerBucketingUtil) {
        return new OnboardingSectionSource(tnLEvaluator, interfaceC53109a, interfaceC53109a2, interfaceC53109a3, interfaceC53109a4, interfaceC53109a5, interfaceC53109a6, hybridLoginEligibilityProvider, routerBucketingUtil);
    }

    @Override // xt3.InterfaceC83974a
    public OnboardingSectionSource get() {
        return newInstance(this.tnLEvaluatorProvider.get(), C86006b.m270108a(this.universalOnboardingInitialSectionProvider), C86006b.m270108a(this.universalLoginSectionProvider), C86006b.m270108a(this.universalOnboardingPostSectionProvider), C86006b.m270108a(this.universalOnboardingContextualSectionProvider), C86006b.m270108a(this.oiOnboardingSectionProvider), C86006b.m270108a(this.hybridLoginOnboardingSectionProvider), this.hybridLoginEligibilityProvider.get(), this.routerBucketingUtilProvider.get());
    }
}
