package com.expedia.bookings.utils;

import android.content.Context;
import com.expedia.account.AccountService;
import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.authrefresh.AuthRefreshManager;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.server.SignInResponseHandler;
import com.expedia.bookings.services.AccountSignInService;
import com.expedia.bookings.services.NonFatalLogger;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class UserAccountRefresher_Factory implements InterfaceC86007c<UserAccountRefresher> {
    private final InterfaceC83974a<AccountService> accountServiceProvider;
    private final InterfaceC83974a<AccountSignInService> accountSignInServiceProvider;
    private final InterfaceC83974a<AuthRefreshManager> authRefreshManagerProvider;
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<NonFatalLogger> nonFatalLoggerProvider;
    private final InterfaceC83974a<ProductFlavourFeatureConfig> productFlavourFeatureConfigProvider;
    private final InterfaceC83974a<SignInResponseHandler> responseHandlerProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public UserAccountRefresher_Factory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<SignInResponseHandler> interfaceC83974a2, InterfaceC83974a<IUserStateManager> interfaceC83974a3, InterfaceC83974a<NonFatalLogger> interfaceC83974a4, InterfaceC83974a<AccountService> interfaceC83974a5, InterfaceC83974a<AccountSignInService> interfaceC83974a6, InterfaceC83974a<AuthRefreshManager> interfaceC83974a7, InterfaceC83974a<SystemEventLogger> interfaceC83974a8, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a9, InterfaceC83974a<TnLEvaluator> interfaceC83974a10) {
        this.contextProvider = interfaceC83974a;
        this.responseHandlerProvider = interfaceC83974a2;
        this.userStateManagerProvider = interfaceC83974a3;
        this.nonFatalLoggerProvider = interfaceC83974a4;
        this.accountServiceProvider = interfaceC83974a5;
        this.accountSignInServiceProvider = interfaceC83974a6;
        this.authRefreshManagerProvider = interfaceC83974a7;
        this.systemEventLoggerProvider = interfaceC83974a8;
        this.productFlavourFeatureConfigProvider = interfaceC83974a9;
        this.tnLEvaluatorProvider = interfaceC83974a10;
    }

    public static UserAccountRefresher_Factory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<SignInResponseHandler> interfaceC83974a2, InterfaceC83974a<IUserStateManager> interfaceC83974a3, InterfaceC83974a<NonFatalLogger> interfaceC83974a4, InterfaceC83974a<AccountService> interfaceC83974a5, InterfaceC83974a<AccountSignInService> interfaceC83974a6, InterfaceC83974a<AuthRefreshManager> interfaceC83974a7, InterfaceC83974a<SystemEventLogger> interfaceC83974a8, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a9, InterfaceC83974a<TnLEvaluator> interfaceC83974a10) {
        return new UserAccountRefresher_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10);
    }

    public static UserAccountRefresher newInstance(Context context, SignInResponseHandler signInResponseHandler, IUserStateManager iUserStateManager, NonFatalLogger nonFatalLogger, AccountService accountService, AccountSignInService accountSignInService, AuthRefreshManager authRefreshManager, SystemEventLogger systemEventLogger, ProductFlavourFeatureConfig productFlavourFeatureConfig, TnLEvaluator tnLEvaluator) {
        return new UserAccountRefresher(context, signInResponseHandler, iUserStateManager, nonFatalLogger, accountService, accountSignInService, authRefreshManager, systemEventLogger, productFlavourFeatureConfig, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public UserAccountRefresher get() {
        return newInstance(this.contextProvider.get(), this.responseHandlerProvider.get(), this.userStateManagerProvider.get(), this.nonFatalLoggerProvider.get(), this.accountServiceProvider.get(), this.accountSignInServiceProvider.get(), this.authRefreshManagerProvider.get(), this.systemEventLoggerProvider.get(), this.productFlavourFeatureConfigProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
