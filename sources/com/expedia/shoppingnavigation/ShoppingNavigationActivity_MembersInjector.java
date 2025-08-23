package com.expedia.shoppingnavigation;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.searchentry.GlobalNavActionHandler;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.androidcommon.tracking.EGMapMemoryLogger;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.deeplink.handler.ShoppingDeepLinkHandler;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes6.dex */
public final class ShoppingNavigationActivity_MembersInjector implements InterfaceC53110b<ShoppingNavigationActivity> {
    private final InterfaceC83974a<EGMapMemoryLogger> egMapMemoryLoggerProvider;
    private final InterfaceC83974a<EGWebViewLauncher> egWebViewLauncherProvider;
    private final InterfaceC83974a<GlobalNavActionHandler> navActionHandlerProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<ShoppingDeepLinkHandler> shoppingDeepLinkHandlerProvider;
    private final InterfaceC83974a<SignInLauncher> signInLauncherProvider;
    private final InterfaceC83974a<SystemEventLogger> systemLoggerProvider;

    public ShoppingNavigationActivity_MembersInjector(InterfaceC83974a<GlobalNavActionHandler> interfaceC83974a, InterfaceC83974a<SystemEventLogger> interfaceC83974a2, InterfaceC83974a<SignInLauncher> interfaceC83974a3, InterfaceC83974a<EGMapMemoryLogger> interfaceC83974a4, InterfaceC83974a<ShoppingDeepLinkHandler> interfaceC83974a5, InterfaceC83974a<PointOfSaleSource> interfaceC83974a6, InterfaceC83974a<EGWebViewLauncher> interfaceC83974a7) {
        this.navActionHandlerProvider = interfaceC83974a;
        this.systemLoggerProvider = interfaceC83974a2;
        this.signInLauncherProvider = interfaceC83974a3;
        this.egMapMemoryLoggerProvider = interfaceC83974a4;
        this.shoppingDeepLinkHandlerProvider = interfaceC83974a5;
        this.pointOfSaleSourceProvider = interfaceC83974a6;
        this.egWebViewLauncherProvider = interfaceC83974a7;
    }

    public static InterfaceC53110b<ShoppingNavigationActivity> create(InterfaceC83974a<GlobalNavActionHandler> interfaceC83974a, InterfaceC83974a<SystemEventLogger> interfaceC83974a2, InterfaceC83974a<SignInLauncher> interfaceC83974a3, InterfaceC83974a<EGMapMemoryLogger> interfaceC83974a4, InterfaceC83974a<ShoppingDeepLinkHandler> interfaceC83974a5, InterfaceC83974a<PointOfSaleSource> interfaceC83974a6, InterfaceC83974a<EGWebViewLauncher> interfaceC83974a7) {
        return new ShoppingNavigationActivity_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7);
    }

    public static void injectEgMapMemoryLogger(ShoppingNavigationActivity shoppingNavigationActivity, EGMapMemoryLogger eGMapMemoryLogger) {
        shoppingNavigationActivity.egMapMemoryLogger = eGMapMemoryLogger;
    }

    public static void injectEgWebViewLauncher(ShoppingNavigationActivity shoppingNavigationActivity, EGWebViewLauncher eGWebViewLauncher) {
        shoppingNavigationActivity.egWebViewLauncher = eGWebViewLauncher;
    }

    public static void injectNavActionHandler(ShoppingNavigationActivity shoppingNavigationActivity, GlobalNavActionHandler globalNavActionHandler) {
        shoppingNavigationActivity.navActionHandler = globalNavActionHandler;
    }

    public static void injectPointOfSaleSource(ShoppingNavigationActivity shoppingNavigationActivity, PointOfSaleSource pointOfSaleSource) {
        shoppingNavigationActivity.pointOfSaleSource = pointOfSaleSource;
    }

    public static void injectShoppingDeepLinkHandler(ShoppingNavigationActivity shoppingNavigationActivity, ShoppingDeepLinkHandler shoppingDeepLinkHandler) {
        shoppingNavigationActivity.shoppingDeepLinkHandler = shoppingDeepLinkHandler;
    }

    public static void injectSignInLauncher(ShoppingNavigationActivity shoppingNavigationActivity, SignInLauncher signInLauncher) {
        shoppingNavigationActivity.signInLauncher = signInLauncher;
    }

    public static void injectSystemLogger(ShoppingNavigationActivity shoppingNavigationActivity, SystemEventLogger systemEventLogger) {
        shoppingNavigationActivity.systemLogger = systemEventLogger;
    }

    public void injectMembers(ShoppingNavigationActivity shoppingNavigationActivity) {
        injectNavActionHandler(shoppingNavigationActivity, this.navActionHandlerProvider.get());
        injectSystemLogger(shoppingNavigationActivity, this.systemLoggerProvider.get());
        injectSignInLauncher(shoppingNavigationActivity, this.signInLauncherProvider.get());
        injectEgMapMemoryLogger(shoppingNavigationActivity, this.egMapMemoryLoggerProvider.get());
        injectShoppingDeepLinkHandler(shoppingNavigationActivity, this.shoppingDeepLinkHandlerProvider.get());
        injectPointOfSaleSource(shoppingNavigationActivity, this.pointOfSaleSourceProvider.get());
        injectEgWebViewLauncher(shoppingNavigationActivity, this.egWebViewLauncherProvider.get());
    }
}
