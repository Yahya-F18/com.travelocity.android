package com.expedia.profile.action.handlers;

import com.expedia.bookings.androidcommon.utils.coroutines.CoroutineHelper;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.profile.analytics.ProfileAnalyticsLogger;
import com.expedia.profile.navigation.SDUIProfileUriIntentFactory;
import com.expedia.profile.utils.ActivityFlowProvider;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class AccountDeleteFormActionHandler_Factory implements InterfaceC86007c<AccountDeleteFormActionHandler> {
    private final InterfaceC83974a<ActivityFlowProvider> activityFlowProvider;
    private final InterfaceC83974a<ProfileAnalyticsLogger> analyticsLoggerProvider;
    private final InterfaceC83974a<CoroutineHelper> coroutineHelperProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endPointProvider;
    private final InterfaceC83974a<AbstractC84087k0> mainCoroutineDispatcherProvider;
    private final InterfaceC83974a<SDUIProfileUriIntentFactory> uriIntentFactoryProvider;
    private final InterfaceC83974a<IBaseUserStateManager> userSignOutManagerProvider;

    public AccountDeleteFormActionHandler_Factory(InterfaceC83974a<ActivityFlowProvider> interfaceC83974a, InterfaceC83974a<IBaseUserStateManager> interfaceC83974a2, InterfaceC83974a<ProfileAnalyticsLogger> interfaceC83974a3, InterfaceC83974a<AbstractC84087k0> interfaceC83974a4, InterfaceC83974a<CoroutineHelper> interfaceC83974a5, InterfaceC83974a<SDUIProfileUriIntentFactory> interfaceC83974a6, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a7) {
        this.activityFlowProvider = interfaceC83974a;
        this.userSignOutManagerProvider = interfaceC83974a2;
        this.analyticsLoggerProvider = interfaceC83974a3;
        this.mainCoroutineDispatcherProvider = interfaceC83974a4;
        this.coroutineHelperProvider = interfaceC83974a5;
        this.uriIntentFactoryProvider = interfaceC83974a6;
        this.endPointProvider = interfaceC83974a7;
    }

    public static AccountDeleteFormActionHandler_Factory create(InterfaceC83974a<ActivityFlowProvider> interfaceC83974a, InterfaceC83974a<IBaseUserStateManager> interfaceC83974a2, InterfaceC83974a<ProfileAnalyticsLogger> interfaceC83974a3, InterfaceC83974a<AbstractC84087k0> interfaceC83974a4, InterfaceC83974a<CoroutineHelper> interfaceC83974a5, InterfaceC83974a<SDUIProfileUriIntentFactory> interfaceC83974a6, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a7) {
        return new AccountDeleteFormActionHandler_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7);
    }

    public static AccountDeleteFormActionHandler newInstance(ActivityFlowProvider activityFlowProvider, IBaseUserStateManager iBaseUserStateManager, ProfileAnalyticsLogger profileAnalyticsLogger, AbstractC84087k0 abstractC84087k0, CoroutineHelper coroutineHelper, SDUIProfileUriIntentFactory sDUIProfileUriIntentFactory, EndpointProviderInterface endpointProviderInterface) {
        return new AccountDeleteFormActionHandler(activityFlowProvider, iBaseUserStateManager, profileAnalyticsLogger, abstractC84087k0, coroutineHelper, sDUIProfileUriIntentFactory, endpointProviderInterface);
    }

    @Override // xt3.InterfaceC83974a
    public AccountDeleteFormActionHandler get() {
        return newInstance(this.activityFlowProvider.get(), this.userSignOutManagerProvider.get(), this.analyticsLoggerProvider.get(), this.mainCoroutineDispatcherProvider.get(), this.coroutineHelperProvider.get(), this.uriIntentFactoryProvider.get(), this.endPointProvider.get());
    }
}
