package com.expedia.bookings.loyalty.onboarding.presignin;

import com.expedia.bookings.loyalty.onboarding.onekeyonboarding.OneKeyOnboardingFlags;
import com.expedia.util.RouterBucketingUtil;
import tj0.InterfaceC72640c0;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PreSignInViewModelImpl_Factory implements InterfaceC86007c<PreSignInViewModelImpl> {
    private final InterfaceC83974a<OneKeyOnboardingFlags> oneKeyOnboardingFlagsProvider;
    private final InterfaceC83974a<PreSignInRepository> repositoryProvider;
    private final InterfaceC83974a<RouterBucketingUtil> routerBucketingUtilProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackerProvider;

    public PreSignInViewModelImpl_Factory(InterfaceC83974a<PreSignInRepository> interfaceC83974a, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a2, InterfaceC83974a<OneKeyOnboardingFlags> interfaceC83974a3, InterfaceC83974a<RouterBucketingUtil> interfaceC83974a4) {
        this.repositoryProvider = interfaceC83974a;
        this.rumTrackerProvider = interfaceC83974a2;
        this.oneKeyOnboardingFlagsProvider = interfaceC83974a3;
        this.routerBucketingUtilProvider = interfaceC83974a4;
    }

    public static PreSignInViewModelImpl_Factory create(InterfaceC83974a<PreSignInRepository> interfaceC83974a, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a2, InterfaceC83974a<OneKeyOnboardingFlags> interfaceC83974a3, InterfaceC83974a<RouterBucketingUtil> interfaceC83974a4) {
        return new PreSignInViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static PreSignInViewModelImpl newInstance(PreSignInRepository preSignInRepository, InterfaceC72640c0 interfaceC72640c0, OneKeyOnboardingFlags oneKeyOnboardingFlags, RouterBucketingUtil routerBucketingUtil) {
        return new PreSignInViewModelImpl(preSignInRepository, interfaceC72640c0, oneKeyOnboardingFlags, routerBucketingUtil);
    }

    @Override // xt3.InterfaceC83974a
    public PreSignInViewModelImpl get() {
        return newInstance(this.repositoryProvider.get(), this.rumTrackerProvider.get(), this.oneKeyOnboardingFlagsProvider.get(), this.routerBucketingUtilProvider.get());
    }
}
