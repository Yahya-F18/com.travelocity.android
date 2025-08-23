package com.expedia.bookings.activity;

import com.expedia.account.AccountService;
import com.expedia.account.onetap.GMSIdentityHelper;
import com.expedia.account.onetap.OneTapHelper;
import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.account.UserLoginStateChangeNotifier;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.services.NonFatalLogger;
import com.expedia.bookings.utils.UserAccountRefresher;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes3.dex */
public final class AccountLibActivity_MembersInjector implements InterfaceC53110b<AccountLibActivity> {
    private final InterfaceC83974a<AccountService> accountServiceProvider;
    private final InterfaceC83974a<GMSIdentityHelper> gmsIdentityHelperProvider;
    private final InterfaceC83974a<NonFatalLogger> nonFatalLoggerProvider;
    private final InterfaceC83974a<OneTapHelper> oneTapHelperProvider;
    private final InterfaceC83974a<IPOSInfoProvider> pointOfSaleSourceProvider;
    private final InterfaceC83974a<ProductFlavourFeatureConfig> productFlavourFeatureConfigProvider;
    private final InterfaceC83974a<UserAccountRefresher> userAccountRefresherProvider;
    private final InterfaceC83974a<UserLoginStateChangeNotifier> userLoginStateChangeNotifierProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public AccountLibActivity_MembersInjector(InterfaceC83974a<IUserStateManager> interfaceC83974a, InterfaceC83974a<NonFatalLogger> interfaceC83974a2, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a3, InterfaceC83974a<AccountService> interfaceC83974a4, InterfaceC83974a<GMSIdentityHelper> interfaceC83974a5, InterfaceC83974a<OneTapHelper> interfaceC83974a6, InterfaceC83974a<UserAccountRefresher> interfaceC83974a7, InterfaceC83974a<UserLoginStateChangeNotifier> interfaceC83974a8, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a9) {
        this.userStateManagerProvider = interfaceC83974a;
        this.nonFatalLoggerProvider = interfaceC83974a2;
        this.pointOfSaleSourceProvider = interfaceC83974a3;
        this.accountServiceProvider = interfaceC83974a4;
        this.gmsIdentityHelperProvider = interfaceC83974a5;
        this.oneTapHelperProvider = interfaceC83974a6;
        this.userAccountRefresherProvider = interfaceC83974a7;
        this.userLoginStateChangeNotifierProvider = interfaceC83974a8;
        this.productFlavourFeatureConfigProvider = interfaceC83974a9;
    }

    public static InterfaceC53110b<AccountLibActivity> create(InterfaceC83974a<IUserStateManager> interfaceC83974a, InterfaceC83974a<NonFatalLogger> interfaceC83974a2, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a3, InterfaceC83974a<AccountService> interfaceC83974a4, InterfaceC83974a<GMSIdentityHelper> interfaceC83974a5, InterfaceC83974a<OneTapHelper> interfaceC83974a6, InterfaceC83974a<UserAccountRefresher> interfaceC83974a7, InterfaceC83974a<UserLoginStateChangeNotifier> interfaceC83974a8, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a9) {
        return new AccountLibActivity_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9);
    }

    public static void injectAccountService(AccountLibActivity accountLibActivity, AccountService accountService) {
        accountLibActivity.accountService = accountService;
    }

    public static void injectGmsIdentityHelper(AccountLibActivity accountLibActivity, GMSIdentityHelper gMSIdentityHelper) {
        accountLibActivity.gmsIdentityHelper = gMSIdentityHelper;
    }

    public static void injectNonFatalLogger(AccountLibActivity accountLibActivity, NonFatalLogger nonFatalLogger) {
        accountLibActivity.nonFatalLogger = nonFatalLogger;
    }

    public static void injectOneTapHelper(AccountLibActivity accountLibActivity, OneTapHelper oneTapHelper) {
        accountLibActivity.oneTapHelper = oneTapHelper;
    }

    public static void injectPointOfSaleSource(AccountLibActivity accountLibActivity, IPOSInfoProvider iPOSInfoProvider) {
        accountLibActivity.pointOfSaleSource = iPOSInfoProvider;
    }

    public static void injectProductFlavourFeatureConfig(AccountLibActivity accountLibActivity, ProductFlavourFeatureConfig productFlavourFeatureConfig) {
        accountLibActivity.productFlavourFeatureConfig = productFlavourFeatureConfig;
    }

    public static void injectUserAccountRefresher(AccountLibActivity accountLibActivity, UserAccountRefresher userAccountRefresher) {
        accountLibActivity.userAccountRefresher = userAccountRefresher;
    }

    public static void injectUserLoginStateChangeNotifier(AccountLibActivity accountLibActivity, UserLoginStateChangeNotifier userLoginStateChangeNotifier) {
        accountLibActivity.userLoginStateChangeNotifier = userLoginStateChangeNotifier;
    }

    public static void injectUserStateManager(AccountLibActivity accountLibActivity, IUserStateManager iUserStateManager) {
        accountLibActivity.userStateManager = iUserStateManager;
    }

    public void injectMembers(AccountLibActivity accountLibActivity) {
        injectUserStateManager(accountLibActivity, this.userStateManagerProvider.get());
        injectNonFatalLogger(accountLibActivity, this.nonFatalLoggerProvider.get());
        injectPointOfSaleSource(accountLibActivity, this.pointOfSaleSourceProvider.get());
        injectAccountService(accountLibActivity, this.accountServiceProvider.get());
        injectGmsIdentityHelper(accountLibActivity, this.gmsIdentityHelperProvider.get());
        injectOneTapHelper(accountLibActivity, this.oneTapHelperProvider.get());
        injectUserAccountRefresher(accountLibActivity, this.userAccountRefresherProvider.get());
        injectUserLoginStateChangeNotifier(accountLibActivity, this.userLoginStateChangeNotifierProvider.get());
        injectProductFlavourFeatureConfig(accountLibActivity, this.productFlavourFeatureConfigProvider.get());
    }
}
