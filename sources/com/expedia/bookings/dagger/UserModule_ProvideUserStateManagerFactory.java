package com.expedia.bookings.dagger;

import android.accounts.AccountManager;
import android.content.Context;
import b03.InterfaceC5835a;
import com.expedia.account.AccountService;
import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.account.UserLoginStateChangeNotifier;
import com.expedia.bookings.androidcommon.Clearable;
import com.expedia.bookings.androidcommon.cookiemanagement.CookieManagementRefactorFeatureController;
import com.expedia.bookings.androidcommon.cookiemanagement.EGCookieHandler;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.cookiemanagement.AuthCookieCleanupManager;
import com.expedia.bookings.data.user.RestrictedProfileSource;
import com.expedia.bookings.deviceRegistry.PushTokenService;
import com.expedia.bookings.featureconfig.BaseFeatureConfiguration;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.NonFatalLogger;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.user.CookieDomainProvider;
import com.expedia.bookings.user.UserLogoutService;
import com.expedia.bookings.utils.PersistentCookieManager;
import com.expedia.universalloginv2.provider.UserAuthenticationProvider;
import com.expedia.util.UniversalLoginFeatureFilter;
import java.util.List;
import nq3.C55907a;
import okhttp3.OkHttpClient;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UserModule_ProvideUserStateManagerFactory implements InterfaceC86007c<IUserStateManager> {
    private final InterfaceC83974a<AccountManager> accountManagerProvider;
    private final InterfaceC83974a<AccountService> accountServiceProvider;
    private final InterfaceC83974a<AuthCookieCleanupManager> authCookieCleanupManagerProvider;
    private final InterfaceC83974a<List<Clearable>> clearablesProvider;
    private final InterfaceC83974a<OkHttpClient> clientProvider;
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<CookieDomainProvider> cookieDomainProvider;
    private final InterfaceC83974a<CookieManagementRefactorFeatureController> cookieManagementFeatureControllerProvider;
    private final InterfaceC83974a<EGCookieHandler> egCookieHandlerProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProviderInterfaceProvider;
    private final InterfaceC83974a<SystemEventLogger> eventLoggerProvider;
    private final InterfaceC83974a<NonFatalLogger> exceptionLoggingProvider;
    private final InterfaceC83974a<BaseFeatureConfiguration> featureConfigurationProvider;
    private final InterfaceC83974a<C55907a> loginRouterProvider;
    private final UserModule module;
    private final InterfaceC83974a<PersistentCookieManager> persistentCookieManagerProvider;
    private final InterfaceC83974a<PushTokenService> pushTokenServiceProvider;
    private final InterfaceC83974a<RestrictedProfileSource> restrictedProfileSourceProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnlEvaluatorProvider;
    private final InterfaceC83974a<UniversalLoginFeatureFilter> universalLoginFeatureFilterProvider;
    private final InterfaceC83974a<InterfaceC5835a> universalLoginProvider;
    private final InterfaceC83974a<UserAuthenticationProvider> userAuthenticationProvider;
    private final InterfaceC83974a<UserLoginStateChangeNotifier> userLoginStateChangeNotifierProvider;
    private final InterfaceC83974a<UserLogoutService> userLogoutServiceProvider;

    public UserModule_ProvideUserStateManagerFactory(UserModule userModule, InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<UserLoginStateChangeNotifier> interfaceC83974a2, InterfaceC83974a<AccountManager> interfaceC83974a3, InterfaceC83974a<NonFatalLogger> interfaceC83974a4, InterfaceC83974a<RestrictedProfileSource> interfaceC83974a5, InterfaceC83974a<StringSource> interfaceC83974a6, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a7, InterfaceC83974a<PersistentCookieManager> interfaceC83974a8, InterfaceC83974a<OkHttpClient> interfaceC83974a9, InterfaceC83974a<AccountService> interfaceC83974a10, InterfaceC83974a<List<Clearable>> interfaceC83974a11, InterfaceC83974a<InterfaceC5835a> interfaceC83974a12, InterfaceC83974a<UniversalLoginFeatureFilter> interfaceC83974a13, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a14, InterfaceC83974a<PushTokenService> interfaceC83974a15, InterfaceC83974a<BaseFeatureConfiguration> interfaceC83974a16, InterfaceC83974a<UserLogoutService> interfaceC83974a17, InterfaceC83974a<CookieDomainProvider> interfaceC83974a18, InterfaceC83974a<SystemEventLogger> interfaceC83974a19, InterfaceC83974a<TnLEvaluator> interfaceC83974a20, InterfaceC83974a<AuthCookieCleanupManager> interfaceC83974a21, InterfaceC83974a<CookieManagementRefactorFeatureController> interfaceC83974a22, InterfaceC83974a<EGCookieHandler> interfaceC83974a23, InterfaceC83974a<UserAuthenticationProvider> interfaceC83974a24, InterfaceC83974a<C55907a> interfaceC83974a25) {
        this.module = userModule;
        this.contextProvider = interfaceC83974a;
        this.userLoginStateChangeNotifierProvider = interfaceC83974a2;
        this.accountManagerProvider = interfaceC83974a3;
        this.exceptionLoggingProvider = interfaceC83974a4;
        this.restrictedProfileSourceProvider = interfaceC83974a5;
        this.stringSourceProvider = interfaceC83974a6;
        this.endpointProvider = interfaceC83974a7;
        this.persistentCookieManagerProvider = interfaceC83974a8;
        this.clientProvider = interfaceC83974a9;
        this.accountServiceProvider = interfaceC83974a10;
        this.clearablesProvider = interfaceC83974a11;
        this.universalLoginProvider = interfaceC83974a12;
        this.universalLoginFeatureFilterProvider = interfaceC83974a13;
        this.endpointProviderInterfaceProvider = interfaceC83974a14;
        this.pushTokenServiceProvider = interfaceC83974a15;
        this.featureConfigurationProvider = interfaceC83974a16;
        this.userLogoutServiceProvider = interfaceC83974a17;
        this.cookieDomainProvider = interfaceC83974a18;
        this.eventLoggerProvider = interfaceC83974a19;
        this.tnlEvaluatorProvider = interfaceC83974a20;
        this.authCookieCleanupManagerProvider = interfaceC83974a21;
        this.cookieManagementFeatureControllerProvider = interfaceC83974a22;
        this.egCookieHandlerProvider = interfaceC83974a23;
        this.userAuthenticationProvider = interfaceC83974a24;
        this.loginRouterProvider = interfaceC83974a25;
    }

    public static UserModule_ProvideUserStateManagerFactory create(UserModule userModule, InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<UserLoginStateChangeNotifier> interfaceC83974a2, InterfaceC83974a<AccountManager> interfaceC83974a3, InterfaceC83974a<NonFatalLogger> interfaceC83974a4, InterfaceC83974a<RestrictedProfileSource> interfaceC83974a5, InterfaceC83974a<StringSource> interfaceC83974a6, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a7, InterfaceC83974a<PersistentCookieManager> interfaceC83974a8, InterfaceC83974a<OkHttpClient> interfaceC83974a9, InterfaceC83974a<AccountService> interfaceC83974a10, InterfaceC83974a<List<Clearable>> interfaceC83974a11, InterfaceC83974a<InterfaceC5835a> interfaceC83974a12, InterfaceC83974a<UniversalLoginFeatureFilter> interfaceC83974a13, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a14, InterfaceC83974a<PushTokenService> interfaceC83974a15, InterfaceC83974a<BaseFeatureConfiguration> interfaceC83974a16, InterfaceC83974a<UserLogoutService> interfaceC83974a17, InterfaceC83974a<CookieDomainProvider> interfaceC83974a18, InterfaceC83974a<SystemEventLogger> interfaceC83974a19, InterfaceC83974a<TnLEvaluator> interfaceC83974a20, InterfaceC83974a<AuthCookieCleanupManager> interfaceC83974a21, InterfaceC83974a<CookieManagementRefactorFeatureController> interfaceC83974a22, InterfaceC83974a<EGCookieHandler> interfaceC83974a23, InterfaceC83974a<UserAuthenticationProvider> interfaceC83974a24, InterfaceC83974a<C55907a> interfaceC83974a25) {
        return new UserModule_ProvideUserStateManagerFactory(userModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16, interfaceC83974a17, interfaceC83974a18, interfaceC83974a19, interfaceC83974a20, interfaceC83974a21, interfaceC83974a22, interfaceC83974a23, interfaceC83974a24, interfaceC83974a25);
    }

    public static IUserStateManager provideUserStateManager(UserModule userModule, Context context, UserLoginStateChangeNotifier userLoginStateChangeNotifier, AccountManager accountManager, NonFatalLogger nonFatalLogger, RestrictedProfileSource restrictedProfileSource, StringSource stringSource, EndpointProviderInterface endpointProviderInterface, PersistentCookieManager persistentCookieManager, OkHttpClient okHttpClient, AccountService accountService, List<Clearable> list, InterfaceC83974a<InterfaceC5835a> interfaceC83974a, UniversalLoginFeatureFilter universalLoginFeatureFilter, EndpointProviderInterface endpointProviderInterface2, PushTokenService pushTokenService, BaseFeatureConfiguration baseFeatureConfiguration, UserLogoutService userLogoutService, CookieDomainProvider cookieDomainProvider, InterfaceC83974a<SystemEventLogger> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3, InterfaceC83974a<AuthCookieCleanupManager> interfaceC83974a4, CookieManagementRefactorFeatureController cookieManagementRefactorFeatureController, InterfaceC83974a<EGCookieHandler> interfaceC83974a5, UserAuthenticationProvider userAuthenticationProvider, C55907a c55907a) {
        return (IUserStateManager) C86010f.m270122e(userModule.provideUserStateManager(context, userLoginStateChangeNotifier, accountManager, nonFatalLogger, restrictedProfileSource, stringSource, endpointProviderInterface, persistentCookieManager, okHttpClient, accountService, list, interfaceC83974a, universalLoginFeatureFilter, endpointProviderInterface2, pushTokenService, baseFeatureConfiguration, userLogoutService, cookieDomainProvider, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, cookieManagementRefactorFeatureController, interfaceC83974a5, userAuthenticationProvider, c55907a));
    }

    @Override // xt3.InterfaceC83974a
    public IUserStateManager get() {
        return provideUserStateManager(this.module, this.contextProvider.get(), this.userLoginStateChangeNotifierProvider.get(), this.accountManagerProvider.get(), this.exceptionLoggingProvider.get(), this.restrictedProfileSourceProvider.get(), this.stringSourceProvider.get(), this.endpointProvider.get(), this.persistentCookieManagerProvider.get(), this.clientProvider.get(), this.accountServiceProvider.get(), this.clearablesProvider.get(), this.universalLoginProvider, this.universalLoginFeatureFilterProvider.get(), this.endpointProviderInterfaceProvider.get(), this.pushTokenServiceProvider.get(), this.featureConfigurationProvider.get(), this.userLogoutServiceProvider.get(), this.cookieDomainProvider.get(), this.eventLoggerProvider, this.tnlEvaluatorProvider, this.authCookieCleanupManagerProvider, this.cookieManagementFeatureControllerProvider.get(), this.egCookieHandlerProvider, this.userAuthenticationProvider.get(), this.loginRouterProvider.get());
    }
}
