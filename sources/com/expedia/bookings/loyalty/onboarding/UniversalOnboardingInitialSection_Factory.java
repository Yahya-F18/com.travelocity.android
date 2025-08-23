package com.expedia.bookings.loyalty.onboarding;

import com.expedia.account.user.IUserStateManager;
import com.expedia.analytics.tracking.trace.BexTraceProvider;
import com.expedia.bookings.loyalty.onboarding.onekeyonboarding.OneKeyOnboardingFlags;
import com.expedia.bookings.loyalty.onboarding.presignin.PreSignInRepository;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.tnl.TnlSDKInitializationStateHolder;
import com.expedia.util.RouterBucketingUtil;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UniversalOnboardingInitialSection_Factory implements InterfaceC86007c<UniversalOnboardingInitialSection> {
    private final InterfaceC83974a<RouterBucketingUtil> bucketingUtilProvider;
    private final InterfaceC83974a<AbstractC84087k0> defaultDispatcherProvider;
    private final InterfaceC83974a<OneKeyOnboardingFlags> oneKeyOnboardingFlagsProvider;
    private final InterfaceC83974a<PreSignInRepository> preSignInRepositoryProvider;
    private final InterfaceC83974a<SystemEventLogger> telemetryProvider;
    private final InterfaceC83974a<TnlSDKInitializationStateHolder> tnlStateHolderProvider;
    private final InterfaceC83974a<BexTraceProvider> traceProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public UniversalOnboardingInitialSection_Factory(InterfaceC83974a<IUserStateManager> interfaceC83974a, InterfaceC83974a<OneKeyOnboardingFlags> interfaceC83974a2, InterfaceC83974a<PreSignInRepository> interfaceC83974a3, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a4, InterfaceC83974a<AbstractC84087k0> interfaceC83974a5, InterfaceC83974a<RouterBucketingUtil> interfaceC83974a6, InterfaceC83974a<TnlSDKInitializationStateHolder> interfaceC83974a7, InterfaceC83974a<SystemEventLogger> interfaceC83974a8, InterfaceC83974a<BexTraceProvider> interfaceC83974a9) {
        this.userStateManagerProvider = interfaceC83974a;
        this.oneKeyOnboardingFlagsProvider = interfaceC83974a2;
        this.preSignInRepositoryProvider = interfaceC83974a3;
        this.userLoginStateChangeListenerProvider = interfaceC83974a4;
        this.defaultDispatcherProvider = interfaceC83974a5;
        this.bucketingUtilProvider = interfaceC83974a6;
        this.tnlStateHolderProvider = interfaceC83974a7;
        this.telemetryProvider = interfaceC83974a8;
        this.traceProvider = interfaceC83974a9;
    }

    public static UniversalOnboardingInitialSection_Factory create(InterfaceC83974a<IUserStateManager> interfaceC83974a, InterfaceC83974a<OneKeyOnboardingFlags> interfaceC83974a2, InterfaceC83974a<PreSignInRepository> interfaceC83974a3, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a4, InterfaceC83974a<AbstractC84087k0> interfaceC83974a5, InterfaceC83974a<RouterBucketingUtil> interfaceC83974a6, InterfaceC83974a<TnlSDKInitializationStateHolder> interfaceC83974a7, InterfaceC83974a<SystemEventLogger> interfaceC83974a8, InterfaceC83974a<BexTraceProvider> interfaceC83974a9) {
        return new UniversalOnboardingInitialSection_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9);
    }

    public static UniversalOnboardingInitialSection newInstance(IUserStateManager iUserStateManager, OneKeyOnboardingFlags oneKeyOnboardingFlags, PreSignInRepository preSignInRepository, UserLoginStateChangeListener userLoginStateChangeListener, AbstractC84087k0 abstractC84087k0, RouterBucketingUtil routerBucketingUtil, TnlSDKInitializationStateHolder tnlSDKInitializationStateHolder, SystemEventLogger systemEventLogger, BexTraceProvider bexTraceProvider) {
        return new UniversalOnboardingInitialSection(iUserStateManager, oneKeyOnboardingFlags, preSignInRepository, userLoginStateChangeListener, abstractC84087k0, routerBucketingUtil, tnlSDKInitializationStateHolder, systemEventLogger, bexTraceProvider);
    }

    @Override // xt3.InterfaceC83974a
    public UniversalOnboardingInitialSection get() {
        return newInstance(this.userStateManagerProvider.get(), this.oneKeyOnboardingFlagsProvider.get(), this.preSignInRepositoryProvider.get(), this.userLoginStateChangeListenerProvider.get(), this.defaultDispatcherProvider.get(), this.bucketingUtilProvider.get(), this.tnlStateHolderProvider.get(), this.telemetryProvider.get(), this.traceProvider.get());
    }
}
