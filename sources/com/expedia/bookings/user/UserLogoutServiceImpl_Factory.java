package com.expedia.bookings.user;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.HomeAwayUtils;
import mr3.InterfaceC53109a;
import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.C86006b;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class UserLogoutServiceImpl_Factory implements InterfaceC86007c<UserLogoutServiceImpl> {
    private final InterfaceC83974a<HomeAwayUtils> homeAwayUtilsProvider;
    private final InterfaceC83974a<InterfaceC84103o0> ioScopeProvider;
    private final InterfaceC83974a<CookielessUserLogoutApi> logoutApiProvider;
    private final InterfaceC83974a<ProductFlavourFeatureConfig> productFlavourFeatureConfigProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public UserLogoutServiceImpl_Factory(InterfaceC83974a<CookielessUserLogoutApi> interfaceC83974a, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a2, InterfaceC83974a<SystemEventLogger> interfaceC83974a3, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a4, InterfaceC83974a<TnLEvaluator> interfaceC83974a5, InterfaceC83974a<HomeAwayUtils> interfaceC83974a6) {
        this.logoutApiProvider = interfaceC83974a;
        this.ioScopeProvider = interfaceC83974a2;
        this.systemEventLoggerProvider = interfaceC83974a3;
        this.productFlavourFeatureConfigProvider = interfaceC83974a4;
        this.tnLEvaluatorProvider = interfaceC83974a5;
        this.homeAwayUtilsProvider = interfaceC83974a6;
    }

    public static UserLogoutServiceImpl_Factory create(InterfaceC83974a<CookielessUserLogoutApi> interfaceC83974a, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a2, InterfaceC83974a<SystemEventLogger> interfaceC83974a3, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a4, InterfaceC83974a<TnLEvaluator> interfaceC83974a5, InterfaceC83974a<HomeAwayUtils> interfaceC83974a6) {
        return new UserLogoutServiceImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static UserLogoutServiceImpl newInstance(CookielessUserLogoutApi cookielessUserLogoutApi, InterfaceC84103o0 interfaceC84103o0, InterfaceC53109a<SystemEventLogger> interfaceC53109a, ProductFlavourFeatureConfig productFlavourFeatureConfig, InterfaceC53109a<TnLEvaluator> interfaceC53109a2, HomeAwayUtils homeAwayUtils) {
        return new UserLogoutServiceImpl(cookielessUserLogoutApi, interfaceC84103o0, interfaceC53109a, productFlavourFeatureConfig, interfaceC53109a2, homeAwayUtils);
    }

    @Override // xt3.InterfaceC83974a
    public UserLogoutServiceImpl get() {
        return newInstance(this.logoutApiProvider.get(), this.ioScopeProvider.get(), C86006b.m270108a(this.systemEventLoggerProvider), this.productFlavourFeatureConfigProvider.get(), C86006b.m270108a(this.tnLEvaluatorProvider), this.homeAwayUtilsProvider.get());
    }
}
