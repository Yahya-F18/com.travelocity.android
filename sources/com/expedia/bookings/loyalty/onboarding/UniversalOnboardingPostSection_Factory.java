package com.expedia.bookings.loyalty.onboarding;

import com.expedia.account.user.IUserStateManager;
import com.expedia.analytics.tracking.trace.BexTraceProvider;
import com.expedia.bookings.androidcommon.utils.network.EGNetworkStatusProvider;
import com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingRepository;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.util.RouterBucketingUtil;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UniversalOnboardingPostSection_Factory implements InterfaceC86007c<UniversalOnboardingPostSection> {
    private final InterfaceC83974a<AbstractC84087k0> defaultDispatcherProvider;
    private final InterfaceC83974a<EGNetworkStatusProvider> egNetworkStatusProvider;
    private final InterfaceC83974a<UniversalOnboardingRepository> repositoryProvider;
    private final InterfaceC83974a<RouterBucketingUtil> routerBucketingUtilProvider;
    private final InterfaceC83974a<SystemEventLogger> telemetryProvider;
    private final InterfaceC83974a<BexTraceProvider> traceProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public UniversalOnboardingPostSection_Factory(InterfaceC83974a<IUserStateManager> interfaceC83974a, InterfaceC83974a<EGNetworkStatusProvider> interfaceC83974a2, InterfaceC83974a<UniversalOnboardingRepository> interfaceC83974a3, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a4, InterfaceC83974a<BexTraceProvider> interfaceC83974a5, InterfaceC83974a<AbstractC84087k0> interfaceC83974a6, InterfaceC83974a<RouterBucketingUtil> interfaceC83974a7, InterfaceC83974a<SystemEventLogger> interfaceC83974a8) {
        this.userStateManagerProvider = interfaceC83974a;
        this.egNetworkStatusProvider = interfaceC83974a2;
        this.repositoryProvider = interfaceC83974a3;
        this.userLoginStateChangeListenerProvider = interfaceC83974a4;
        this.traceProvider = interfaceC83974a5;
        this.defaultDispatcherProvider = interfaceC83974a6;
        this.routerBucketingUtilProvider = interfaceC83974a7;
        this.telemetryProvider = interfaceC83974a8;
    }

    public static UniversalOnboardingPostSection_Factory create(InterfaceC83974a<IUserStateManager> interfaceC83974a, InterfaceC83974a<EGNetworkStatusProvider> interfaceC83974a2, InterfaceC83974a<UniversalOnboardingRepository> interfaceC83974a3, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a4, InterfaceC83974a<BexTraceProvider> interfaceC83974a5, InterfaceC83974a<AbstractC84087k0> interfaceC83974a6, InterfaceC83974a<RouterBucketingUtil> interfaceC83974a7, InterfaceC83974a<SystemEventLogger> interfaceC83974a8) {
        return new UniversalOnboardingPostSection_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8);
    }

    public static UniversalOnboardingPostSection newInstance(IUserStateManager iUserStateManager, EGNetworkStatusProvider eGNetworkStatusProvider, UniversalOnboardingRepository universalOnboardingRepository, UserLoginStateChangeListener userLoginStateChangeListener, BexTraceProvider bexTraceProvider, AbstractC84087k0 abstractC84087k0, RouterBucketingUtil routerBucketingUtil, SystemEventLogger systemEventLogger) {
        return new UniversalOnboardingPostSection(iUserStateManager, eGNetworkStatusProvider, universalOnboardingRepository, userLoginStateChangeListener, bexTraceProvider, abstractC84087k0, routerBucketingUtil, systemEventLogger);
    }

    @Override // xt3.InterfaceC83974a
    public UniversalOnboardingPostSection get() {
        return newInstance(this.userStateManagerProvider.get(), this.egNetworkStatusProvider.get(), this.repositoryProvider.get(), this.userLoginStateChangeListenerProvider.get(), this.traceProvider.get(), this.defaultDispatcherProvider.get(), this.routerBucketingUtilProvider.get(), this.telemetryProvider.get());
    }
}
