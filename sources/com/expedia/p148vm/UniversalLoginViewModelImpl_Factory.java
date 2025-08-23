package com.expedia.p148vm;

import android.content.SharedPreferences;
import b03.InterfaceC5835a;
import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.account.UserLoginClosedNotifier;
import com.expedia.bookings.androidcommon.error.CoroutineNetworkErrorHandler;
import com.expedia.bookings.itin.utils.PrivateDataUtil;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessFlags;
import com.expedia.bookings.loyalty.OneKeyUser;
import com.expedia.bookings.loyalty.onboarding.onboardinglogger.OnboardingSplunkLogger;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.universallogin.LoggedInStateChangeHandler;
import com.expedia.bookings.universallogin.UniversalLoginConfigurationSource;
import com.expedia.bookings.universallogin.UniversalLoginTelemetryProvider;
import v03.InterfaceC77010p;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class UniversalLoginViewModelImpl_Factory implements InterfaceC86007c<UniversalLoginViewModelImpl> {
    private final InterfaceC83974a<CoroutineNetworkErrorHandler> coroutineErrorHandlerProvider;
    private final InterfaceC83974a<LoggedInStateChangeHandler> loggedInStateChangeHandlerProvider;
    private final InterfaceC83974a<OnboardingSplunkLogger> onboardingSplunkLoggerProvider;
    private final InterfaceC83974a<OneKeyUser> oneKeyUserProvider;
    private final InterfaceC83974a<InterfaceC77010p> pageLocationProvider;
    private final InterfaceC83974a<PrivateDataUtil> privateDataUtilProvider;
    private final InterfaceC83974a<ProfileCompletenessFlags> profileCompletenessFlagsProvider;
    private final InterfaceC83974a<SharedPreferences> sharedPreferencesProvider;
    private final InterfaceC83974a<UniversalLoginTelemetryProvider> telemetryProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<UniversalLoginConfigurationSource> ulConfigurationProvider;
    private final InterfaceC83974a<InterfaceC5835a> universalLoginProvider;
    private final InterfaceC83974a<UserLoginClosedNotifier> userLoginClosedNotifierProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public UniversalLoginViewModelImpl_Factory(InterfaceC83974a<InterfaceC5835a> interfaceC83974a, InterfaceC83974a<LoggedInStateChangeHandler> interfaceC83974a2, InterfaceC83974a<InterfaceC77010p> interfaceC83974a3, InterfaceC83974a<OneKeyUser> interfaceC83974a4, InterfaceC83974a<CoroutineNetworkErrorHandler> interfaceC83974a5, InterfaceC83974a<UniversalLoginTelemetryProvider> interfaceC83974a6, InterfaceC83974a<IUserStateManager> interfaceC83974a7, InterfaceC83974a<TnLEvaluator> interfaceC83974a8, InterfaceC83974a<SharedPreferences> interfaceC83974a9, InterfaceC83974a<PrivateDataUtil> interfaceC83974a10, InterfaceC83974a<UserLoginClosedNotifier> interfaceC83974a11, InterfaceC83974a<OnboardingSplunkLogger> interfaceC83974a12, InterfaceC83974a<ProfileCompletenessFlags> interfaceC83974a13, InterfaceC83974a<UniversalLoginConfigurationSource> interfaceC83974a14) {
        this.universalLoginProvider = interfaceC83974a;
        this.loggedInStateChangeHandlerProvider = interfaceC83974a2;
        this.pageLocationProvider = interfaceC83974a3;
        this.oneKeyUserProvider = interfaceC83974a4;
        this.coroutineErrorHandlerProvider = interfaceC83974a5;
        this.telemetryProvider = interfaceC83974a6;
        this.userStateManagerProvider = interfaceC83974a7;
        this.tnLEvaluatorProvider = interfaceC83974a8;
        this.sharedPreferencesProvider = interfaceC83974a9;
        this.privateDataUtilProvider = interfaceC83974a10;
        this.userLoginClosedNotifierProvider = interfaceC83974a11;
        this.onboardingSplunkLoggerProvider = interfaceC83974a12;
        this.profileCompletenessFlagsProvider = interfaceC83974a13;
        this.ulConfigurationProvider = interfaceC83974a14;
    }

    public static UniversalLoginViewModelImpl_Factory create(InterfaceC83974a<InterfaceC5835a> interfaceC83974a, InterfaceC83974a<LoggedInStateChangeHandler> interfaceC83974a2, InterfaceC83974a<InterfaceC77010p> interfaceC83974a3, InterfaceC83974a<OneKeyUser> interfaceC83974a4, InterfaceC83974a<CoroutineNetworkErrorHandler> interfaceC83974a5, InterfaceC83974a<UniversalLoginTelemetryProvider> interfaceC83974a6, InterfaceC83974a<IUserStateManager> interfaceC83974a7, InterfaceC83974a<TnLEvaluator> interfaceC83974a8, InterfaceC83974a<SharedPreferences> interfaceC83974a9, InterfaceC83974a<PrivateDataUtil> interfaceC83974a10, InterfaceC83974a<UserLoginClosedNotifier> interfaceC83974a11, InterfaceC83974a<OnboardingSplunkLogger> interfaceC83974a12, InterfaceC83974a<ProfileCompletenessFlags> interfaceC83974a13, InterfaceC83974a<UniversalLoginConfigurationSource> interfaceC83974a14) {
        return new UniversalLoginViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14);
    }

    public static UniversalLoginViewModelImpl newInstance(InterfaceC5835a interfaceC5835a, LoggedInStateChangeHandler loggedInStateChangeHandler, InterfaceC77010p interfaceC77010p, OneKeyUser oneKeyUser, CoroutineNetworkErrorHandler coroutineNetworkErrorHandler, UniversalLoginTelemetryProvider universalLoginTelemetryProvider, IUserStateManager iUserStateManager, TnLEvaluator tnLEvaluator, SharedPreferences sharedPreferences, PrivateDataUtil privateDataUtil, UserLoginClosedNotifier userLoginClosedNotifier, OnboardingSplunkLogger onboardingSplunkLogger, ProfileCompletenessFlags profileCompletenessFlags, UniversalLoginConfigurationSource universalLoginConfigurationSource) {
        return new UniversalLoginViewModelImpl(interfaceC5835a, loggedInStateChangeHandler, interfaceC77010p, oneKeyUser, coroutineNetworkErrorHandler, universalLoginTelemetryProvider, iUserStateManager, tnLEvaluator, sharedPreferences, privateDataUtil, userLoginClosedNotifier, onboardingSplunkLogger, profileCompletenessFlags, universalLoginConfigurationSource);
    }

    @Override // xt3.InterfaceC83974a
    public UniversalLoginViewModelImpl get() {
        return newInstance(this.universalLoginProvider.get(), this.loggedInStateChangeHandlerProvider.get(), this.pageLocationProvider.get(), this.oneKeyUserProvider.get(), this.coroutineErrorHandlerProvider.get(), this.telemetryProvider.get(), this.userStateManagerProvider.get(), this.tnLEvaluatorProvider.get(), this.sharedPreferencesProvider.get(), this.privateDataUtilProvider.get(), this.userLoginClosedNotifierProvider.get(), this.onboardingSplunkLoggerProvider.get(), this.profileCompletenessFlagsProvider.get(), this.ulConfigurationProvider.get());
    }
}
