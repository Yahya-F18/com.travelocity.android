package com.expedia.util.migration;

import android.content.Context;
import com.expedia.account.user.IUserStateManager;
import com.expedia.analytics.tracking.trace.BexTraceProvider;
import com.expedia.bookings.androidcommon.cookiemanagement.CookieManagementRefactorFeatureController;
import com.expedia.bookings.androidcommon.cookiemanagement.EGCookieHandler;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.platformfeatures.user.IUserAccountRefresher;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.homeawaysessionrefresh.HomeAwaySessionRefreshService;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.PersistentCookieManager;
import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class VrboHomeAwayBrandMigration_Factory implements InterfaceC86007c<VrboHomeAwayBrandMigration> {
    private final InterfaceC83974a<BexTraceProvider> bexTraceProvider;
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<EGCookieHandler> cookieHandlerProvider;
    private final InterfaceC83974a<PersistentCookieManager> cookieManagerProvider;
    private final InterfaceC83974a<CookieManagementRefactorFeatureController> cookieRefactorControllerProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProviderInterfaceProvider;
    private final InterfaceC83974a<HomeAwaySessionRefreshService> homeAwaySessionRefreshServiceProvider;
    private final InterfaceC83974a<SystemEventLogger> loggerProvider;
    private final InterfaceC83974a<InterfaceC84103o0> mainScopeProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<IUserAccountRefresher> userAccountRefresherProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public VrboHomeAwayBrandMigration_Factory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<IUserStateManager> interfaceC83974a2, InterfaceC83974a<PersistentCookieManager> interfaceC83974a3, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a4, InterfaceC83974a<IUserAccountRefresher> interfaceC83974a5, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a6, InterfaceC83974a<HomeAwaySessionRefreshService> interfaceC83974a7, InterfaceC83974a<SystemEventLogger> interfaceC83974a8, InterfaceC83974a<TnLEvaluator> interfaceC83974a9, InterfaceC83974a<EGCookieHandler> interfaceC83974a10, InterfaceC83974a<CookieManagementRefactorFeatureController> interfaceC83974a11, InterfaceC83974a<BexTraceProvider> interfaceC83974a12) {
        this.contextProvider = interfaceC83974a;
        this.userStateManagerProvider = interfaceC83974a2;
        this.cookieManagerProvider = interfaceC83974a3;
        this.endpointProviderInterfaceProvider = interfaceC83974a4;
        this.userAccountRefresherProvider = interfaceC83974a5;
        this.mainScopeProvider = interfaceC83974a6;
        this.homeAwaySessionRefreshServiceProvider = interfaceC83974a7;
        this.loggerProvider = interfaceC83974a8;
        this.tnLEvaluatorProvider = interfaceC83974a9;
        this.cookieHandlerProvider = interfaceC83974a10;
        this.cookieRefactorControllerProvider = interfaceC83974a11;
        this.bexTraceProvider = interfaceC83974a12;
    }

    public static VrboHomeAwayBrandMigration_Factory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<IUserStateManager> interfaceC83974a2, InterfaceC83974a<PersistentCookieManager> interfaceC83974a3, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a4, InterfaceC83974a<IUserAccountRefresher> interfaceC83974a5, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a6, InterfaceC83974a<HomeAwaySessionRefreshService> interfaceC83974a7, InterfaceC83974a<SystemEventLogger> interfaceC83974a8, InterfaceC83974a<TnLEvaluator> interfaceC83974a9, InterfaceC83974a<EGCookieHandler> interfaceC83974a10, InterfaceC83974a<CookieManagementRefactorFeatureController> interfaceC83974a11, InterfaceC83974a<BexTraceProvider> interfaceC83974a12) {
        return new VrboHomeAwayBrandMigration_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12);
    }

    public static VrboHomeAwayBrandMigration newInstance(Context context, IUserStateManager iUserStateManager, PersistentCookieManager persistentCookieManager, EndpointProviderInterface endpointProviderInterface, IUserAccountRefresher iUserAccountRefresher, InterfaceC84103o0 interfaceC84103o0, HomeAwaySessionRefreshService homeAwaySessionRefreshService, SystemEventLogger systemEventLogger, TnLEvaluator tnLEvaluator, EGCookieHandler eGCookieHandler, CookieManagementRefactorFeatureController cookieManagementRefactorFeatureController, BexTraceProvider bexTraceProvider) {
        return new VrboHomeAwayBrandMigration(context, iUserStateManager, persistentCookieManager, endpointProviderInterface, iUserAccountRefresher, interfaceC84103o0, homeAwaySessionRefreshService, systemEventLogger, tnLEvaluator, eGCookieHandler, cookieManagementRefactorFeatureController, bexTraceProvider);
    }

    @Override // xt3.InterfaceC83974a
    public VrboHomeAwayBrandMigration get() {
        return newInstance(this.contextProvider.get(), this.userStateManagerProvider.get(), this.cookieManagerProvider.get(), this.endpointProviderInterfaceProvider.get(), this.userAccountRefresherProvider.get(), this.mainScopeProvider.get(), this.homeAwaySessionRefreshServiceProvider.get(), this.loggerProvider.get(), this.tnLEvaluatorProvider.get(), this.cookieHandlerProvider.get(), this.cookieRefactorControllerProvider.get(), this.bexTraceProvider.get());
    }
}
